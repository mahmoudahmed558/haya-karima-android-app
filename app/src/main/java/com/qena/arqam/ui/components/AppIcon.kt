package com.qena.arqam.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.qena.arqam.data.IconKey

@Composable
fun AppIcon(
    icon: IconKey,
    modifier: Modifier = Modifier,
    tint: Color = Color.White,
    size: Dp = 22.dp
) {
    val imageVector = when (icon) {
        IconKey.USERS -> Icons.Rounded.People
        IconKey.PIN -> Icons.Rounded.LocationOn
        IconKey.WALLET -> Icons.Rounded.AccountBalanceWallet
        IconKey.TRENDING -> Icons.Rounded.TrendingUp
        IconKey.GRADUATION -> Icons.Rounded.School
        IconKey.HEART -> Icons.Rounded.FavoriteBorder
        IconKey.ROAD -> Icons.Rounded.Construction
        IconKey.DROP -> Icons.Rounded.WaterDrop
        IconKey.ZAP -> Icons.Rounded.ElectricBolt
    }
    Icon(
        imageVector = imageVector,
        contentDescription = null,
        modifier = modifier.size(size),
        tint = tint
    )
}
