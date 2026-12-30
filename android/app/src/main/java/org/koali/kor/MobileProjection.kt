package org.koali.kor

import org.json.JSONArray
import org.json.JSONObject
import java.net.URI
import java.time.Instant

data class MobileOwner(val system: String, val surfaceRef: String, val deepLink: String?)
data class MobileWorld(val ref: String, val title: String)
data class MobileNavigation(
    val destinationRef: String,
    val stableKey: String?,
    val label: String,
    val icon: String?,
    val group: String?,
    val order: Int,
    val primary: Boolean,
    val primaryCandidate: Boolean,
    val parentSurfaceRef: String?,
)
data class MobilePresentation(val title: String, val announcement: String?, val body: String?)
data class MobileAttention(
    val kind: String = "none",
    val classKey: String? = null,
    val priorityBand: Int = 0,
    val required: Boolean = false,
    val unread: Boolean = false,
    val changed: Boolean = false,
    val dueAt: Instant? = null,
    val badge: String? = null,
    val reason: String? = null,
    val groupingKey: String? = null,
    val dismissible: Boolean? = null,
    val snoozeAllowed: Boolean? = null,
    val maxSnoozeMinutes: Int? = null,
)
data class MobilePromotion(
    val eligible: Boolean = false,
    val placements: Set<String> = emptySet(),
    val ownerWeight: Int = 0,
    val reason: String? = null,
    val startsAt: Instant? = null,
    val expiresAt: Instant? = null,
)
data class MobileContinuation(
    val resumable: Boolean,
    val progress: Double?,
    val resumeSurfaceRef: String?,
    val label: String?,
)
data class MobileAction(
    val label: String,
    val kind: String,
    val targetSurfaceRef: String?,
    val deepLink: String?,
    val ownerActionRef: String?,
    val requiresConfirmation: Boolean,
    val disabledReason: String? = null,
)
data class MobileStat(val label: String, val value: String)
data class MobileItem(
    val ref: String,
    val title: String,
    val summary: String?,
    val meta: String?,
    val targetSurfaceRef: String?,
    val deepLink: String?,
    val revision: Int? = null,
    val attention: MobileAttention = MobileAttention(),
    val promotion: MobilePromotion = MobilePromotion(),
)
data class MobileFreshness(
    val observedAt: Instant?,
    val staleAfter: Instant?,
    val expiresAt: Instant?,
    val policy: String,
)
data class MobileInterruption(
    val level: String = "none",
    val allowedCrossWorld: Boolean = false,
    val requiresAcknowledgement: Boolean = false,
    val acknowledgementActionRef: String? = null,
    val expiresAt: Instant? = null,
    val reason: String? = null,
    val disclosureTitle: String? = null,
    val disclosureBody: String? = null,
)
data class MobileCapabilityRequirement(
    val capability: String,
    val importance: String,
    val purpose: String,
    val fallback: String?,
)
data class MobileAccessibility(val label: String?, val hint: String?, val alternative: String?)
data class MobileBlock(
    val id: String,
    val kind: String,
    val title: String?,
    val summary: String?,
    val revision: Int?,
    val contentLocale: String?,
    val sourceRevision: String?,
    val translationRevision: String?,
    val translationStatus: String?,
    val translationPolicy: String?,
    val ownerRef: String?,
    val actions: List<MobileAction>,
    val capabilities: List<MobileCapabilityRequirement>,
    val accessibility: MobileAccessibility?,
    private val dataJson: String,
) {
    fun data(): JSONObject = JSONObject(dataJson)
}
data class MobileSurface(
    val specVersion: String,
    val id: String,
    val owner: MobileOwner,
    val world: MobileWorld,
    val navigation: MobileNavigation,
    val presentation: MobilePresentation,
    val intent: String?,
    val revision: Int,
    val updatedAt: Instant,
    val freshness: MobileFreshness?,
    val interruption: MobileInterruption?,
    val attention: MobileAttention,
    val promotion: MobilePromotion,
    val continuation: MobileContinuation?,
    val primaryAction: MobileAction?,
    val secondaryActions: List<MobileAction>,
    val stats: List<MobileStat>,
    val items: List<MobileItem>,
    val blocks: List<MobileBlock>,
    val createdAt: Instant,
    val expiresAt: Instant?,
) {
    fun isExpired(now: Instant = Instant.now()): Boolean =
        listOfNotNull(expiresAt, freshness?.expiresAt).minOrNull()?.let { !it.isAfter(now) } ?: false

    val expired: Boolean get() = isExpired()
}

internal fun JSONObject.optionalString(name: String): String? =
    if (!has(name) || isNull(name)) null else optString(name).takeIf { it.isNotBlank() }

internal fun JSONObject.optionalInstant(name: String): Instant? = optionalString(name)?.let { runCatching { Instant.parse(it) }.getOrNull() }

internal fun parseAction(value: JSONObject?): MobileAction? {
    if (value == null) return null
    return runCatching {
        MobileAction(
            label = value.getString("label"),
            kind = value.getString("kind"),
            targetSurfaceRef = value.optionalString("target_surface_ref"),
            deepLink = value.optionalString("deep_link"),
            ownerActionRef = value.optionalString("owner_action_ref"),
            requiresConfirmation = value.optBoolean("requires_confirmation", false),
            disabledReason = value.optionalString("disabled_reason"),
        )
    }.getOrNull()
}

internal fun parseAttention(value: JSONObject?): MobileAttention {
    if (value == null) return MobileAttention()
    return MobileAttention(
        kind = value.optString("kind", "none"),
        classKey = value.optionalString("class"),
        priorityBand = value.optInt("priority_band", 0).coerceIn(0, 9),
        required = value.optBoolean("required", false),
        unread = value.optBoolean("unread", false),
        changed = value.optBoolean("changed", false),
        dueAt = value.optionalInstant("due_at"),
        badge = value.optionalString("badge"),
        reason = value.optionalString("reason"),
        groupingKey = value.optionalString("grouping_key"),
        dismissible = if (value.has("dismissible") && !value.isNull("dismissible")) value.getBoolean("dismissible") else null,
        snoozeAllowed = if (value.has("snooze_allowed") && !value.isNull("snooze_allowed")) value.getBoolean("snooze_allowed") else null,
        maxSnoozeMinutes = if (value.has("max_snooze_minutes") && !value.isNull("max_snooze_minutes")) value.getInt("max_snooze_minutes") else null,
    )
}

internal fun parsePromotion(value: JSONObject?): MobilePromotion {
    if (value == null) return MobilePromotion()
    val placements = value.optJSONArray("placements")?.let { a ->
        buildSet { for (i in 0 until a.length()) add(a.optString(i)) }
    } ?: emptySet()
    return MobilePromotion(
        eligible = value.optBoolean("eligible", false),
        placements = placements,
        ownerWeight = value.optInt("owner_weight", 0).coerceIn(-100, 100),
        reason = value.optionalString("reason"),
        startsAt = value.optionalInstant("starts_at"),
        expiresAt = value.optionalInstant("expires_at"),
    )
}

private fun parseFreshness(value: JSONObject?): MobileFreshness? {
    if (value == null) return null
    return MobileFreshness(
        observedAt = value.optionalInstant("observed_at"),
        staleAfter = value.optionalInstant("stale_after"),
        expiresAt = value.optionalInstant("expires_at"),
        policy = value.optString("policy", "informational"),
    )
}

private fun parseInterruption(value: JSONObject?): MobileInterruption? {
    if (value == null) return null
    return MobileInterruption(
        level = value.optString("level", "none"),
        allowedCrossWorld = value.optBoolean("allowed_cross_world", false),
        requiresAcknowledgement = value.optBoolean("requires_acknowledgement", false),
        acknowledgementActionRef = value.optionalString("acknowledgement_action_ref"),
        expiresAt = value.optionalInstant("expires_at"),
        reason = value.optionalString("reason"),
        disclosureTitle = value.optionalString("disclosure_title"),
        disclosureBody = value.optionalString("disclosure_body"),
    )
}

private fun parseCapabilities(value: JSONArray?): List<MobileCapabilityRequirement> = buildList {
    if (value == null) return@buildList
    for (i in 0 until value.length()) {
        val item = value.optJSONObject(i) ?: continue
        val capability = item.optionalString("capability") ?: continue
        val importance = item.optionalString("importance") ?: continue
        val purpose = item.optionalString("purpose") ?: continue
        add(MobileCapabilityRequirement(capability, importance, purpose, item.optionalString("fallback")))
    }
}

private fun parseBlock(value: JSONObject?): MobileBlock? {
    if (value == null) return null
    return runCatching {
        val actions = value.optJSONArray("actions")?.let { a ->
            buildList { for (i in 0 until a.length()) parseAction(a.optJSONObject(i))?.let(::add) }
        } ?: emptyList()
        val accessibility = value.optJSONObject("accessibility")?.let {
            MobileAccessibility(it.optionalString("label"), it.optionalString("hint"), it.optionalString("alternative"))
        }
        MobileBlock(
            id = value.getString("block_id"),
            kind = value.getString("kind"),
            title = value.optionalString("title"),
            summary = value.optionalString("summary"),
            revision = if (value.has("revision") && !value.isNull("revision")) value.getInt("revision") else null,
            contentLocale = value.optionalString("content_locale"),
            sourceRevision = value.opt("source_revision")?.takeUnless { it == JSONObject.NULL }?.toString(),
            translationRevision = value.opt("translation_revision")?.takeUnless { it == JSONObject.NULL }?.toString(),
            translationStatus = value.optionalString("translation_status"),
            translationPolicy = value.optionalString("translation_policy"),
            ownerRef = value.optionalString("owner_ref"),
            actions = actions,
            capabilities = parseCapabilities(value.optJSONArray("capability_requirements")),
            accessibility = accessibility,
            dataJson = value.getJSONObject("data").toString(),
        )
    }.getOrNull()
}

private fun parseItem(item: JSONObject): MobileItem = MobileItem(
    ref = item.getString("item_ref"),
    title = item.getString("title"),
    summary = item.optionalString("summary"),
    meta = item.optionalString("meta"),
    targetSurfaceRef = item.optionalString("target_surface_ref"),
    deepLink = item.optionalString("deep_link"),
    revision = if (item.has("revision") && !item.isNull("revision")) item.getInt("revision") else null,
    attention = parseAttention(item.optJSONObject("attention")),
    promotion = parsePromotion(item.optJSONObject("promotion")),
)

fun parseMobileSurface(value: JSONObject): MobileSurface? = runCatching {
    val spec = value.getString("surface_specversion")
    require(spec in setOf("kor.surface/1.0", "kor.surface/1.1", "kor.surface/1.2"))
    val owner = value.getJSONObject("owner")
    val world = value.getJSONObject("world")
    val navigation = value.getJSONObject("navigation")
    val presentation = value.getJSONObject("presentation")
    val createdAt = Instant.parse(value.getString("created_at"))
    val stats = value.optJSONArray("stats")?.let { a ->
        buildList { for (i in 0 until a.length()) a.optJSONObject(i)?.let { add(MobileStat(it.getString("label"), it.getString("value"))) } }
    } ?: emptyList()
    val items = value.optJSONArray("items")?.let { a ->
        buildList { for (i in 0 until a.length()) a.optJSONObject(i)?.let { add(parseItem(it)) } }
    } ?: emptyList()
    val secondary = value.optJSONArray("secondary_actions")?.let { a ->
        buildList { for (i in 0 until a.length()) parseAction(a.optJSONObject(i))?.let(::add) }
    } ?: emptyList()
    val continuation = value.optJSONObject("continuation")?.let {
        MobileContinuation(
            resumable = it.optBoolean("resumable", false),
            progress = if (it.has("progress") && !it.isNull("progress")) it.optDouble("progress") else null,
            resumeSurfaceRef = it.optionalString("resume_surface_ref"),
            label = it.optionalString("label"),
        )
    }
    val blocks = value.optJSONArray("blocks")?.let { a ->
        buildList { for (i in 0 until a.length()) parseBlock(a.optJSONObject(i))?.let(::add) }
    } ?: emptyList()
    val revision = if (value.has("revision") && !value.isNull("revision")) value.getInt("revision") else 0
    val updatedAt = value.optionalInstant("updated_at") ?: createdAt
    MobileSurface(
        specVersion = spec,
        id = value.getString("surface_id"),
        owner = MobileOwner(owner.getString("system"), owner.getString("surface_ref"), owner.optionalString("deep_link")),
        world = MobileWorld(world.getString("world_ref"), world.getString("title")),
        navigation = MobileNavigation(
            destinationRef = navigation.getString("destination_ref"),
            stableKey = navigation.optionalString("stable_key"),
            label = navigation.getString("label"),
            icon = navigation.optionalString("icon"),
            group = navigation.optionalString("group"),
            order = navigation.getInt("order"),
            primary = navigation.getBoolean("primary"),
            primaryCandidate = navigation.optBoolean("primary_candidate", false),
            parentSurfaceRef = navigation.optionalString("parent_surface_ref"),
        ),
        presentation = MobilePresentation(
            title = presentation.getString("title"),
            announcement = presentation.optionalString("announcement"),
            body = presentation.optionalString("body"),
        ),
        intent = value.optionalString("intent"),
        revision = revision,
        updatedAt = updatedAt,
        freshness = parseFreshness(value.optJSONObject("freshness")),
        interruption = parseInterruption(value.optJSONObject("interruption")),
        attention = parseAttention(value.optJSONObject("attention")),
        promotion = parsePromotion(value.optJSONObject("promotion")),
        continuation = continuation,
        primaryAction = parseAction(value.optJSONObject("primary_action")),
        secondaryActions = secondary,
        stats = stats,
        items = items,
        blocks = blocks,
        createdAt = createdAt,
        expiresAt = value.optionalInstant("expires_at"),
    )
}.getOrNull()

fun safeHttpsUrl(value: String?): String? = value?.takeIf {
    runCatching {
        val uri = URI(it)
        uri.scheme == "https" && !uri.host.isNullOrBlank() && uri.userInfo == null
    }.getOrDefault(false)
}
