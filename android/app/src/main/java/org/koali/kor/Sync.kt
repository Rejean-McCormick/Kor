package org.koali.kor
import android.content.Context
import androidx.room.withTransaction
import androidx.work.*
import org.json.JSONObject
import java.security.MessageDigest

object AccountLock { val mutex = kotlinx.coroutines.sync.Mutex() }
fun accountKey(tenant: String, subject: String): String = MessageDigest.getInstance("SHA-256")
    .digest(("${tenant.length}:$tenant${subject.length}:$subject").toByteArray()).joinToString("") { "%02x".format(it) }
/** Canonical owner SDK supplies a complete envelope; never invent an IK wire object. */
interface CanonicalBinding { suspend fun buildResponse(projection: JSONObject, actionId: String): Pair<String, JSONObject> }
class SyncWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        AccountLock.mutex.lock()
        try {
            val vault = Vault(applicationContext)
            val generation = inputData.getString("generation") ?: return Result.failure()
            if (vault.get("generation") != generation) return Result.success()
            val account = vault.get("account") ?: return Result.success()
            val base = vault.get("base") ?: return Result.failure()
            val token = runCatching { OidcClient(vault).currentStoredAccessToken() }.getOrNull() ?: vault.get("token") ?: return Result.failure()
            val api = Api(base, token)
            val db = KorDatabase.open(applicationContext, account)
            try {
                val dao = db.dao()
                val artifactStore = ArtifactStore(applicationContext, vault)
                for (artifact in dao.pendingAdaptiveArtifactDeletes()) {
                    try {
                        if (artifact.remoteRef != null) api.delete("/v1/artifacts/${artifact.digest}")
                        artifactStore.delete(db, artifact)
                    } catch (e: ApiError) {
                        if (e.status == 404) artifactStore.delete(db, artifact)
                        else if (e.status in listOf(401, 403)) return Result.failure()
                        else return Result.retry()
                    } catch (e: Exception) {
                        return Result.retry()
                    }
                }
                for (artifact in dao.dueAdaptiveArtifacts()) {
                    try {
                        val bytes = artifactStore.decryptBytes(artifact)
                        val response = api.uploadArtifact(bytes, artifact.mediaType, artifact.digest)
                        dao.updateAdaptiveArtifact(artifact.copy(
                            state = "uploaded",
                            remoteRef = response.getString("source_ref"),
                            attempts = artifact.attempts + 1,
                        ))
                    } catch (e: ApiError) {
                        if (e.status in listOf(401, 403)) return Result.failure()
                        val terminal = e.status in listOf(400, 413, 415, 422)
                        dao.updateAdaptiveArtifact(artifact.copy(
                            state = if (terminal) "failed" else "retry_wait",
                            attempts = artifact.attempts + 1,
                        ))
                        if (!terminal) return Result.retry()
                    } catch (e: Exception) {
                        dao.updateAdaptiveArtifact(artifact.copy(state = "retry_wait", attempts = artifact.attempts + 1))
                        return Result.retry()
                    }
                }
                for (pending in dao.dueOwnerActions()) {
                    try {
                        val request = JSONObject(String(vault.decrypt(pending.encryptedRequest)))
                        val surfaceId = java.net.URLEncoder.encode(request.getString("surface_id"), "UTF-8")
                        val body = JSONObject()
                            .put("owner_action_ref", request.getString("owner_action_ref"))
                            .put("surface_revision", request.optInt("surface_revision", 0))
                        val input = request.optJSONObject("input")
                        if (input != null) {
                            val resolved = JSONObject(input.toString())
                            val artifactIds = input.optJSONArray("artifact_ids")
                            if (artifactIds != null) {
                                val refs = org.json.JSONArray()
                                var waiting = false
                                var failedDependency = false
                                for (i in 0 until artifactIds.length()) {
                                    val localId = artifactIds.optString(i)
                                    val artifact = dao.adaptiveArtifact(localId)
                                    when (artifact?.state) {
                                        "uploaded" -> refs.put(JSONObject()
                                            .put("local_id", localId)
                                            .put("source_ref", artifact.remoteRef)
                                            .put("digest_sha256", artifact.digest)
                                            .put("media_type", artifact.mediaType))
                                        "failed" -> failedDependency = true
                                        else -> waiting = true
                                    }
                                }
                                if (failedDependency) {
                                    dao.updateOwnerAction(pending.copy(transport = "failed", attempts = pending.attempts + 1))
                                    continue
                                }
                                if (waiting) continue
                                resolved.remove("artifact_ids")
                                resolved.put("artifacts", refs)
                            }
                            body.put("input", resolved)
                        }
                        val response = api.request("/v1/mobile/surfaces/$surfaceId/actions", body)
                        dao.updateOwnerAction(
                            pending.copy(
                                transport = "transported",
                                admission = response.optString("admission_state", "unknown"),
                                outcome = response.optString("outcome_state", "unknown"),
                                remoteInteractionId = response.getString("interaction_id"),
                                attempts = pending.attempts + 1,
                            )
                        )
                    } catch (e: ApiError) {
                        if (e.status in listOf(401, 403)) return Result.failure()
                        dao.updateOwnerAction(
                            pending.copy(
                                transport = if (e.status in listOf(400, 404, 409, 410, 422)) "failed" else "retry_wait",
                                attempts = pending.attempts + 1,
                            )
                        )
                        if (e.status >= 500) return Result.retry()
                    }
                }
                for (pending in dao.awaitingOwnerActions()) {
                    try {
                        val id = java.net.URLEncoder.encode(requireNotNull(pending.remoteInteractionId), "UTF-8")
                        val response = api.request("/v1/interactions/$id/status")
                        dao.updateOwnerAction(
                            pending.copy(
                                admission = response.getString("admission_state"),
                                outcome = response.getString("outcome_state"),
                            )
                        )
                    } catch (e: ApiError) {
                        if (e.status in listOf(401, 403)) return Result.failure()
                        if (e.status >= 500) return Result.retry()
                    }
                }
                for (pending in dao.due()) {
                    try {
                        val response = api.request("/v1/interactions", JSONObject(String(vault.decrypt(pending.encryptedEnvelope))))
                        dao.update(pending.copy(transport = response.getString("transport_state"), admission = response.getString("admission_state"),
                            outcome = response.getString("outcome_state"), attempts = pending.attempts + 1))
                    } catch (e: ApiError) {
                        if (e.status in listOf(401, 403)) return Result.failure()
                        dao.update(pending.copy(transport = if (e.status in listOf(400, 409, 422)) "failed" else "retry_wait", attempts = pending.attempts + 1))
                        if (e.status >= 500) return Result.retry()
                    }
                }
                for (pending in dao.awaiting()) {
                    val id = java.net.URLEncoder.encode(pending.id, "UTF-8")
                    val response = api.request("/v1/interactions/$id/status")
                    dao.update(pending.copy(transport = response.getString("transport_state"), admission = response.getString("admission_state"), outcome = response.getString("outcome_state")))
                }
                var more: Boolean
                var pages = 0
                do {
                    val cursor = dao.metadata("cursor") ?: "0"
                    val page = api.request("/v1/sync/projections?cursor=$cursor&limit=100")
                    db.withTransaction {
                        val items = page.getJSONArray("items")
                        for (i in 0 until items.length()) {
                            val item = items.getJSONObject(i)
                            val id = item.getString("projection_id")
                            if (item.getBoolean("deleted")) dao.deleteProjection(id)
                            else dao.putProjection(CachedProjection(id, vault.encrypt(item.getJSONObject("projection").toString().toByteArray())))
                        }
                        dao.metadata(Metadata("cursor", page.getString("next_cursor")))
                    }
                    more = page.getBoolean("has_more"); pages++
                } while (more && pages < 20)
                if (more) return Result.retry()

                var surfaceMore: Boolean
                var surfacePages = 0
                do {
                    val cursor = dao.metadata("surface_cursor") ?: "0"
                    val page = api.request("/v1/sync/mobile-surfaces?cursor=$cursor&limit=100")
                    db.withTransaction {
                        val items = page.getJSONArray("items")
                        for (i in 0 until items.length()) {
                            val item = items.getJSONObject(i)
                            val id = item.getString("surface_id")
                            if (item.getBoolean("deleted")) dao.deleteMobileSurface(id)
                            else dao.putMobileSurface(CachedMobileSurface(id, vault.encrypt(item.getJSONObject("surface").toString().toByteArray())))
                        }
                        dao.metadata(Metadata("surface_cursor", page.getString("next_cursor")))
                    }
                    surfaceMore = page.getBoolean("has_more"); surfacePages++
                } while (surfaceMore && surfacePages < 20)
                return if (surfaceMore) Result.retry() else Result.success()
            } finally { db.close() }
        } catch (e: ApiError) {
            return if (e.status in listOf(401, 403)) Result.failure() else Result.retry()
        } catch (e: Exception) {
            if (e is kotlinx.coroutines.CancellationException) throw e
            return Result.retry()
        } finally { AccountLock.mutex.unlock() }
    }
    companion object {
        fun schedule(context: Context, generation: String) {
            val constraints = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val data = workDataOf("generation" to generation)
            val request = OneTimeWorkRequestBuilder<SyncWorker>().setInputData(data).setConstraints(constraints).build()
            WorkManager.getInstance(context).enqueueUniqueWork("kor-sync", ExistingWorkPolicy.KEEP, request)
            val periodic = PeriodicWorkRequestBuilder<SyncWorker>(15, java.util.concurrent.TimeUnit.MINUTES).setInputData(data).setConstraints(constraints).build()
            WorkManager.getInstance(context).enqueueUniquePeriodicWork("kor-periodic-sync", ExistingPeriodicWorkPolicy.UPDATE, periodic)
        }
    }
}
