package ru.mks14.playlistmaker.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.selection.toggleable
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.graphics.ColorUtils


fun Color.lighten(factor: Float = 0.15f): Color {
    val hsl = FloatArray(3)
    ColorUtils.colorToHSL(this.toArgb(), hsl)
    hsl[2] = (hsl[2] + factor).coerceAtMost(1.0f)
    return Color(ColorUtils.HSLToColor(hsl))
}


@Composable
fun PlaylistSwitch(
    checked: Boolean,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    checkedColor: Color = Color(0xFF3772E7),
    uncheckedColor: Color = Color(0xFFAEAFB4),
) {
    val width: Dp = 38.dp
    val height: Dp = 18.dp

    val knobColor = animateColorAsState(
        targetValue = if (checked) checkedColor else uncheckedColor,
        animationSpec = tween(250),
        label = "KnobColor"
    )

    val knobOffset = animateDpAsState(
        targetValue = if (checked) width - height else 0.dp,
        animationSpec = tween(250),
        label = "ThumbPosition"
    )

    Box(
        modifier = modifier
            .requiredSize(width, height)
            .graphicsLayer { alpha = if (enabled) 1f else 0.6f }
            .drawBehind {
                val thumbRadius = size.height / 2f
                val trackHeight = size.height * 0.55f
                val inset = size.height * 0.1f

                drawRoundRect(
                    color = knobColor.value.lighten(0.2f),
                    topLeft = Offset(inset, (size.height - trackHeight) / 2f),
                    size = Size(size.width - inset * 2, trackHeight),
                    cornerRadius = CornerRadius(trackHeight / 2f)
                )

                drawCircle(
                    color = knobColor.value,
                    radius = thumbRadius,
                    center = Offset(
                        x = thumbRadius + knobOffset.value.toPx(),
                        y = size.height / 2f
                    )
                )
            }
    )
}

class BooleanPreviewProvider : PreviewParameterProvider<Boolean> {
    override val values = sequenceOf(true, false)
}

@Preview(showBackground = true)
@Composable
fun SwitchPreview(
    @PreviewParameter(BooleanPreviewProvider::class) checked: Boolean
) {
    PlaylistSwitch(
        checked = checked
    )
}