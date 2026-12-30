package org.koali.kor

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

object KorReason {
    const val SAFETY = "kor://reason/safety"
    const val REQUIRED = "kor://reason/required"
    const val OVERDUE = "kor://reason/overdue"
    const val TODAY = "kor://reason/today"
    const val SOON = "kor://reason/soon"
    const val UPCOMING = "kor://reason/upcoming"
    const val ASSIGNED = "kor://reason/assigned"
    const val CONTINUE = "kor://reason/continue"
    const val NEW = "kor://reason/new"
    const val CHANGED = "kor://reason/changed"
    const val PINNED = "kor://reason/pinned"
    const val REVIEW = "kor://reason/review"
}

@Composable
fun localizedAttentionReason(reason: String): String = when (reason) {
    KorReason.SAFETY -> stringResource(R.string.kor_reason_safety)
    KorReason.REQUIRED -> stringResource(R.string.kor_reason_required)
    KorReason.OVERDUE -> stringResource(R.string.kor_reason_overdue)
    KorReason.TODAY -> stringResource(R.string.kor_reason_today)
    KorReason.SOON -> stringResource(R.string.kor_reason_soon)
    KorReason.UPCOMING -> stringResource(R.string.kor_reason_upcoming)
    KorReason.ASSIGNED -> stringResource(R.string.kor_reason_assigned)
    KorReason.CONTINUE -> stringResource(R.string.kor_reason_continue)
    KorReason.NEW -> stringResource(R.string.kor_reason_new)
    KorReason.CHANGED -> stringResource(R.string.kor_reason_changed)
    KorReason.PINNED -> stringResource(R.string.kor_reason_pinned)
    KorReason.REVIEW -> stringResource(R.string.kor_reason_review)
    else -> reason // owner-provided copy is already localized by the owner projection
}
