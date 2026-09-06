package info.smaalbayan.zikir.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Primary = Color(0xFF1F4E8C)
val Secondary = Color(0xFF3C7DD9)

private val LightColors = lightColorScheme(
    primary = Primary,
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD3E4FF),
    onPrimaryContainer = Color(0xFF001B3F),
    secondary = Secondary,
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDCE9FF),
    onSecondaryContainer = Color(0xFF001A40),
    background = Color(0xFFF7F9FC),
    surface = Color(0xFFFFFFFF),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF9FC2FF),
    onPrimary = Color(0xFF00315E),
    primaryContainer = Color(0xFF13416F),
    onPrimaryContainer = Color(0xFFD3E4FF),
    secondary = Color(0xFFA9C8FF),
    onSecondary = Color(0xFF00305A),
    secondaryContainer = Color(0xFF1D4677),
    onSecondaryContainer = Color(0xFFDCE9FF),
    background = Color(0xFF10131A),
    surface = Color(0xFF1A1D24),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
)

@Composable
fun ZikirTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content,
    )
}
