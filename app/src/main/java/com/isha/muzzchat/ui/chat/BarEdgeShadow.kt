package com.isha.muzzchat.ui.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.isha.muzzchat.ui.theme.Dimens

@Composable
fun BarEdgeShadow(fromTop: Boolean, modifier: Modifier = Modifier) {
    val shadowColor = Color.Black.copy(alpha = Dimens.barShadowAlpha)
    val midColor = shadowColor.copy(alpha = Dimens.barShadowAlpha / 2)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(Dimens.barShadowHeight)
            .background(
                Brush.verticalGradient(
                    colors = if (fromTop) {
                        listOf(shadowColor, midColor, Color.Transparent)
                    } else {
                        listOf(Color.Transparent, midColor, shadowColor)
                    }
                )
            )
    )
}