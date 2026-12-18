package com.qena.arqam.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.qena.arqam.ui.theme.*

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    dark: Boolean = false,
    cornerRadius: Dp = RadiusLg,
    noPadding: Boolean = false,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(cornerRadius),
                ambientColor = GreenShadow,
                spotColor = GreenShadow
            )
            .clip(RoundedCornerShape(cornerRadius))
            .background(
                if (dark) Color.White.copy(alpha = 0.06f)
                else Color.White.copy(alpha = 0.7f)
            )
            .border(
                width = 1.dp,
                color = if (dark) Color.White.copy(alpha = 0.1f)
                else Color.White.copy(alpha = 0.4f),
                shape = RoundedCornerShape(cornerRadius)
            )
            .then(if (noPadding) Modifier else Modifier.padding(16.dp)),
        content = content
    )
}
