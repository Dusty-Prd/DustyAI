package com.dustyai.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.dustyai.app.ui.theme.DustyColors

@Composable
fun DustyLogo(
    modifier: Modifier = Modifier,
    size: Dp = 56.dp
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f
        val cy = h / 2f
        val radius = minOf(w, h) * 0.44f

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    DustyColors.PurplePrimary.copy(alpha = 0.36f),
                    Color.Transparent
                ),
                center = Offset(cx, cy),
                radius = minOf(w, h) * 0.52f
            ),
            radius = minOf(w, h) * 0.52f,
            center = Offset(cx, cy)
        )

        drawCircle(
            brush = Brush.linearGradient(
                colors = listOf(
                    DustyColors.PurpleAccent.copy(alpha = 0.75f),
                    DustyColors.PurplePrimary.copy(alpha = 0.25f)
                ),
                start = Offset(0f, 0f),
                end = Offset(w, h)
            ),
            radius = radius,
            center = Offset(cx, cy),
            style = Stroke(width = w * 0.04f)
        )

        val sparkPath = Path().apply {
            val rOuter = radius * 0.64f
            val rInner = radius * 0.24f
            moveTo(cx, cy - rOuter)
            quadraticTo(cx + rInner, cy - rInner, cx + rOuter, cy)
            quadraticTo(cx + rInner, cy + rInner, cx, cy + rOuter)
            quadraticTo(cx - rInner, cy + rInner, cx - rOuter, cy)
            quadraticTo(cx - rInner, cy - rInner, cx, cy - rOuter)
            close()
        }

        drawPath(
            path = sparkPath,
            brush = Brush.linearGradient(
                colors = listOf(
                    DustyColors.PurpleAccent,
                    DustyColors.PurpleSecondary,
                    DustyColors.PurplePrimary
                ),
                start = Offset(cx - radius, cy - radius),
                end = Offset(cx + radius, cy + radius)
            )
        )

        drawArc(
            brush = Brush.linearGradient(
                colors = listOf(DustyColors.TextPrimary.copy(alpha = 0.85f), DustyColors.PurpleAccent)
            ),
            startAngle = 210f,
            sweepAngle = 120f,
            useCenter = false,
            topLeft = Offset(cx - radius * 0.82f, cy - radius * 0.82f),
            size = androidx.compose.ui.geometry.Size(radius * 1.64f, radius * 1.64f),
            style = Stroke(width = w * 0.035f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
    }
}
