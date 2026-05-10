package com.kaushalya.karnataka.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Saffron = Color(0xFFFF6B00)
val Zinc = Color(0xFF71717A)
val ZincLight = Color(0xFFE4E4E7)

private val ColorScheme = lightColorScheme(
    primary = Saffron,
    onPrimary = Color.White,
    secondary = Color.Black,
    onSecondary = Color.White,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color.White,
    onSurface = Color.Black,
    outline = ZincLight
)

@Composable
fun KaushalyaTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = ColorScheme, typography = MaterialTheme.typography, content = content)
}
