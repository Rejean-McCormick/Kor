package org.koali.kor

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.security.KeyPairGenerator
import java.security.KeyStore
import java.security.Signature
import java.security.interfaces.ECPublicKey
import java.util.UUID
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class DeviceIdentity(private val vault: Vault) {
    private val alias = "kor-device-signing-v1"

    private fun keyStore(): KeyStore = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }

    private fun ensureKey() {
        if (keyStore().containsAlias(alias)) return
        KeyPairGenerator.getInstance(KeyProperties.KEY_ALGORITHM_EC, "AndroidKeyStore").apply {
            initialize(
                KeyGenParameterSpec.Builder(alias, KeyProperties.PURPOSE_SIGN or KeyProperties.PURPOSE_VERIFY)
                    .setDigests(KeyProperties.DIGEST_SHA256)
                    .setAlgorithmParameterSpec(java.security.spec.ECGenParameterSpec("secp256r1"))
                    .build()
            )
        }.generateKeyPair()
    }

    private fun publicKeyPem(): String {
        ensureKey()
        val publicKey = keyStore().getCertificate(alias).publicKey as ECPublicKey
        val encoded = Base64.encodeToString(publicKey.encoded, Base64.NO_WRAP)
        return "-----BEGIN PUBLIC KEY-----\n" + encoded.chunked(64).joinToString("\n") + "\n-----END PUBLIC KEY-----\n"
    }

    private fun sign(bytes: ByteArray): String {
        ensureKey()
        val privateKey = keyStore().getKey(alias, null) as java.security.PrivateKey
        val signature = Signature.getInstance("SHA256withECDSA")
        signature.initSign(privateKey)
        signature.update(bytes)
        return Base64.encodeToString(signature.sign(), Base64.NO_WRAP)
    }

    fun deviceId(): String = vault.get("device_id") ?: UUID.randomUUID().toString().also { vault.put("device_id", it) }

    suspend fun register(api: Api, tenant: String, subject: String): String = withContext(Dispatchers.IO) {
        val id = deviceId()
        val challenge = api.request("/v1/devices/challenge", JSONObject())
        val challengeId = challenge.getString("challenge_id")
        val nonce = challenge.getString("nonce")
        val message = "kor-device/1\n$tenant\n$subject\n$id\n$nonce".toByteArray()
        api.request(
            "/v1/devices/register",
            JSONObject()
                .put("device_id", id)
                .put("subject_ref", subject)
                .put("public_key_pem", publicKeyPem())
                .put("proof_base64", sign(message))
                .put("challenge_id", challengeId),
        )
        id
    }
}
