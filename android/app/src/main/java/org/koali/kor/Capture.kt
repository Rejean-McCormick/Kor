package org.koali.kor

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.media.MediaRecorder
import android.net.Uri
import android.os.Build
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.security.MessageDigest
import java.time.Instant
import java.util.UUID
import kotlin.coroutines.resume

const val MAX_ADAPTIVE_ARTIFACT_BYTES = 15_000_000

data class ArtifactMetadata(
    val id: String,
    val title: String,
    val surfaceId: String,
    val blockId: String,
    val capturedAt: Instant,
    val originalName: String?,
) {
    fun toJson(): JSONObject = JSONObject()
        .put("id", id).put("title", title).put("surface_id", surfaceId).put("block_id", blockId)
        .put("captured_at", capturedAt.toString()).put("original_name", originalName)
}

class ArtifactStore(private val context: Context, private val vault: Vault) {
    private val root = File(context.filesDir, "adaptive-artifacts").apply { mkdirs() }

    private fun file(id: String) = File(root, "$id.bin")

    suspend fun importBytes(
        db: KorDatabase,
        bytes: ByteArray,
        mediaType: String,
        title: String,
        surfaceId: String,
        blockId: String,
        originalName: String? = null,
    ): AdaptiveArtifact = withContext(Dispatchers.IO) {
        require(bytes.isNotEmpty()) { "Empty capture" }
        require(bytes.size <= MAX_ADAPTIVE_ARTIFACT_BYTES) { "Capture exceeds ${MAX_ADAPTIVE_ARTIFACT_BYTES / 1_000_000} MB" }
        val id = UUID.randomUUID().toString()
        val digest = MessageDigest.getInstance("SHA-256").digest(bytes).joinToString("") { "%02x".format(it) }
        val meta = ArtifactMetadata(id, title, surfaceId, blockId, Instant.now(), originalName)
        val target = file(id)
        val temp = File(root, "$id.tmp")
        temp.writeBytes(vault.encrypt(bytes))
        check(temp.renameTo(target)) { "Unable to commit capture" }
        val row = AdaptiveArtifact(
            id = id,
            encryptedMetadata = vault.encrypt(meta.toJson().toString().toByteArray()),
            digest = digest,
            mediaType = mediaType,
        )
        db.dao().putAdaptiveArtifact(row)
        row
    }

    suspend fun importUri(
        db: KorDatabase,
        uri: Uri,
        mediaType: String,
        title: String,
        surfaceId: String,
        blockId: String,
        originalName: String? = null,
    ): AdaptiveArtifact = withContext(Dispatchers.IO) {
        val bytes = context.contentResolver.openInputStream(uri)?.use { input ->
            val out = java.io.ByteArrayOutputStream()
            val buffer = ByteArray(64 * 1024)
            var total = 0
            while (true) {
                val count = input.read(buffer)
                if (count < 0) break
                total += count
                require(total <= MAX_ADAPTIVE_ARTIFACT_BYTES) { "Capture too large" }
                out.write(buffer, 0, count)
            }
            out.toByteArray()
        } ?: error("Cannot read capture")
        importBytes(db, bytes, mediaType, title, surfaceId, blockId, originalName)
    }

    fun decryptBytes(row: AdaptiveArtifact): ByteArray = vault.decrypt(file(row.id).readBytes())

    fun metadata(row: AdaptiveArtifact): ArtifactMetadata? = runCatching {
        val value = JSONObject(String(vault.decrypt(row.encryptedMetadata)))
        ArtifactMetadata(
            id = value.getString("id"),
            title = value.getString("title"),
            surfaceId = value.getString("surface_id"),
            blockId = value.getString("block_id"),
            capturedAt = Instant.parse(value.getString("captured_at")),
            originalName = value.optionalString("original_name"),
        )
    }.getOrNull()

    suspend fun delete(db: KorDatabase, row: AdaptiveArtifact) = withContext(Dispatchers.IO) {
        file(row.id).delete()
        db.dao().deleteAdaptiveArtifact(row.id)
    }

    fun temporaryPhotoUri(): Pair<File, Uri> {
        val file = File(context.cacheDir, "kor-photo-${UUID.randomUUID()}.jpg")
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.files", file)
        return file to uri
    }

    fun temporaryAudioFile(): File = File(context.cacheDir, "kor-audio-${UUID.randomUUID()}.m4a")
}

data class CapabilityState(val available: Boolean, val granted: Boolean, val permission: String? = null)

object DeviceCapabilities {
    fun resolve(context: Context, capability: String): CapabilityState = when (capability) {
        "camera", "qr_scan" -> CapabilityState(
            available = context.packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA_ANY),
            granted = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED,
            permission = Manifest.permission.CAMERA,
        )
        "microphone" -> CapabilityState(
            available = context.packageManager.hasSystemFeature(PackageManager.FEATURE_MICROPHONE),
            granted = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED,
            permission = Manifest.permission.RECORD_AUDIO,
        )
        "location" -> CapabilityState(
            available = context.packageManager.hasSystemFeature(PackageManager.FEATURE_LOCATION),
            granted = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED,
            permission = Manifest.permission.ACCESS_COARSE_LOCATION,
        )
        "nearby" -> CapabilityState(
            available = context.packageManager.hasSystemFeature(PackageManager.FEATURE_WIFI),
            granted = Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(context, Manifest.permission.NEARBY_WIFI_DEVICES) == PackageManager.PERMISSION_GRANTED,
            permission = if (Build.VERSION.SDK_INT >= 33) Manifest.permission.NEARBY_WIFI_DEVICES else null,
        )
        "file_pick", "share" -> CapabilityState(true, true, null)
        "biometric" -> CapabilityState(
            available = BiometricGate.available(context),
            granted = false,
            permission = null,
        )
        else -> CapabilityState(false, false, null)
    }
}

class AudioCaptureController(private val context: Context, private val store: ArtifactStore) {
    private var recorder: MediaRecorder? = null
    private var file: File? = null
    val recording: Boolean get() = recorder != null

    fun start() {
        check(!recording)
        val target = store.temporaryAudioFile()
        val r = if (Build.VERSION.SDK_INT >= 31) MediaRecorder(context) else @Suppress("DEPRECATION") MediaRecorder()
        r.setAudioSource(MediaRecorder.AudioSource.MIC)
        r.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
        r.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
        r.setAudioEncodingBitRate(96_000)
        r.setAudioSamplingRate(44_100)
        r.setOutputFile(target.absolutePath)
        r.prepare()
        r.start()
        recorder = r
        file = target
    }

    fun stop(): File? {
        val r = recorder ?: return null
        val target = file
        runCatching { r.stop() }
        runCatching { r.release() }
        recorder = null
        file = null
        return target?.takeIf { it.exists() && it.length() > 0 }
    }

    fun cancel() {
        stop()?.delete()
    }
}

@Suppress("MissingPermission")
suspend fun currentLocation(context: Context): Location? = suspendCancellableCoroutine { continuation ->
    val manager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
    val provider = when {
        manager.isProviderEnabled(LocationManager.GPS_PROVIDER) -> LocationManager.GPS_PROVIDER
        manager.isProviderEnabled(LocationManager.NETWORK_PROVIDER) -> LocationManager.NETWORK_PROVIDER
        else -> null
    }
    if (provider == null) {
        continuation.resume(null)
        return@suspendCancellableCoroutine
    }
    if (Build.VERSION.SDK_INT >= 30) {
        manager.getCurrentLocation(provider, null, ContextCompat.getMainExecutor(context)) { location ->
            if (continuation.isActive) continuation.resume(location)
        }
    } else {
        @Suppress("DEPRECATION")
        val listener = object : android.location.LocationListener {
            override fun onLocationChanged(location: Location) {
                manager.removeUpdates(this)
                if (continuation.isActive) continuation.resume(location)
            }
            @Deprecated("Deprecated in Android") override fun onStatusChanged(provider: String?, status: Int, extras: android.os.Bundle?) = Unit
            override fun onProviderEnabled(provider: String) = Unit
            override fun onProviderDisabled(provider: String) = Unit
        }
        @Suppress("DEPRECATION") manager.requestSingleUpdate(provider, listener, null)
        continuation.invokeOnCancellation { manager.removeUpdates(listener) }
    }
}
