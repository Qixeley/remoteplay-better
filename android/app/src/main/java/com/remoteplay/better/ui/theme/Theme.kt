package com.remoteplay.better.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Dark = darkColorScheme(
    primary = Color(0xFF7C8AFF),
    background = Color(0xFF07080C),
    surface = Color(0xFF0E1016),
    onSurface = Color(0xFFF0F2F8)
)

@Composable
fun RemotePlayTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Dark, content = content)
}
