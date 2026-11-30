package com.hisnaladhkar.app.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.cos
import kotlin.math.sin

/**
 * نقش هندسي إسلامي خفيف وشفاف (شبكة نجوم ثمانية الرؤوس) يُستخدم كخلفية زخرفية للعناوين
 * الرئيسية فقط — بشفافية منخفضة جداً حتى لا يُشتّت القراءة، تماشياً مع طلب "خفيفة وشفافة...
 * دون إفراط". تُرسم مباشرة عبر Canvas بلا أي أصول صور خارجية.
 */
@Composable
fun IslamicPatternOverlay(
    modifier: Modifier = Modifier,
    color: Color,
    alpha: Float = 0.06f,
    tileSize: Float = 56f
) {
    Canvas(modifier = modifier) {
        val patternColor = color.copy(alpha = alpha)
        var y = -tileSize
        while (y < size.height + tileSize) {
            var x = -tileSize
            while (x < size.width + tileSize) {
                drawEightPointStar(Offset(x, y), tileSize * 0.38f, patternColor)
                x += tileSize
            }
            y += tileSize
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawEightPointStar(
    center: Offset,
    radius: Float,
    color: Color
) {
    val innerRadius = radius * 0.42f
    val path = Path()
    for (i in 0 until 16) {
        val angle = (Math.PI / 8) * i
        val r = if (i % 2 == 0) radius else innerRadius
        val px = center.x + (r * cos(angle)).toFloat()
        val py = center.y + (r * sin(angle)).toFloat()
        if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
    }
    path.close()
    drawPath(path, color = color, style = Stroke(width = 1.2f))
}
