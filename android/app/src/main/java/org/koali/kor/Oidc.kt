package org.koali.kor

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.util.Base64
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.FormBody
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.security.MessageDigest
import java.security.SecureRandom

private data class OidcDiscovery(
    val authorizationEndpoint: String,
    val tokenEndpoint: String,
)

data class OidcToken(val accessToken: String, val refreshToken: String?, val expiresIn: Long?)

class OidcClient(private val vault: Vault) {
    private val http = OkHttpClient.Builder().followRedirects(false).build()

    fun configured(): Boolean = BuildConfig.KOR_SERVICE_BASE_URL.startsWith("https://") &&
        BuildConfig.OIDC_ISSUER.startsWith("https://") && BuildConfig.OIDC_CLIENT_ID.isNotBlank() &&
        BuildConfig.OIDC_REDIRECT_URI.startsWith("kor://oauth2redirect")

    suspend fun begin(activity: Activity) {
        check(configured()) { "OIDC is not configured" }
        val discovery = discover()
        val state = randomUrlSafe(32)
        val verifier = randomUrlSafe(64)
        val challenge = Base64.encodeToString(
            MessageDigest.getInstance("SHA-256").digest(verifier.toByteArray()),
            Base64.URL_SAFE or Base64.NO_PADDING or Base64.NO_WRAP,
        )
        vault.put("oidc_state", state)
        vault.put("oidc_verifier", verifier)
        vault.put("oidc_token_endpoint", discovery.tokenEndpoint)
        val uri = Uri.parse(discovery.authorizationEndpoint).buildUpon()
            .appendQueryParameter("response_type", "code")
            .appendQueryParameter("client_id", BuildConfig.OIDC_CLIENT_ID)
            .appendQueryParameter("redirect_uri", BuildConfig.OIDC_REDIRECT_URI)
            .appendQueryParameter("scope", BuildConfig.OIDC_SCOPES)
            .appendQueryParameter("state", state)
            .appendQueryParameter("code_challenge", challenge)
            .appendQueryParameter("code_challenge_method", "S256")
            .build()
        withContext(Dispatchers.Main) { activity.startActivity(Intent(Intent.ACTION_VIEW, uri)) }
    }

    suspend fun complete(callback: Uri): OidcToken = withContext(Dispatchers.IO) {
        require(callback.scheme == "kor" && callback.host == "oauth2redirect")
        callback.getQueryParameter("error")?.let { error ->
            clearEphemeral()
            throw IllegalStateException("OIDC authorization failed: $error")
        }
        val code = callback.getQueryParameter("code") ?: throw IllegalStateException("Missing authorization code")
        val returnedState = callback.getQueryParameter("state") ?: throw IllegalStateException("Missing authorization state")
        val expectedState = vault.get("oidc_state") ?: throw IllegalStateException("Authorization state expired")
        if (!MessageDigest.isEqual(returnedState.toByteArray(), expectedState.toByteArray())) {
            clearEphemeral(); throw IllegalStateException("Authorization state mismatch")
        }
        val verifier = vault.get("oidc_verifier") ?: throw IllegalStateException("PKCE verifier missing")
        val endpoint = vault.get("oidc_token_endpoint") ?: discover().tokenEndpoint
        require(endpoint.startsWith("https://"))
        val form = FormBody.Builder()
            .add("grant_type", "authorization_code")
            .add("code", code)
            .add("redirect_uri", BuildConfig.OIDC_REDIRECT_URI)
            .add("client_id", BuildConfig.OIDC_CLIENT_ID)
            .add("code_verifier", verifier)
            .build()
        val request = Request.Builder().url(endpoint).post(form).header("Accept", "application/json").build()
        http.newCall(request).execute().use { response ->
            val raw = response.body?.string().orEmpty()
            if (!response.isSuccessful || raw.length > 262_144) {
                clearEphemeral(); throw IllegalStateException("Token exchange failed")
            }
            val value = JSONObject(raw)
            val access = value.optString("access_token").takeIf { it.isNotBlank() } ?: run {
                clearEphemeral(); throw IllegalStateException("Missing access token")
            }
            val type = value.optString("token_type", "Bearer")
            if (!type.equals("Bearer", ignoreCase = true)) {
                clearEphemeral(); throw IllegalStateException("Unsupported token type")
            }
            val result = OidcToken(
                accessToken = access,
                refreshToken = value.optString("refresh_token").takeIf { it.isNotBlank() },
                expiresIn = if (value.has("expires_in")) value.optLong("expires_in") else null,
            )
            clearEphemeral()
            result
        }
    }


    suspend fun currentStoredAccessToken(): String? {
        val current = vault.get("token") ?: return null
        val expiresAt = vault.get("token_expires_at_epoch")?.toLongOrNull()
        if (expiresAt == null || expiresAt > System.currentTimeMillis() / 1000 + 90) return current
        val refreshToken = vault.get("refresh_token")?.takeIf { it.isNotBlank() } ?: return current
        val refreshed = refresh(refreshToken)
        vault.put("token", refreshed.accessToken)
        vault.put("refresh_token", refreshed.refreshToken ?: refreshToken)
        refreshed.expiresIn?.let { vault.put("token_expires_at_epoch", (System.currentTimeMillis() / 1000 + it).toString()) }
        return refreshed.accessToken
    }

    suspend fun refresh(refreshToken: String): OidcToken = withContext(Dispatchers.IO) {
        val endpoint = discover().tokenEndpoint
        val form = FormBody.Builder()
            .add("grant_type", "refresh_token")
            .add("refresh_token", refreshToken)
            .add("client_id", BuildConfig.OIDC_CLIENT_ID)
            .build()
        val request = Request.Builder().url(endpoint).post(form).header("Accept", "application/json").build()
        http.newCall(request).execute().use { response ->
            val raw = response.body?.string().orEmpty()
            if (!response.isSuccessful || raw.length > 262_144) throw IllegalStateException("Token refresh failed")
            val value = JSONObject(raw)
            val access = value.getString("access_token")
            OidcToken(access, value.optString("refresh_token").takeIf { it.isNotBlank() } ?: refreshToken, if (value.has("expires_in")) value.optLong("expires_in") else null)
        }
    }

    private suspend fun discover(): OidcDiscovery = withContext(Dispatchers.IO) {
        val issuer = BuildConfig.OIDC_ISSUER.trimEnd('/')
        val request = Request.Builder().url("$issuer/.well-known/openid-configuration").get().header("Accept", "application/json").build()
        http.newCall(request).execute().use { response ->
            val raw = response.body?.string().orEmpty()
            if (!response.isSuccessful || raw.length > 262_144) throw IllegalStateException("OIDC discovery unavailable")
            val value = JSONObject(raw)
            if (value.getString("issuer").trimEnd('/') != issuer) throw IllegalStateException("OIDC issuer mismatch")
            val auth = value.getString("authorization_endpoint")
            val token = value.getString("token_endpoint")
            if (!auth.startsWith("https://") || !token.startsWith("https://")) throw IllegalStateException("OIDC endpoints must use HTTPS")
            OidcDiscovery(auth, token)
        }
    }

    private fun clearEphemeral() {
        vault.put("oidc_state", "")
        vault.put("oidc_verifier", "")
        vault.put("oidc_token_endpoint", "")
    }

    private fun randomUrlSafe(bytes: Int): String {
        val value = ByteArray(bytes).also(SecureRandom()::nextBytes)
        return Base64.encodeToString(value, Base64.URL_SAFE or Base64.NO_PADDING or Base64.NO_WRAP)
    }
}
