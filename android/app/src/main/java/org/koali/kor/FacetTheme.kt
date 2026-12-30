// Generated projection from Facet tokens 0.9.4. Do not edit palette values locally.
package org.koali.kor
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val facetLight = lightColorScheme(
    primary = Color(0xFF1E6864),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE1ECE8),
    onPrimaryContainer = Color(0xFF212728),
    secondary = Color(0xFF1E6864),
    onSecondary = Color(0xFFECECEA),
    secondaryContainer = Color(0xFFE5E7E4),
    onSecondaryContainer = Color(0xFF212728),
    tertiary = Color(0xFF1E6864),
    onTertiary = Color(0xFFECECEA),
    tertiaryContainer = Color(0xFFE5E7E4),
    onTertiaryContainer = Color(0xFF212728),
    background = Color(0xFFECECEA),
    onBackground = Color(0xFF212728),
    surface = Color(0xFFFAFAF8),
    onSurface = Color(0xFF212728),
    surfaceVariant = Color(0xFFE5E7E4),
    onSurfaceVariant = Color(0xFF555F61),
    outline = Color(0xFF7B8584),
    outlineVariant = Color(0xFFD2D5D3),
    error = Color(0xFFA02535),
    onError = Color(0xFFECECEA),
    errorContainer = Color(0xFFE5E7E4),
    onErrorContainer = Color(0xFFA02535),
    surfaceTint = Color(0xFF1E6864),
    inverseSurface = Color(0xFF23282A),
    inverseOnSurface = Color(0xFFEFF2F1),
    inversePrimary = Color(0xFF87D8CF),
    surfaceContainer = Color(0xFFFAFAF8),
    surfaceContainerHigh = Color(0xFFE5E7E4),
    surfaceContainerHighest = Color(0xFFE5E7E4),
    surfaceContainerLow = Color(0xFFECECEA),
    surfaceContainerLowest = Color(0xFFECECEA)
)
private val facetDark = darkColorScheme(
    primary = Color(0xFF1E6864),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF29433F),
    onPrimaryContainer = Color(0xFFEFF2F1),
    secondary = Color(0xFF87D8CF),
    onSecondary = Color(0xFF181C1E),
    secondaryContainer = Color(0xFF303638),
    onSecondaryContainer = Color(0xFFEFF2F1),
    tertiary = Color(0xFF87D8CF),
    onTertiary = Color(0xFF181C1E),
    tertiaryContainer = Color(0xFF303638),
    onTertiaryContainer = Color(0xFFEFF2F1),
    background = Color(0xFF181C1E),
    onBackground = Color(0xFFEFF2F1),
    surface = Color(0xFF23282A),
    onSurface = Color(0xFFEFF2F1),
    surfaceVariant = Color(0xFF303638),
    onSurfaceVariant = Color(0xFFB5BEBE),
    outline = Color(0xFF879292),
    outlineVariant = Color(0xFF41494B),
    error = Color(0xFFFFADB4),
    onError = Color(0xFF181C1E),
    errorContainer = Color(0xFF303638),
    onErrorContainer = Color(0xFFFFADB4),
    surfaceTint = Color(0xFF1E6864),
    inverseSurface = Color(0xFFEFF2F1),
    inverseOnSurface = Color(0xFF23282A),
    inversePrimary = Color(0xFF1E6864),
    surfaceContainer = Color(0xFF23282A),
    surfaceContainerHigh = Color(0xFF303638),
    surfaceContainerHighest = Color(0xFF303638),
    surfaceContainerLow = Color(0xFF181C1E),
    surfaceContainerLowest = Color(0xFF181C1E)
)
@Composable fun KorFacetTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) facetDark else facetLight,
        shapes = Shapes(
            extraSmall = RoundedCornerShape(6.dp),
            small = RoundedCornerShape(9.dp),
            medium = RoundedCornerShape(12.dp),
            large = RoundedCornerShape(18.dp),
            extraLarge = RoundedCornerShape(18.dp)
        ),
        content = content
    )
}
fun educationPortalUrl(value: String): String? = runCatching {
    val uri = java.net.URI(value)
    if (uri.scheme == "https" && !uri.host.isNullOrBlank() && uri.userInfo == null &&
        uri.rawPath == "/education-session" && uri.rawQuery == null && uri.rawFragment == null) value else null
}.getOrNull()
