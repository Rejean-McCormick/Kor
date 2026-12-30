package org.koali.kor

import org.json.JSONObject
import java.security.MessageDigest
import java.time.Duration
import java.time.Instant

fun localUxStorageKey(key: String): String = MessageDigest.getInstance("SHA-256")
    .digest(key.toByteArray()).joinToString("") { "%02x".format(it) }

data class LocalUxState(
    val key: String,
    val lastOpenedAt: Instant? = null,
    val lastSeenAt: Instant? = null,
    val seenRevision: Int? = null,
    val visitCount: Int = 0,
    val pinned: Boolean = false,
    val dismissedRevision: Int? = null,
    val dismissedUntil: Instant? = null,
    val snoozedRevision: Int? = null,
    val snoozedUntil: Instant? = null,
    val unfinished: Boolean = false,
)

enum class AttentionClass(val rank: Int) {
    A0(0), A1(1), A2(2), A3(3), A4(4), A5(5), A6(6), A7(7);
    companion object { fun parse(value: String?): AttentionClass? = entries.firstOrNull { it.name == value } }
}

enum class FreshnessState { FRESH, AGING, STALE, EXPIRED, UNKNOWN }

data class PromotedSurface(
    val surface: MobileSurface,
    val attentionClass: AttentionClass,
    val reason: String,
    val ownerWeight: Int,
    val dueAt: Instant?,
)

data class PromotedItem(
    val surface: MobileSurface,
    val item: MobileItem,
    val attentionClass: AttentionClass,
    val reason: String,
    val ownerWeight: Int,
    val dueAt: Instant?,
)

data class HomeAttentionSlots(
    val primaryNow: PromotedSurface?,
    val todo: List<PromotedSurface>,
    val continuation: PromotedSurface?,
    val changed: List<PromotedSurface>,
    val pinned: PromotedSurface?,
) {
    fun highlights(): List<PromotedSurface> = buildList {
        addAll(todo)
        continuation?.let(::add)
        addAll(changed)
        pinned?.let(::add)
    }.distinctBy { it.surface.id }
}

fun localStateFromJson(value: JSONObject): LocalUxState? = runCatching {
    fun instant(name: String): Instant? = value.optString(name).takeIf { it.isNotBlank() && it != "null" }?.let(Instant::parse)
    fun integer(name: String): Int? = if (value.has(name) && !value.isNull(name)) value.getInt(name) else null
    LocalUxState(
        key = value.getString("key"),
        lastOpenedAt = instant("last_opened_at"),
        lastSeenAt = instant("last_seen_at"),
        seenRevision = integer("seen_revision"),
        visitCount = value.optInt("visit_count", 0).coerceAtLeast(0),
        pinned = value.optBoolean("pinned", false),
        dismissedRevision = integer("dismissed_revision"),
        dismissedUntil = instant("dismissed_until"),
        snoozedRevision = integer("snoozed_revision"),
        snoozedUntil = instant("snoozed_until"),
        unfinished = value.optBoolean("unfinished", false),
    )
}.getOrNull()

fun LocalUxState.toJson(): JSONObject = JSONObject()
    .put("key", key)
    .put("last_opened_at", lastOpenedAt?.toString())
    .put("last_seen_at", lastSeenAt?.toString())
    .put("seen_revision", seenRevision)
    .put("visit_count", visitCount)
    .put("pinned", pinned)
    .put("dismissed_revision", dismissedRevision)
    .put("dismissed_until", dismissedUntil?.toString())
    .put("snoozed_revision", snoozedRevision)
    .put("snoozed_until", snoozedUntil?.toString())
    .put("unfinished", unfinished)

private fun promotionActive(promotion: MobilePromotion, now: Instant): Boolean =
    promotion.eligible && promotion.startsAt?.isAfter(now) != true && promotion.expiresAt?.isBefore(now) != true

fun freshnessState(surface: MobileSurface, now: Instant = Instant.now()): FreshnessState {
    if (surface.isExpired(now)) return FreshnessState.EXPIRED
    val policy = surface.freshness ?: return FreshnessState.UNKNOWN
    val staleAt = policy.staleAfter ?: return if (policy.observedAt != null) FreshnessState.FRESH else FreshnessState.UNKNOWN
    if (!staleAt.isAfter(now)) return FreshnessState.STALE
    val observed = policy.observedAt
    if (observed != null && observed.isBefore(staleAt)) {
        val total = Duration.between(observed, staleAt).toMillis().coerceAtLeast(1)
        val used = Duration.between(observed, now).toMillis().coerceAtLeast(0)
        if (used.toDouble() / total >= 0.8) return FreshnessState.AGING
    }
    return FreshnessState.FRESH
}

private fun effectiveAttention(surface: MobileSurface, local: LocalUxState?): MobileAttention {
    val seen = local?.seenRevision?.let { it >= surface.revision }
        ?: local?.lastSeenAt?.let { !it.isBefore(surface.updatedAt) }
        ?: false
    return if (seen) surface.attention.copy(unread = false, changed = false) else surface.attention
}

private fun explicitOrDerivedClass(
    attention: MobileAttention,
    continuation: MobileContinuation?,
    local: LocalUxState?,
    now: Instant,
): AttentionClass? {
    AttentionClass.parse(attention.classKey)?.let { return it }
    if (attention.kind == "safety_critical") return AttentionClass.A0
    if (attention.required || attention.kind in setOf("required", "blocked")) return AttentionClass.A1
    if (attention.kind == "due" || attention.dueAt?.let { Duration.between(now, it).toDays() <= 7 } == true) return AttentionClass.A2
    if (attention.kind == "assigned") return AttentionClass.A3
    if (continuation?.resumable == true || local?.unfinished == true) return AttentionClass.A4
    if (attention.unread || attention.changed || attention.kind in setOf("unread", "changed")) return AttentionClass.A5
    if (local?.pinned == true) return AttentionClass.A6
    if (attention.kind == "informational") return AttentionClass.A7
    return null
}

fun canDismiss(surface: MobileSurface, local: LocalUxState? = null, now: Instant = Instant.now()): Boolean {
    val cls = explicitOrDerivedClass(effectiveAttention(surface, local), surface.continuation, local, now) ?: AttentionClass.A7
    if (cls in setOf(AttentionClass.A0, AttentionClass.A1)) return false
    return surface.attention.dismissible ?: (cls.rank >= AttentionClass.A5.rank)
}

fun canSnooze(surface: MobileSurface, local: LocalUxState? = null, now: Instant = Instant.now()): Boolean {
    val cls = explicitOrDerivedClass(effectiveAttention(surface, local), surface.continuation, local, now) ?: AttentionClass.A7
    if (cls == AttentionClass.A0) return false
    return surface.attention.snoozeAllowed == true
}

private fun isLocallySuppressed(surface: MobileSurface, local: LocalUxState?, now: Instant): Boolean {
    if (local == null) return false
    val sameDismissRevision = local.dismissedRevision == surface.revision || (local.dismissedRevision == null && surface.revision == 0)
    if (sameDismissRevision && canDismiss(surface, local, now)) {
        val until = local.dismissedUntil
        if (until == null || until.isAfter(now)) return true
    }
    val sameSnoozeRevision = local.snoozedRevision == surface.revision
    if (sameSnoozeRevision && canSnooze(surface, local, now) && local.snoozedUntil?.isAfter(now) == true) return true
    return false
}

fun promotionReason(
    attention: MobileAttention,
    promotion: MobilePromotion,
    continuation: MobileContinuation?,
    local: LocalUxState?,
    now: Instant,
): String {
    attention.reason?.let { return it }
    promotion.reason?.let { return it }
    val cls = explicitOrDerivedClass(attention, continuation, local, now)
    if (cls == AttentionClass.A0) return KorReason.SAFETY
    if (attention.required || cls == AttentionClass.A1) return KorReason.REQUIRED
    attention.dueAt?.let { due ->
        val hours = Duration.between(now, due).toHours()
        return when {
            hours < 0 -> KorReason.OVERDUE
            hours <= 24 -> KorReason.TODAY
            hours <= 72 -> KorReason.SOON
            else -> KorReason.UPCOMING
        }
    }
    if (cls == AttentionClass.A3) return KorReason.ASSIGNED
    if (continuation?.resumable == true || local?.unfinished == true) return continuation?.label ?: KorReason.CONTINUE
    if (attention.unread) return KorReason.NEW
    if (attention.changed) return KorReason.CHANGED
    if (local?.pinned == true) return KorReason.PINNED
    return KorReason.REVIEW
}

private fun promotedComparator(now: Instant): Comparator<PromotedSurface> = Comparator { a, b ->
    val classCmp = a.attentionClass.rank.compareTo(b.attentionClass.rank)
    if (classCmp != 0) return@Comparator classCmp
    val dueA = a.dueAt?.toEpochMilli() ?: Long.MAX_VALUE
    val dueB = b.dueAt?.toEpochMilli() ?: Long.MAX_VALUE
    val dueCmp = dueA.compareTo(dueB)
    if (dueCmp != 0) return@Comparator dueCmp
    val ownerCmp = b.ownerWeight.compareTo(a.ownerWeight)
    if (ownerCmp != 0) return@Comparator ownerCmp
    val orderCmp = a.surface.navigation.order.compareTo(b.surface.navigation.order)
    if (orderCmp != 0) return@Comparator orderCmp
    a.surface.id.compareTo(b.surface.id)
}

fun rankPromotedSurfaces(
    surfaces: List<MobileSurface>,
    local: Map<String, LocalUxState>,
    placement: String,
    now: Instant = Instant.now(),
): List<PromotedSurface> = surfaces.mapNotNull { surface ->
    if (surface.isExpired(now)) return@mapNotNull null
    val ux = local[surface.id]
    if (isLocallySuppressed(surface, ux, now)) return@mapNotNull null
    val attention = effectiveAttention(surface, ux)
    val explicitPlacement = promotionActive(surface.promotion, now) && placement in surface.promotion.placements
    val cls = explicitOrDerivedClass(attention, surface.continuation, ux, now)
        ?: if (explicitPlacement) AttentionClass.A7 else return@mapNotNull null
    PromotedSurface(
        surface = surface,
        attentionClass = cls,
        reason = promotionReason(attention, surface.promotion, surface.continuation, ux, now),
        ownerWeight = surface.promotion.ownerWeight,
        dueAt = attention.dueAt,
    )
}.sortedWith(promotedComparator(now))

fun rankPromotedItems(
    surface: MobileSurface,
    placement: String,
    now: Instant = Instant.now(),
): List<PromotedItem> = surface.items.mapNotNull { item ->
    val explicit = promotionActive(item.promotion, now) && placement in item.promotion.placements
    val cls = explicitOrDerivedClass(item.attention, null, null, now) ?: if (explicit) AttentionClass.A7 else return@mapNotNull null
    PromotedItem(surface, item, cls, promotionReason(item.attention, item.promotion, null, null, now), item.promotion.ownerWeight, item.attention.dueAt)
}.sortedWith(
    compareBy<PromotedItem> { it.attentionClass.rank }
        .thenBy { it.dueAt?.toEpochMilli() ?: Long.MAX_VALUE }
        .thenByDescending { it.ownerWeight }
        .thenBy { it.item.ref }
)

fun orchestrateHomeAttention(
    surfaces: List<MobileSurface>,
    local: Map<String, LocalUxState>,
    now: Instant = Instant.now(),
): HomeAttentionSlots {
    val ranked = rankPromotedSurfaces(surfaces, local, "home_attention", now)
    val claimedGroups = mutableSetOf<String>()
    fun group(p: PromotedSurface): String = p.surface.attention.groupingKey ?: p.surface.owner.surfaceRef
    fun takeOne(predicate: (PromotedSurface) -> Boolean, allowRepeatedCritical: Boolean = false): PromotedSurface? {
        val found = ranked.firstOrNull { p ->
            predicate(p) && (allowRepeatedCritical && p.attentionClass == AttentionClass.A0 || group(p) !in claimedGroups)
        }
        if (found != null && !(allowRepeatedCritical && found.attentionClass == AttentionClass.A0)) claimedGroups += group(found)
        return found
    }
    fun takeMany(limit: Int, predicate: (PromotedSurface) -> Boolean): List<PromotedSurface> {
        val out = mutableListOf<PromotedSurface>()
        for (p in ranked) {
            if (out.size >= limit) break
            if (!predicate(p)) continue
            val g = group(p)
            if (g in claimedGroups && p.attentionClass != AttentionClass.A0) continue
            out += p
            if (p.attentionClass != AttentionClass.A0) claimedGroups += g
        }
        return out
    }
    val primary = takeOne({ it.attentionClass.rank <= AttentionClass.A2.rank && (it.surface.primaryAction != null || it.surface.continuation?.resumable == true) }, true)
        ?: rankPromotedSurfaces(surfaces, local, "home_primary", now).firstOrNull { it.surface.primaryAction != null || it.surface.continuation?.resumable == true }
    primary?.let { if (it.attentionClass != AttentionClass.A0) claimedGroups += group(it) }
    val todo = takeMany(2) { it.attentionClass.rank <= AttentionClass.A3.rank }
    val continuation = takeOne(predicate = { it.attentionClass == AttentionClass.A4 })
    val changed = takeMany(2) { it.attentionClass == AttentionClass.A5 }
    val pinned = takeOne(predicate = { it.attentionClass == AttentionClass.A6 })
    return HomeAttentionSlots(primary, todo, continuation, changed, pinned)
}

fun crossWorldInterruptions(
    surfaces: List<MobileSurface>,
    currentWorldRef: String,
    local: Map<String, LocalUxState>,
    now: Instant = Instant.now(),
): List<PromotedSurface> = rankPromotedSurfaces(surfaces.filter { it.world.ref != currentWorldRef }, local, "global_attention", now)
    .filter { promoted ->
        val i = promoted.surface.interruption ?: return@filter false
        i.allowedCrossWorld && i.expiresAt?.isAfter(now) != false &&
            i.level in setOf("priority_notify", "interruptive") &&
            promoted.attentionClass.rank <= AttentionClass.A1.rank
    }
    .take(3)
