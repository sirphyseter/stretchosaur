package app.stretchosaur.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF4A6657),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD5E1D8),
    onPrimaryContainer = Color(0xFF1F3228),
    secondary = Color(0xFF5C6B73),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDDE3E3),
    onSecondaryContainer = Color(0xFF22303A),
    tertiary = Color(0xFF5C6B73),
    onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFFF4F1EA),
    onBackground = Color(0xFF2A2E31),
    surface = Color(0xFFF4F1EA),
    onSurface = Color(0xFF2A2E31),
    surfaceVariant = Color(0xFFE6E2D8),
    onSurfaceVariant = Color(0xFF565B5F),
    surfaceTint = Color(0xFF4A6657),
    outline = Color(0xFF7B8084),
    outlineVariant = Color(0xFFCFCBC0),
    surfaceContainerLowest = Color(0xFFFAF8F3),
    surfaceContainerLow = Color(0xFFF0EDE5),
    surfaceContainer = Color(0xFFEBE7DE),
    surfaceContainerHigh = Color(0xFFE6E2D8),
    surfaceContainerHighest = Color(0xFFE0DCD1)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFA3BFAE),
    onPrimary = Color(0xFF17261D),
    primaryContainer = Color(0xFF34493D),
    onPrimaryContainer = Color(0xFFD5E6DA),
    secondary = Color(0xFFA9B7BF),
    onSecondary = Color(0xFF1D2A31),
    secondaryContainer = Color(0xFF2E3C45),
    onSecondaryContainer = Color(0xFFD6E1E7),
    tertiary = Color(0xFFA9B7BF),
    onTertiary = Color(0xFF1D2A31),
    background = Color(0xFF1A2127),
    onBackground = Color(0xFFE2E5E7),
    surface = Color(0xFF1A2127),
    onSurface = Color(0xFFE2E5E7),
    surfaceVariant = Color(0xFF28323A),
    onSurfaceVariant = Color(0xFFAEB6BC),
    surfaceTint = Color(0xFFA3BFAE),
    outline = Color(0xFF78838B),
    outlineVariant = Color(0xFF37434B),
    surfaceContainerLowest = Color(0xFF151B20),
    surfaceContainerLow = Color(0xFF1E262C),
    surfaceContainer = Color(0xFF222B32),
    surfaceContainerHigh = Color(0xFF28323A),
    surfaceContainerHighest = Color(0xFF2F3A43)
)

@Composable
fun StretchosaurTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        content = content
    )
}
