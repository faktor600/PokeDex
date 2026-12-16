package com.pokedex.compose_core.ds

import android.graphics.BlurMaskFilter
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class ShadowLayer(
    val offsetY: Dp,
    val blur: Dp,
    val color: Color,
)

@Immutable
data class PokedexShadow(
    val layers: List<ShadowLayer>,
)

/**
 * Тени дизайн-системы. Источник — `tokens.json` (секция `shadow`).
 */
object PokedexShadows {
    // 0 1px 3px rgba(0,0,0,0.20), 0 2px 6px rgba(0,0,0,0.12)
    val card = PokedexShadow(
        layers = listOf(
            ShadowLayer(offsetY = 1.dp, blur = 3.dp, color = Color(0x33000000)),
            ShadowLayer(offsetY = 2.dp, blur = 6.dp, color = Color(0x1F000000)),
        ),
    )

    // 0 3px 12px rgba(0,0,0,0.20)
    val floating = PokedexShadow(
        layers = listOf(
            ShadowLayer(offsetY = 3.dp, blur = 12.dp, color = Color(0x33000000)),
        ),
    )
}

fun Modifier.pokedexShadow(
    shadow: PokedexShadow,
    shape: Shape,
): Modifier = drawBehind {
    val shadowSize = Size(size.width, size.height)
    val outline = shape.createOutline(shadowSize, layoutDirection, this)
    shadow.layers.forEach { layer ->
        val paint = Paint()
        paint.color = layer.color
        paint.asFrameworkPaint().apply {
            maskFilter = BlurMaskFilter(layer.blur.toPx(), BlurMaskFilter.Blur.NORMAL)
        }
        drawIntoCanvas { canvas ->
            canvas.save()
            canvas.translate(0f, layer.offsetY.toPx())
            canvas.drawOutline(outline, paint)
            canvas.restore()
        }
    }
}
