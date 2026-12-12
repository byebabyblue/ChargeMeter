package com.local.chargemeter.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.TextStyle

/** Model identity stays consistent across versions and both themes. */
internal fun buildModelColor(model: String, dark: Boolean): Color = when (model) {
    "GPT-6.3 Astra" -> if (dark) Color(0xFFFFB3B9) else Color(0xFFBD436C)
    "GPT-6.1 Sol" -> if (dark) Color(0xFF67E8BD) else Color(0xFF087C5C)
    "GPT-5.6 Sol" -> Color(0xFFFFC857)
    "GPT-6 Astra" -> if (dark) Color(0xFFBEA2FF) else Color(0xFF7852BD)
    else -> if (dark) Color(0xFFB4BDC5) else Color(0xFF596672)
}

internal fun buildModelStyle(model: String, dark: Boolean): TextStyle {
    if (model != "GPT-6.3 Astra") return TextStyle(color = buildModelColor(model, dark))
    val colors = if (dark) {
        listOf(Color(0xFFFFCC72), Color(0xFFFFE4B4), Color(0xFFFFBAAB), Color(0xFFFF90C3))
    } else {
        listOf(Color(0xFFAC6100), Color(0xFFCC761F), Color(0xFFCD5455), Color(0xFFB52A75))
    }
    return TextStyle(brush = Brush.horizontalGradient(colors))
}
