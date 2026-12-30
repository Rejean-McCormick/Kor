package org.koali.kor

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.core.app.NotificationCompat
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class KorApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        NotificationChannels.ensure(this)
        if (BuildConfig.FIREBASE_APP_ID.isNotBlank() && FirebaseApp.getApps(this).isEmpty()) {
            val builder = FirebaseOptions.Builder()
                .setApplicationId(BuildConfig.FIREBASE_APP_ID)
                .setApiKey(BuildConfig.FIREBASE_API_KEY)
                .setProjectId(BuildConfig.FIREBASE_PROJECT_ID)
                .setGcmSenderId(BuildConfig.FIREBASE_SENDER_ID)
            runCatching { FirebaseApp.initializeApp(this, builder.build()) }
        }
    }
}

object NotificationChannels {
    const val DEFAULT = "kor_attention"
    const val PRIORITY = "kor_priority_attention"
    fun ensure(context: Context) {
        if (Build.VERSION.SDK_INT < 26) return
        val manager = context.getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(NotificationChannel(DEFAULT, context.getString(R.string.kor_channel_updates), NotificationManager.IMPORTANCE_DEFAULT))
        manager.createNotificationChannel(NotificationChannel(PRIORITY, context.getString(R.string.kor_channel_priority), NotificationManager.IMPORTANCE_HIGH))
    }
}

suspend fun firebaseTokenOrNull(context: Context): String? {
    if (FirebaseApp.getApps(context).isEmpty()) return null
    return suspendCancellableCoroutine { continuation ->
        FirebaseMessaging.getInstance().token
            .addOnSuccessListener { if (continuation.isActive) continuation.resume(it) }
            .addOnFailureListener { if (continuation.isActive) continuation.resumeWithException(it) }
    }
}

class KorMessagingService : FirebaseMessagingService() {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        val vault = Vault(this)
        val base = vault.get("base") ?: return
        val deviceId = vault.get("device_id") ?: return
        scope.launch {
            val auth = runCatching { OidcClient(vault).currentStoredAccessToken() }.getOrNull() ?: vault.get("token") ?: return@launch
            runCatching { Api(base, auth).registerPushToken(deviceId, token) }
        }
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        val surfaceId = message.data["surface_id"]?.takeIf { it.length in 8..200 } ?: return
        val priority = message.data["interruption"] in setOf("priority_notify", "interruptive")
        val title = message.data["title"]?.take(120)?.takeIf { it.isNotBlank() } ?: getString(R.string.kor_kor)
        val body = message.data["body"]?.take(300)?.takeIf { it.isNotBlank() } ?: getString(R.string.kor_notification_default_body)
        val intent = Intent(this, MainActivity::class.java).apply {
            action = Intent.ACTION_VIEW
            data = Uri.parse("kor://surface/$surfaceId")
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        val pending = PendingIntent.getActivity(
            this,
            surfaceId.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        NotificationChannels.ensure(this)
        val notification = NotificationCompat.Builder(this, if (priority) NotificationChannels.PRIORITY else NotificationChannels.DEFAULT)
            .setSmallIcon(org.koali.kor.R.drawable.kor_icon)
            .setContentTitle(title)
            .setContentText(body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setContentIntent(pending)
            .setAutoCancel(true)
            .setPriority(if (priority) NotificationCompat.PRIORITY_HIGH else NotificationCompat.PRIORITY_DEFAULT)
            .build()
        (getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager).notify(surfaceId.hashCode(), notification)
    }
}
