package com.opensetlist.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import com.opensetlist.app.resources.Res
import com.opensetlist.app.resources.roboto_mono_bold
import com.opensetlist.app.resources.roboto_mono_italic
import com.opensetlist.app.resources.roboto_mono_medium
import com.opensetlist.app.resources.roboto_mono_regular
import org.jetbrains.compose.resources.Font

private val DarkColors = darkColorScheme(
    primary = Color(0xFFBB86FC),
    secondary = Color(0xFF03DAC6),
    surface = Color(0xFF1E1E1E),
    background = Color(0xFF121212),
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onSurface = Color(0xFFE1E1E1),
    onBackground = Color(0xFFE1E1E1)
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF6200EE),
    secondary = Color(0xFF03DAC6),
    surface = Color(0xFFFFFBFE),
    background = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onSurface = Color(0xFF1C1B1F),
    onBackground = Color(0xFF1C1B1F)
)

@Composable
fun AppMonospaceFontFamily(): FontFamily {
    val regular = Font(Res.font.roboto_mono_regular, FontWeight.Normal)
    val medium = Font(Res.font.roboto_mono_medium, FontWeight.Medium)
    val bold = Font(Res.font.roboto_mono_bold, FontWeight.Bold)
    val italic = Font(Res.font.roboto_mono_italic, FontWeight.Normal, FontStyle.Italic)
    return remember(regular, medium, bold, italic) {
        FontFamily(regular, medium, bold, italic)
    }
}

/**
 * Tema Material 3 do app, com paletas clara e escura.
 *
 * @author ruanitto
 */
@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}
