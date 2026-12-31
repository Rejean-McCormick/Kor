package org.koali.kor

import org.junit.Assert.*
import org.junit.Test
import java.time.Instant

class AttentionTest {
    @Test fun storageKeyDoesNotExposeSurfaceIdentifier() {
        val key = localUxStorageKey("surface-sensitive-0001")
        assertEquals(64, key.length)
        assertFalse(key.contains("surface-sensitive"))
    }

    private val now = Instant.parse("2030-01-01T12:00:00Z")

    private fun surface(
        id: String,
        attention: MobileAttention = MobileAttention(),
        promotion: MobilePromotion = MobilePromotion(),
        continuation: MobileContinuation? = null,
    ) = MobileSurface(
        specVersion = "kor.surface/1.1",
        id = id,
        owner = MobileOwner("orgo", "owner:$id", null),
        world = MobileWorld("world:1", "World"),
        navigation = MobileNavigation("nav:$id", id, id, null, null, 0, true, true, null),
        presentation = MobilePresentation(id, null, null),
        intent = null,
        revision = 1,
        updatedAt = now,
        freshness = null,
        interruption = null,
        attention = attention,
        promotion = promotion,
        continuation = continuation,
        primaryAction = null,
        secondaryActions = emptyList(),
        stats = emptyList(),
        items = emptyList(),
        blocks = emptyList(),
        createdAt = now,
        expiresAt = null,
    )

    @Test fun requiredBeatsRecentAndPinnedButNavigationOrderIsNotPartOfAttentionScore() {
        val required = surface("required", MobileAttention(required = true, priorityBand = 4))
        val ordinary = surface("ordinary")
        val local = mapOf(
            "ordinary" to LocalUxState("ordinary", lastOpenedAt = now.minusSeconds(60), visitCount = 10, pinned = true),
        )
        val ranked = rankPromotedSurfaces(listOf(ordinary, required), local, "home_attention", now)
        assertEquals("required", ranked.first().surface.id)
    }

    @Test fun dismissedContentDoesNotPromoteUntilItsDeadline() {
        val value = surface("changed", MobileAttention(changed = true, priorityBand = 2))
        val hidden = LocalUxState("changed", dismissedRevision = value.revision, dismissedUntil = now.plusSeconds(3600))
        assertTrue(rankPromotedSurfaces(listOf(value), mapOf("changed" to hidden), "home_attention", now).isEmpty())
        assertFalse(rankPromotedSurfaces(listOf(value), mapOf("changed" to hidden.copy(dismissedUntil = now.minusSeconds(1))), "home_attention", now).isEmpty())
    }

    @Test fun continuationCanPromoteWithoutPretendingBusinessUrgency() {
        val value = surface("resume", continuation = MobileContinuation(true, .5, null, "Reprendre"))
        val ranked = rankPromotedSurfaces(listOf(value), emptyMap(), "home_attention", now)
        assertEquals("Reprendre", ranked.single().reason)
    }
}
