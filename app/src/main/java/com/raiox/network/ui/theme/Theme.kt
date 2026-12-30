package com.raiox.network.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val RaioXColors = darkColorScheme(
    primary = XrayGreen,
    onPrimary = Void,
    secondary = XrayCyan,
    onSecondary = Void,
    background = Void,
    onBackground = TextPrimary,
    surface = Panel,
    onSurface = TextPrimary,
    error = XrayRed
)

@Composable
fun RaioXTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = RaioXColors,
        content = content
    )
}
