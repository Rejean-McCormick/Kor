package org.koali.kor

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.time.Instant
import kotlin.math.max
import kotlin.math.min

private fun JSONArray.objects(): List<JSONObject> = buildList {
    for (i in 0 until length()) optJSONObject(i)?.let(::add)
}
private fun JSONArray.strings(): List<String> = buildList { for (i in 0 until length()) optString(i).takeIf(String::isNotBlank)?.let(::add) }
private fun JSONObject.stringMap(): Map<String, String> = buildMap {
    val iterator = keys()
    while (iterator.hasNext()) {
        val key = iterator.next()
        if (!isNull(key)) put(key, opt(key)?.toString() ?: "")
    }
}

fun adaptiveDraftKey(surface: MobileSurface, block: MobileBlock): String = "${surface.id}:${surface.revision}:${block.id}"

data class AdaptiveArtifactView(val row: AdaptiveArtifact, val metadata: ArtifactMetadata)

@Composable
fun FreshnessBanner(surface: MobileSurface) {
    val state = remember(surface.revision, surface.freshness, surface.expiresAt) { freshnessState(surface) }
    if (state == FreshnessState.FRESH && surface.freshness?.policy == "informational") return
    val (icon, title, detail) = when (state) {
        FreshnessState.FRESH -> Triple(Icons.Default.Verified, stringResource(R.string.kor_fresh_current), surface.freshness?.observedAt?.let { stringResource(R.string.kor_fresh_observed, relativeTime(it)) })
        FreshnessState.AGING -> Triple(Icons.Default.Schedule, stringResource(R.string.kor_fresh_aging), surface.freshness?.staleAfter?.let { stringResource(R.string.kor_fresh_refresh_before, it.toString()) })
        FreshnessState.STALE -> Triple(Icons.Default.Warning, stringResource(R.string.kor_fresh_stale), stringResource(R.string.kor_fresh_stale_detail))
        FreshnessState.EXPIRED -> Triple(Icons.Default.Block, stringResource(R.string.kor_fresh_expired), stringResource(R.string.kor_fresh_expired_detail))
        FreshnessState.UNKNOWN -> Triple(Icons.Default.Info, stringResource(R.string.kor_fresh_unknown), stringResource(R.string.kor_fresh_unknown_detail))
    }
    AssistChip(
        onClick = {},
        leadingIcon = { Icon(icon, contentDescription = null) },
        label = { Column { Text(title, fontWeight = FontWeight.SemiBold); detail?.let { Text(it, style = MaterialTheme.typography.labelSmall) } } },
    )
}

@Composable
private fun relativeTime(at: Instant): String {
    val seconds = java.time.Duration.between(at, Instant.now()).seconds.coerceAtLeast(0)
    return when {
        seconds < 60 -> stringResource(R.string.kor_time_now)
        seconds < 3600 -> stringResource(R.string.kor_time_minutes, seconds / 60)
        seconds < 86400 -> stringResource(R.string.kor_time_hours, seconds / 3600)
        else -> stringResource(R.string.kor_time_days, seconds / 86400)
    }
}

@Composable
fun AdaptiveBlockRenderer(
    surface: MobileSurface,
    block: MobileBlock,
    draft: JSONObject?,
    artifacts: List<AdaptiveArtifactView>,
    db: KorDatabase,
    artifactStore: ArtifactStore,
    onSaveDraft: (String, JSONObject) -> Unit,
    onDeleteDraft: (String) -> Unit,
    onNavigate: (String) -> Unit,
    onOpenHttps: (String?) -> Unit,
    onExecute: (MobileSurface, MobileAction, JSONObject?) -> Unit,
    onNotice: (String) -> Unit,
) {
    val key = adaptiveDraftKey(surface, block)
    val context = LocalContext.current
    val biometricRequirement = block.capabilities.firstOrNull { it.capability == "biometric" && it.importance in setOf("required", "preferred") }
    var biometricUnlocked by rememberSaveable(surface.id, surface.revision, block.id, block.revision) { mutableStateOf(biometricRequirement == null) }
    if (biometricRequirement != null && !biometricUnlocked && BiometricGate.available(context)) {
        BlockCard(block) {
            Icon(Icons.Default.Fingerprint, contentDescription = null)
            Text(biometricRequirement.purpose, fontWeight = FontWeight.SemiBold)
            Button(onClick = {
                val activity = context.fragmentActivityOrNull()
                if (activity == null) onNotice(context.getString(R.string.kor_device_auth_unavailable))
                else BiometricGate.authenticate(
                    activity,
                    block.title ?: context.getString(R.string.kor_biometric_title),
                    biometricRequirement.purpose,
                    onSuccess = { biometricUnlocked = true },
                    onFailure = { onNotice(it) },
                )
            }, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.kor_deverrouiller)) }
        }
        return
    }
    val unavailable = block.capabilities.filter { req -> !DeviceCapabilities.resolve(context, req.capability).available }
    val unavailableRequired = unavailable.filter { it.importance == "required" }
    val translationHidden = block.translationStatus in setOf("stale", "unavailable") && block.translationPolicy == "hide"
    if (translationHidden) {
        BlockCard(block) {
            Icon(Icons.Default.Translate, contentDescription = null)
            Text(stringResource(R.string.kor_la_traduction_de_ce_contenu_nest_pas_disponible_), fontWeight = FontWeight.SemiBold)
            block.accessibility?.alternative?.let { Text(it) }
            block.sourceRevision?.let { Text(stringResource(R.string.kor_source_revision, it.toString()), style = MaterialTheme.typography.labelSmall) }
        }
        return
    }
    if (unavailableRequired.isNotEmpty()) {
        BlockCard(block) {
            Text(stringResource(R.string.kor_cette_etape_necessite_une_capacite_indisponible_), fontWeight = FontWeight.SemiBold)
            unavailableRequired.forEach { req ->
                Text("• ${req.purpose}${req.fallback?.let { " — $it" } ?: ""}")
            }
        }
        return
    }
    val guardedExecute: (MobileSurface, MobileAction, JSONObject?) -> Unit = { source, action, input ->
        if (action.kind == "owner_action" && block.translationStatus in setOf("stale", "unavailable") && block.translationPolicy == "block_action") {
            onNotice(context.getString(R.string.kor_translation_action_blocked))
        } else onExecute(source, action, input)
    }
    if (unavailable.any { it.importance == "preferred" }) {
        val fallbacks = unavailable.filter { it.importance == "preferred" }
        AssistChip(onClick = {}, leadingIcon = { Icon(Icons.Default.Info, null) }, label = {
            Text(fallbacks.joinToString(" • ") { it.fallback ?: it.purpose })
        })
    }
    if (block.translationStatus in setOf("stale", "unavailable")) {
        AssistChip(onClick = {}, leadingIcon = { Icon(Icons.Default.Translate, null) }, label = {
            Text(if (block.translationStatus == "stale") stringResource(R.string.kor_traduction_a_actualiser) else stringResource(R.string.kor_traduction_indisponible))
        })
    }
    when (block.kind) {
        "announcement" -> AnnouncementBlock(block)
        "action" -> ActionBlock(surface, block, guardedExecute, onNavigate, onOpenHttps)
        "stats" -> StatsBlock(block)
        "list" -> ListBlock(block, onNavigate, onOpenHttps)
        "checklist" -> ChecklistBlock(surface, block, draft, key, onSaveDraft, onDeleteDraft, guardedExecute)
        "form" -> FormBlock(surface, block, draft, key, onSaveDraft, onDeleteDraft, guardedExecute, onNotice)
        "capture" -> CaptureBlock(surface, block, draft, key, artifacts, db, artifactStore, onSaveDraft, guardedExecute, onNotice)
        "evidence" -> EvidenceBlock(block, onOpenHttps)
        "timeline" -> TimelineBlock(block, onNavigate)
        "map" -> MapBlock(block, onNavigate)
        "compare" -> CompareBlock(block)
        "discussion" -> DiscussionBlock(surface, block, draft, key, onSaveDraft, onDeleteDraft, guardedExecute)
        "media" -> MediaBlock(block, onOpenHttps)
        "relationship" -> RelationshipBlock(block, onNavigate)
        "status" -> StatusBlock(block)
        else -> UnsupportedBlock(block)
    }
}

@Composable
private fun BlockCard(block: MobileBlock, content: @Composable ColumnScope.() -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            block.title?.let { Text(it, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold) }
            block.summary?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
            if (block.translationStatus == "stale") {
                Text(stringResource(R.string.kor_translation_stale_plain) + (block.sourceRevision?.let { stringResource(R.string.kor_translation_source_piece, it.toString()) } ?: "") + (block.translationRevision?.let { stringResource(R.string.kor_translation_piece, it.toString()) } ?: ""), style = MaterialTheme.typography.labelSmall)
            } else if (block.translationStatus == "unavailable") {
                Text(stringResource(R.string.kor_traduction_non_disponible_pour_cette_revision), style = MaterialTheme.typography.labelSmall)
            }
            content()
        }
    }
}

@Composable
private fun AnnouncementBlock(block: MobileBlock) {
    val data = remember(block) { block.data() }
    BlockCard(block) {
        val tone = data.optString("tone", "neutral")
        if (tone == "critical" || tone == "warning") Icon(Icons.Default.Warning, contentDescription = null)
        Text(data.optString("text"))
    }
}

@Composable
private fun ActionBlock(
    surface: MobileSurface,
    block: MobileBlock,
    onExecute: (MobileSurface, MobileAction, JSONObject?) -> Unit,
    onNavigate: (String) -> Unit,
    onOpenHttps: (String?) -> Unit,
) {
    val data = remember(block) { block.data() }
    val actions = remember(block) { data.optJSONArray("actions")?.objects()?.mapNotNull(::parseAction) ?: block.actions }
    BlockCard(block) {
        actions.forEachIndexed { index, action ->
            val click: () -> Unit = {
                when (action.kind) {
                    "navigate" -> action.targetSurfaceRef?.let(onNavigate)
                    "owner_deep_link" -> onOpenHttps(action.deepLink)
                    else -> onExecute(surface, action, null)
                }
                Unit
            }
            if (index == 0) Button(onClick = click, enabled = action.disabledReason == null, modifier = Modifier.fillMaxWidth().heightIn(min = 54.dp)) { Text(action.label) }
            else OutlinedButton(onClick = click, enabled = action.disabledReason == null, modifier = Modifier.fillMaxWidth()) { Text(action.label) }
            action.disabledReason?.let { Text(it, style = MaterialTheme.typography.labelSmall) }
        }
    }
}

@Composable
private fun StatsBlock(block: MobileBlock) {
    val values = remember(block) { block.data().optJSONArray("values")?.objects() ?: emptyList() }
    BlockCard(block) {
        values.chunked(2).forEach { pair ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                pair.forEach { value ->
                    Column(Modifier.weight(1f).padding(vertical = 8.dp)) {
                        Text(value.optString("value"), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.SemiBold)
                        Text(value.optString("label"), style = MaterialTheme.typography.labelMedium)
                        value.optionalString("detail")?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
                    }
                }
                if (pair.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun ListBlock(block: MobileBlock, onNavigate: (String) -> Unit, onOpenHttps: (String?) -> Unit) {
    val data = remember(block) { block.data() }
    val items = remember(block) { data.optJSONArray("items")?.objects() ?: emptyList() }
    BlockCard(block) {
        if (items.isEmpty()) Text(data.optionalString("empty_text") ?: stringResource(R.string.kor_empty_items))
        items.forEach { item ->
            val target = item.optionalString("target_surface_ref")
            val link = item.optionalString("deep_link")
            val clickable = target != null || link != null
            Column(
                Modifier.fillMaxWidth().then(if (clickable) Modifier.clickable { target?.let(onNavigate) ?: onOpenHttps(link) } else Modifier).padding(vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                Text(item.optString("title"), fontWeight = FontWeight.SemiBold)
                item.optionalString("summary")?.let { Text(it) }
                item.optionalString("meta")?.let { Text(it, style = MaterialTheme.typography.labelSmall) }
            }
            HorizontalDivider()
        }
    }
}

@Composable
private fun ChecklistBlock(
    surface: MobileSurface,
    block: MobileBlock,
    draft: JSONObject?,
    draftKey: String,
    onSaveDraft: (String, JSONObject) -> Unit,
    onDeleteDraft: (String) -> Unit,
    onExecute: (MobileSurface, MobileAction, JSONObject?) -> Unit,
) {
    val data = remember(block) { block.data() }
    val items = remember(block) { data.optJSONArray("items")?.objects() ?: emptyList() }
    val initial = remember(draftKey, draft?.toString()) { draft?.optJSONArray("checked")?.strings()?.toSet() ?: emptySet() }
    var checked by remember(draftKey, initial) { mutableStateOf(initial) }
    val submit = remember(block) { parseAction(data.optJSONObject("submit_action")) }
    BlockCard(block) {
        items.forEach { item ->
            val id = item.optString("item_id")
            val ownerState = item.optString("state", "open")
            val ownerConfirmed = ownerState == "confirmed"
            val blocked = ownerState == "blocked"
            val selected = ownerConfirmed || id in checked
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
                Checkbox(
                    checked = selected,
                    enabled = !ownerConfirmed && !blocked,
                    onCheckedChange = { next ->
                        checked = if (next) checked + id else checked - id
                        onSaveDraft(draftKey, JSONObject().put("checked", JSONArray(checked.toList())))
                    },
                )
                Column(Modifier.weight(1f).padding(top = 10.dp)) {
                    Text(item.optString("label"), fontWeight = if (item.optBoolean("required", false)) FontWeight.SemiBold else FontWeight.Normal)
                    item.optionalString("description")?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
                    when (ownerState) {
                        "confirmed" -> Text(stringResource(R.string.kor_confirme_par_le_proprietaire), style = MaterialTheme.typography.labelSmall)
                        "submitted" -> Text(stringResource(R.string.kor_soumis_confirmation_proprietaire_en_attente), style = MaterialTheme.typography.labelSmall)
                        "blocked" -> Text(stringResource(R.string.kor_bloque_par_le_proprietaire), style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
        submit?.let { action ->
            val required = items.filter { it.optBoolean("required", false) && it.optString("state") != "confirmed" }.map { it.optString("item_id") }
            val ready = required.all { it in checked }
            Button(
                onClick = {
                    val payload = JSONObject().put("block_id", block.id).put("checked_item_ids", JSONArray(checked.toList()))
                    onExecute(surface, action, payload)
                    onDeleteDraft(draftKey)
                },
                enabled = ready && action.disabledReason == null,
                modifier = Modifier.fillMaxWidth(),
            ) { Text(action.label) }
            if (!ready) Text(stringResource(R.string.kor_completez_les_etapes_obligatoires_avant_de_soume), style = MaterialTheme.typography.labelSmall)
        }
    }
}

private fun formFieldVisible(field: JSONObject, values: Map<String, String>): Boolean {
    val rule = field.optJSONObject("visible_when") ?: return true
    val source = values[rule.optString("field_id")] ?: ""
    fun scalar(name: String): String? = if (!rule.has(name) || rule.isNull(name)) null else rule.opt(name)?.toString()
    scalar("equals")?.let { return source == it }
    scalar("not_equals")?.let { return source != it }
    rule.optJSONArray("in")?.let { allowed ->
        return (0 until allowed.length()).any { index -> allowed.opt(index)?.toString() == source }
    }
    if (rule.has("truthy")) {
        val truthy = source.isNotBlank() && source.lowercase() !in setOf("false", "0", "no", "null")
        return truthy == rule.optBoolean("truthy")
    }
    return true
}

private fun validateField(context: android.content.Context, field: JSONObject, raw: Any?): String? {
    val required = field.optBoolean("required", false)
    val type = field.optString("type")
    val empty = raw == null || raw == JSONObject.NULL || raw.toString().isBlank() || (raw is JSONArray && raw.length() == 0)
    if (required && empty) return context.getString(R.string.kor_field_required)
    if (empty) return null
    val text = raw.toString()
    field.optInt("min_length", -1).takeIf { it >= 0 }?.let { if (text.length < it) return context.getString(R.string.kor_field_min_length, it) }
    field.optInt("max_length", -1).takeIf { it >= 0 }?.let { if (text.length > it) return context.getString(R.string.kor_field_max_length, it) }
    if (type == "number") {
        val value = text.toDoubleOrNull() ?: return context.getString(R.string.kor_field_invalid_number)
        if (field.has("min") && !field.isNull("min") && value < field.getDouble("min")) return context.getString(R.string.kor_field_too_small)
        if (field.has("max") && !field.isNull("max") && value > field.getDouble("max")) return context.getString(R.string.kor_field_too_large)
    }
    if (type == "date" && runCatching { java.time.LocalDate.parse(text) }.isFailure) return context.getString(R.string.kor_field_date)
    if (type == "time" && runCatching { java.time.LocalTime.parse(text) }.isFailure) return context.getString(R.string.kor_field_time)
    if (type == "acknowledgement" && required && raw != true && text != "true") return context.getString(R.string.kor_field_ack)
    return null
}

@Composable
private fun FormBlock(
    surface: MobileSurface,
    block: MobileBlock,
    draft: JSONObject?,
    draftKey: String,
    onSaveDraft: (String, JSONObject) -> Unit,
    onDeleteDraft: (String) -> Unit,
    onExecute: (MobileSurface, MobileAction, JSONObject?) -> Unit,
    onNotice: (String) -> Unit,
) {
    val context = LocalContext.current
    val data = remember(block) { block.data() }
    val fields = remember(block) { data.optJSONArray("fields")?.objects() ?: emptyList() }
    val initial = remember(draftKey, draft?.toString()) { draft?.optJSONObject("values")?.stringMap() ?: emptyMap() }
    var values by remember(draftKey, initial) { mutableStateOf(initial) }
    var attempted by remember(draftKey) { mutableStateOf(false) }
    fun persist(next: Map<String, String>) {
        values = next
        onSaveDraft(draftKey, JSONObject().put("values", JSONObject(next)))
    }
    val visibleFields = fields.filter { formFieldVisible(it, values) }
    val errors = visibleFields.associate { field -> field.optString("field_id") to validateField(context, field, values[field.optString("field_id")]) }
    BlockCard(block) {
        visibleFields.forEach { field ->
            val id = field.optString("field_id")
            val label = field.optString("label") + if (field.optBoolean("required", false)) " *" else ""
            val type = field.optString("type")
            val current = values[id] ?: ""
            when (type) {
                "long_text" -> OutlinedTextField(current, { persist(values + (id to it)) }, label = { Text(label) }, modifier = Modifier.fillMaxWidth(), minLines = 3, maxLines = 8)
                "number" -> OutlinedTextField(current, { persist(values + (id to it)) }, label = { Text(label) }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), suffix = { field.optionalString("unit")?.let { Text(it) } }, modifier = Modifier.fillMaxWidth())
                "boolean", "acknowledgement" -> Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(current == "true", { persist(values + (id to it.toString())) })
                    Text(label)
                }
                "single_choice" -> {
                    Text(label, style = MaterialTheme.typography.labelLarge)
                    field.optJSONArray("options")?.objects()?.forEach { option ->
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(current == option.optString("value"), { persist(values + (id to option.optString("value"))) })
                            Text(option.optString("label"))
                        }
                    }
                }
                "multi_choice" -> {
                    val selected = current.split('|').filter(String::isNotBlank).toSet()
                    Text(label, style = MaterialTheme.typography.labelLarge)
                    field.optJSONArray("options")?.objects()?.forEach { option ->
                        val optionValue = option.optString("value")
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(optionValue in selected, { checked ->
                                val next = if (checked) selected + optionValue else selected - optionValue
                                persist(values + (id to next.joinToString("|")))
                            })
                            Text(option.optString("label"))
                        }
                    }
                }
                else -> OutlinedTextField(current, { persist(values + (id to it)) }, label = { Text(label) }, supportingText = { field.optionalString("help")?.let { Text(it) } }, modifier = Modifier.fillMaxWidth(), singleLine = type != "long_text")
            }
            if (attempted) errors[id]?.let { Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.labelSmall) }
        }
        parseAction(data.optJSONObject("submit_action"))?.let { action ->
            Button(onClick = {
                attempted = true
                if (errors.values.none { it != null }) {
                    val payload = JSONObject().put("block_id", block.id).put("values", JSONObject(values))
                    onExecute(surface, action, payload)
                    onDeleteDraft(draftKey)
                } else onNotice(context.getString(R.string.kor_verify_form))
            }, modifier = Modifier.fillMaxWidth(), enabled = action.disabledReason == null) {
                Text(data.optionalString("submit_label") ?: action.label)
            }
        }
    }
}

@Composable
private fun CaptureBlock(
    surface: MobileSurface,
    block: MobileBlock,
    draft: JSONObject?,
    draftKey: String,
    artifacts: List<AdaptiveArtifactView>,
    db: KorDatabase,
    store: ArtifactStore,
    onSaveDraft: (String, JSONObject) -> Unit,
    onExecute: (MobileSurface, MobileAction, JSONObject?) -> Unit,
    onNotice: (String) -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val data = remember(block) { block.data() }
    val modes = remember(block) { data.optJSONArray("modes")?.strings() ?: emptyList() }
    val maxItems = data.optInt("max_items", 10).coerceIn(1, 20)
    val relevantArtifacts = artifacts.filter { it.metadata.surfaceId == surface.id && it.metadata.blockId == block.id && it.row.state != "delete_pending" }
    var inlineCaptures by remember(draftKey, draft?.toString()) { mutableStateOf(draft?.optJSONArray("captures")?.objects() ?: emptyList()) }
    var pendingPhoto by remember { mutableStateOf<File?>(null) }
    var pendingPhotoUri by remember { mutableStateOf<Uri?>(null) }
    val audio = remember { AudioCaptureController(context, store) }
    var recording by remember { mutableStateOf(false) }

    fun saveInline(next: List<JSONObject>) {
        inlineCaptures = next
        onSaveDraft(draftKey, JSONObject().put("captures", JSONArray(next)))
    }
    suspend fun importPhoto(file: File) {
        runCatching { store.importBytes(db, file.readBytes(), "image/jpeg", context.getString(R.string.kor_photo), surface.id, block.id, file.name) }
            .onSuccess { onNotice(context.getString(R.string.kor_photo_saved)) }
            .onFailure { onNotice(context.getString(R.string.kor_photo_save_failed, it.message ?: context.getString(R.string.kor_capture_generic_error))) }
        file.delete()
    }
    suspend fun importAudio(file: File) {
        runCatching { store.importBytes(db, file.readBytes(), "audio/mp4", context.getString(R.string.kor_audio_note), surface.id, block.id, file.name) }
            .onSuccess { onNotice(context.getString(R.string.kor_audio_saved)) }
            .onFailure { onNotice(context.getString(R.string.kor_audio_save_failed, it.message ?: context.getString(R.string.kor_capture_generic_error))) }
        file.delete()
    }
    val photoLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { ok ->
        val file = pendingPhoto
        pendingPhoto = null; pendingPhotoUri = null
        if (ok && file != null) scope.launch { withContext(Dispatchers.IO) { importPhoto(file) } } else file?.delete()
    }
    val fileLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) scope.launch {
            val type = context.contentResolver.getType(uri) ?: "application/octet-stream"
            runCatching { store.importUri(db, uri, type, context.getString(R.string.kor_fichier), surface.id, block.id, uri.lastPathSegment) }
                .onSuccess { onNotice(context.getString(R.string.kor_file_saved)) }
                .onFailure { onNotice(context.getString(R.string.kor_file_import_failed, it.message ?: context.getString(R.string.kor_capture_generic_error))) }
        }
    }
    val qrLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) result.data?.getStringExtra(QrScannerActivity.EXTRA_VALUE)?.let { value ->
            saveInline(inlineCaptures + JSONObject().put("kind", "qr").put("value", value).put("captured_at", Instant.now().toString()))
        }
    }
    var permissionContinuation by remember { mutableStateOf<(() -> Unit)?>(null) }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        val action = permissionContinuation; permissionContinuation = null
        if (granted) action?.invoke() else onNotice(context.getString(R.string.kor_permission_denied))
    }
    fun withCapability(name: String, action: () -> Unit) {
        val state = DeviceCapabilities.resolve(context, name)
        when {
            !state.available -> onNotice(context.getString(R.string.kor_capability_unavailable))
            state.granted || state.permission == null -> action()
            else -> { permissionContinuation = action; permissionLauncher.launch(state.permission) }
        }
    }
    fun captureLocation() = withCapability("location") {
        scope.launch {
            val location = runCatching { currentLocation(context) }.getOrNull()
            if (location == null) onNotice(context.getString(R.string.kor_location_unavailable)) else {
                saveInline(inlineCaptures + JSONObject()
                    .put("kind", "location").put("latitude", location.latitude).put("longitude", location.longitude)
                    .put("accuracy_m", location.accuracy.toDouble()).put("observed_at", Instant.ofEpochMilli(location.time).toString()))
                onNotice(context.getString(R.string.kor_location_draft_saved))
            }
        }
    }
    BlockCard(block) {
        if (relevantArtifacts.size + inlineCaptures.size >= maxItems) Text(stringResource(R.string.kor_capture_limit, maxItems), style = MaterialTheme.typography.labelMedium)
        relevantArtifacts.forEach { artifact ->
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Attachment, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Column(Modifier.weight(1f)) {
                    Text(artifact.metadata.title)
                    Text(when (artifact.row.state) { "uploaded" -> stringResource(R.string.kor_artifact_uploaded); "failed" -> stringResource(R.string.kor_artifact_failed); "delete_pending" -> stringResource(R.string.kor_artifact_delete_pending); else -> stringResource(R.string.kor_artifact_waiting) }, style = MaterialTheme.typography.labelSmall)
                }
                if (artifact.row.state == "failed") {
                    TextButton(onClick = {
                        scope.launch {
                            withContext(Dispatchers.IO) { db.dao().updateAdaptiveArtifact(artifact.row.copy(state = "queued")) }
                            onNotice(context.getString(R.string.kor_retry_scheduled))
                        }
                    }) { Text(stringResource(R.string.kor_reessayer)) }
                }
                IconButton(onClick = {
                    scope.launch {
                        withContext(Dispatchers.IO) {
                            if (artifact.row.remoteRef == null) store.delete(db, artifact.row)
                            else db.dao().updateAdaptiveArtifact(artifact.row.copy(state = "delete_pending"))
                        }
                        onNotice(context.getString(R.string.kor_capture_removed))
                    }
                }, enabled = artifact.row.state != "delete_pending") { Icon(Icons.Default.Delete, contentDescription = stringResource(R.string.kor_supprimer)) }
            }
        }
        inlineCaptures.forEach { capture ->
            Text(when (capture.optString("kind")) {
                "qr" -> stringResource(R.string.kor_qr_value, capture.optString("value").take(80))
                "location" -> stringResource(R.string.kor_location_value, capture.optDouble("latitude"), capture.optDouble("longitude"))
                else -> capture.toString().take(120)
            }, style = MaterialTheme.typography.bodySmall)
        }
        val room = relevantArtifacts.size + inlineCaptures.size < maxItems
        Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if ("photo" in modes) AssistChip(enabled = room, onClick = { withCapability("camera") {
                val (file, uri) = store.temporaryPhotoUri(); pendingPhoto = file; pendingPhotoUri = uri; photoLauncher.launch(uri)
            } }, label = { Text(stringResource(R.string.kor_photo)) }, leadingIcon = { Icon(Icons.Default.PhotoCamera, null) })
            if ("file" in modes) AssistChip(enabled = room, onClick = { fileLauncher.launch(data.optJSONArray("accepted_media_types")?.strings()?.toTypedArray() ?: arrayOf("*/*")) }, label = { Text(stringResource(R.string.kor_fichier)) }, leadingIcon = { Icon(Icons.Default.AttachFile, null) })
            if ("qr" in modes) AssistChip(enabled = room, onClick = { withCapability("qr_scan") { qrLauncher.launch(Intent(context, QrScannerActivity::class.java)) } }, label = { Text(stringResource(R.string.kor_scanner_qr)) }, leadingIcon = { Icon(Icons.Default.QrCodeScanner, null) })
            if ("location" in modes) AssistChip(enabled = room, onClick = { captureLocation() }, label = { Text(stringResource(R.string.kor_position)) }, leadingIcon = { Icon(Icons.Default.MyLocation, null) })
            if ("audio" in modes) AssistChip(enabled = room || recording, onClick = {
                withCapability("microphone") {
                    if (!recording) runCatching { audio.start(); recording = true }.onFailure { onNotice(context.getString(R.string.kor_audio_start_failed)) }
                    else {
                        val file = audio.stop(); recording = false
                        if (file != null) scope.launch { withContext(Dispatchers.IO) { importAudio(file) } }
                    }
                }
            }, label = { Text(if (recording) stringResource(R.string.kor_audio_stop) else stringResource(R.string.kor_audio_start)) }, leadingIcon = { Icon(if (recording) Icons.Default.Stop else Icons.Default.Mic, null) })
        }
        parseAction(data.optJSONObject("submit_action"))?.let { action ->
            Button(onClick = {
                val payload = JSONObject()
                    .put("block_id", block.id)
                    .put("artifact_ids", JSONArray(relevantArtifacts.map { it.row.id }))
                    .put("captures", JSONArray(inlineCaptures))
                onExecute(surface, action, payload)
            }, modifier = Modifier.fillMaxWidth(), enabled = (relevantArtifacts.isNotEmpty() || inlineCaptures.isNotEmpty()) && action.disabledReason == null) { Text(action.label) }
        }
    }
    DisposableEffect(Unit) { onDispose { if (recording) audio.cancel() } }
}

@Composable
private fun EvidenceBlock(block: MobileBlock, onOpenHttps: (String?) -> Unit) {
    val items = remember(block) { block.data().optJSONArray("items")?.objects() ?: emptyList() }
    BlockCard(block) {
        items.forEach { item ->
            Column(Modifier.fillMaxWidth().padding(vertical = 5.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(item.optString("title"), fontWeight = FontWeight.SemiBold)
                item.optionalString("source")?.let { Text(stringResource(R.string.kor_source_value, it), style = MaterialTheme.typography.bodySmall) }
                item.optionalString("verification_status")?.let { Text(stringResource(R.string.kor_verification_value, it), style = MaterialTheme.typography.labelSmall) }
                item.optionalString("sync_status")?.let { Text(stringResource(R.string.kor_sync_value, it), style = MaterialTheme.typography.labelSmall) }
                item.optionalString("digest_sha256")?.let { Text(stringResource(R.string.kor_sha_preview, it.take(16)), style = MaterialTheme.typography.labelSmall) }
                item.optionalString("deep_link")?.let { TextButton(onClick = { onOpenHttps(it) }) { Text(stringResource(R.string.kor_ouvrir_la_source)) } }
            }
            HorizontalDivider()
        }
    }
}

@Composable
private fun TimelineBlock(block: MobileBlock, onNavigate: (String) -> Unit) {
    val events = remember(block) { block.data().optJSONArray("events")?.objects() ?: emptyList() }
    BlockCard(block) {
        events.forEach { event ->
            Row(Modifier.fillMaxWidth().padding(vertical = 6.dp), verticalAlignment = Alignment.Top) {
                Icon(Icons.Default.Circle, contentDescription = null, modifier = Modifier.size(12.dp).padding(top = 4.dp))
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(event.optString("title"), fontWeight = FontWeight.SemiBold)
                    event.optionalString("summary")?.let { Text(it) }
                    val times = listOfNotNull(
                        event.optionalString("observed_at")?.let { stringResource(R.string.kor_observed_at, it) },
                        event.optionalString("recorded_at")?.let { stringResource(R.string.kor_recorded_at, it) },
                        event.optionalString("synced_at")?.let { stringResource(R.string.kor_synced_at, it) },
                    )
                    if (times.isNotEmpty()) Text(times.joinToString(" • "), style = MaterialTheme.typography.labelSmall)
                    event.optionalString("actor")?.let { Text(it, style = MaterialTheme.typography.labelSmall) }
                    event.optionalString("target_surface_ref")?.let { target -> TextButton(onClick = { onNavigate(target) }) { Text(stringResource(R.string.kor_voir)) } }
                }
            }
        }
    }
}

@Composable
private fun MapBlock(block: MobileBlock, onNavigate: (String) -> Unit) {
    val points = remember(block) { block.data().optJSONArray("points")?.objects() ?: emptyList() }
    BlockCard(block) {
        if (points.isNotEmpty()) {
            val lats = points.map { it.optDouble("latitude") }
            val lons = points.map { it.optDouble("longitude") }
            val minLat = lats.minOrNull() ?: 0.0; val maxLat = lats.maxOrNull() ?: 0.0
            val minLon = lons.minOrNull() ?: 0.0; val maxLon = lons.maxOrNull() ?: 0.0
            val routeColor = MaterialTheme.colorScheme.primary
            val pointColor = MaterialTheme.colorScheme.error
            Canvas(Modifier.fillMaxWidth().height(180.dp)) {
                val latSpan = max(maxLat - minLat, 0.0001)
                val lonSpan = max(maxLon - minLon, 0.0001)
                if (block.data().optBoolean("show_route", false) && points.size > 1) {
                    val route = points.map { p ->
                        val x = ((p.optDouble("longitude") - minLon) / lonSpan * size.width).toFloat()
                        val y = (size.height - (p.optDouble("latitude") - minLat) / latSpan * size.height).toFloat()
                        Offset(x, y)
                    }
                    route.zipWithNext().forEach { (a, b) -> drawLine(routeColor, a, b, strokeWidth = 4f) }
                }
                points.forEach { p ->
                    val x = ((p.optDouble("longitude") - minLon) / lonSpan * size.width).toFloat()
                    val y = (size.height - (p.optDouble("latitude") - minLat) / latSpan * size.height).toFloat()
                    drawCircle(pointColor, radius = 10f, center = Offset(x, y))
                }
            }
        }
        Text(stringResource(R.string.kor_vue_accessible_des_lieux), style = MaterialTheme.typography.labelMedium)
        points.forEach { point ->
            val target = point.optionalString("target_surface_ref")
            Row(Modifier.fillMaxWidth().then(if (target != null) Modifier.clickable { onNavigate(target) } else Modifier).padding(vertical = 5.dp)) {
                Icon(Icons.Default.Place, null)
                Spacer(Modifier.width(8.dp))
                Column {
                    Text(point.optString("label"), fontWeight = FontWeight.SemiBold)
                    Text("%.5f, %.5f".format(point.optDouble("latitude"), point.optDouble("longitude")), style = MaterialTheme.typography.labelSmall)
                    point.optionalString("observed_at")?.let { Text(stringResource(R.string.kor_position_observed, it), style = MaterialTheme.typography.labelSmall) }
                    if (point.has("precision_m") && !point.isNull("precision_m")) Text(stringResource(R.string.kor_precision, point.optDouble("precision_m").toInt()), style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}

@Composable
private fun CompareBlock(block: MobileBlock) {
    val data = remember(block) { block.data() }
    val criteria = remember(block) { data.optJSONArray("criteria")?.objects() ?: emptyList() }
    val options = remember(block) { data.optJSONArray("options")?.objects() ?: emptyList() }
    BlockCard(block) {
        options.forEach { option ->
            Text(option.optString("label"), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            val values = option.optJSONObject("values") ?: JSONObject()
            criteria.forEach { criterion ->
                val id = criterion.optString("criterion_id")
                Row(Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
                    Text(criterion.optString("label"), modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                    Text(if (values.has(id) && !values.isNull(id)) values.opt(id).toString() else "—", modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                }
            }
            HorizontalDivider(Modifier.padding(vertical = 6.dp))
        }
        data.optionalString("decision_ref")?.let { Text(stringResource(R.string.kor_owner_decision, it), style = MaterialTheme.typography.labelSmall) }
    }
}

@Composable
private fun DiscussionBlock(
    surface: MobileSurface,
    block: MobileBlock,
    draft: JSONObject?,
    draftKey: String,
    onSaveDraft: (String, JSONObject) -> Unit,
    onDeleteDraft: (String) -> Unit,
    onExecute: (MobileSurface, MobileAction, JSONObject?) -> Unit,
) {
    val data = remember(block) { block.data() }
    val messages = remember(block) { data.optJSONArray("messages")?.objects() ?: emptyList() }
    var message by remember(draftKey, draft?.toString()) { mutableStateOf(draft?.optString("message", "") ?: "") }
    BlockCard(block) {
        messages.takeLast(20).forEach { item ->
            Column(Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
                Row(Modifier.fillMaxWidth()) {
                    Text(item.optionalString("author") ?: "", fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                    Text(item.optString("created_at"), style = MaterialTheme.typography.labelSmall)
                }
                Text(item.optString("body"))
            }
            HorizontalDivider()
        }
        parseAction(data.optJSONObject("submit_action"))?.let { action ->
            OutlinedTextField(message, { next -> message = next; onSaveDraft(draftKey, JSONObject().put("message", next)) }, label = { Text(data.optionalString("placeholder") ?: stringResource(R.string.kor_contribution_placeholder)) }, modifier = Modifier.fillMaxWidth(), minLines = 2)
            Button(onClick = {
                onExecute(surface, action, JSONObject().put("block_id", block.id).put("message", message))
                message = ""; onDeleteDraft(draftKey)
            }, enabled = message.isNotBlank() && action.disabledReason == null, modifier = Modifier.align(Alignment.End)) { Text(action.label) }
        }
    }
}

@Composable
private fun MediaBlock(block: MobileBlock, onOpenHttps: (String?) -> Unit) {
    val items = remember(block) { block.data().optJSONArray("items")?.objects() ?: emptyList() }
    BlockCard(block) {
        items.forEach { media ->
            Column(Modifier.fillMaxWidth().padding(vertical = 6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                media.optionalString("title")?.let { Text(it, fontWeight = FontWeight.SemiBold) }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    AssistChip(onClick = {}, label = { Text(media.optString("kind")) })
                    media.optionalString("locale")?.let { AssistChip(onClick = {}, label = { Text(it) }) }
                    if (media.optBoolean("superseded", false)) AssistChip(onClick = {}, label = { Text(stringResource(R.string.kor_remplace)) }, leadingIcon = { Icon(Icons.Default.Warning, null) })
                    when (media.optionalString("translation_status")) {
                        "stale" -> AssistChip(onClick = {}, label = { Text(stringResource(R.string.kor_traduction_a_actualiser)) }, leadingIcon = { Icon(Icons.Default.Translate, null) })
                        "unavailable" -> AssistChip(onClick = {}, label = { Text(stringResource(R.string.kor_traduction_indisponible)) }, leadingIcon = { Icon(Icons.Default.Translate, null) })
                    }
                }
                val hideTranslation = media.optionalString("translation_status") in setOf("stale", "unavailable") && media.optionalString("translation_policy") == "hide"
                if (!hideTranslation) media.optionalString("text")?.let { Text(it) }
                if (!hideTranslation) media.optionalString("transcript")?.let { transcript ->
                    var expanded by remember(media.optString("media_id")) { mutableStateOf(false) }
                    Text(if (expanded) transcript else transcript.take(320) + if (transcript.length > 320) "…" else "")
                    if (transcript.length > 320) TextButton(onClick = { expanded = !expanded }) { Text(if (expanded) stringResource(R.string.kor_media_reduce) else stringResource(R.string.kor_media_expand)) }
                }
                media.optionalString("uri")?.let { uri -> OutlinedButton(onClick = { onOpenHttps(uri) }) { Text(stringResource(R.string.kor_ouvrir_le_media)) } }
                media.optionalString("source_ref")?.let { Text(stringResource(R.string.kor_source_value, it), style = MaterialTheme.typography.labelSmall) }
            }
            HorizontalDivider()
        }
    }
}

@Composable
private fun RelationshipBlock(block: MobileBlock, onNavigate: (String) -> Unit) {
    val data = remember(block) { block.data() }
    val nodes = remember(block) { data.optJSONArray("nodes")?.objects() ?: emptyList() }
    val edges = remember(block) { data.optJSONArray("edges")?.objects() ?: emptyList() }
    val byId = remember(nodes) { nodes.associateBy { it.optString("node_id") } }
    BlockCard(block) {
        Text(stringResource(R.string.kor_relations), style = MaterialTheme.typography.labelMedium)
        edges.take(100).forEach { edge ->
            val from = byId[edge.optString("from")]?.optString("label") ?: edge.optString("from")
            val toNode = byId[edge.optString("to")]
            val to = toNode?.optString("label") ?: edge.optString("to")
            val relation = edge.optionalString("label")?.let { " — $it → " } ?: " → "
            TextButton(onClick = { toNode?.optionalString("target_surface_ref")?.let(onNavigate) }, enabled = toNode?.optionalString("target_surface_ref") != null) {
                Text(from + relation + to)
            }
        }
        if (edges.isEmpty()) nodes.forEach { node -> Text("• ${node.optString("label")}") }
    }
}

@Composable
private fun StatusBlock(block: MobileBlock) {
    val items = remember(block) { block.data().optJSONArray("items")?.objects() ?: emptyList() }
    BlockCard(block) {
        items.forEach { item ->
            Row(Modifier.fillMaxWidth().padding(vertical = 5.dp), verticalAlignment = Alignment.Top) {
                Icon(Icons.Default.Info, null)
                Spacer(Modifier.width(8.dp))
                Column(Modifier.weight(1f)) {
                    Text(item.optString("label"), fontWeight = FontWeight.SemiBold)
                    Text(item.optString("state"))
                    item.optionalString("detail")?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
                    item.optionalString("updated_at")?.let { Text(it, style = MaterialTheme.typography.labelSmall) }
                }
            }
        }
    }
}

@Composable
private fun UnsupportedBlock(block: MobileBlock) {
    BlockCard(block) {
        Icon(Icons.Default.ExtensionOff, contentDescription = null)
        Text(stringResource(R.string.kor_ce_contenu_utilise_une_presentation_non_prise_en))
        block.accessibility?.alternative?.let { Text(it) }
        Text(stringResource(R.string.kor_block_kind, block.kind), style = MaterialTheme.typography.labelSmall)
    }
}
