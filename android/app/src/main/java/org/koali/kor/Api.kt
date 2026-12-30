package org.koali.kor

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.util.concurrent.TimeUnit

class ApiError(val status: Int, val responseBody: String? = null) : Exception("Kor HTTP $status")

class Api(private val base: String, private val token: String) {
    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(45, TimeUnit.SECONDS)
        .writeTimeout(45, TimeUnit.SECONDS)
        .callTimeout(60, TimeUnit.SECONDS)
        .followRedirects(false)
        .followSslRedirects(false)
        .build()

    init {
        val uri = java.net.URI(base)
        require(uri.userInfo == null && uri.query == null && uri.fragment == null)
        require(uri.scheme == "https" || (BuildConfig.DEBUG && uri.scheme == "http" && uri.host in listOf("10.0.2.2", "localhost", "127.0.0.1")))
    }

    suspend fun request(path: String, body: JSONObject? = null): JSONObject = withContext(Dispatchers.IO) {
        val builder = Request.Builder().url(base.trimEnd('/') + path).header("Authorization", "Bearer $token")
        if (body != null) builder.post(body.toString().toRequestBody("application/json".toMediaType()))
        client.newCall(builder.build()).execute().use { response ->
            val raw = response.body?.bytes() ?: ByteArray(0)
            if (!response.isSuccessful) throw ApiError(response.code, raw.toString(Charsets.UTF_8).take(4096))
            require(raw.size <= 8_388_608) { "Response too large" }
            JSONObject(raw.toString(Charsets.UTF_8))
        }
    }

    suspend fun uploadArtifact(bytes: ByteArray, mediaType: String, digest: String): JSONObject = withContext(Dispatchers.IO) {
        require(bytes.isNotEmpty())
        require(bytes.size <= 16_000_000) { "Artifact too large for mobile upload" }
        val request = Request.Builder()
            .url(base.trimEnd('/') + "/v1/artifacts")
            .header("Authorization", "Bearer $token")
            .header("X-Content-Sha256", digest)
            .post(bytes.toRequestBody(mediaType.toMediaType()))
            .build()
        client.newCall(request).execute().use { response ->
            val raw = response.body?.bytes() ?: ByteArray(0)
            if (!response.isSuccessful) throw ApiError(response.code, raw.toString(Charsets.UTF_8).take(4096))
            JSONObject(raw.toString(Charsets.UTF_8))
        }
    }

    suspend fun delete(path: String) = withContext(Dispatchers.IO) {
        val request = Request.Builder().url(base.trimEnd('/') + path).header("Authorization", "Bearer $token").delete().build()
        client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) throw ApiError(response.code, response.body?.string()?.take(4096))
        }
    }

    suspend fun registerPushToken(deviceId: String, token: String): JSONObject =
        request("/v1/devices/${java.net.URLEncoder.encode(deviceId, "UTF-8")}/push-token", JSONObject().put("token", token).put("provider", "fcm"))
}
