/**
 * Meowsic — Custom Cat Loading & Palette Components
 * Based on Metrolist (GPL-3.0)
 */

package com.metrolist.shared.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.PI
import kotlin.math.sin

object MeowsicPalette {
    val WarmCoral = Color(0xFFE07A5F)
    val ChampagneGold = Color(0xFFF6C28B)
    val SoftPeach = Color(0xFFFFB5A7)
    val SpotifyEmerald = Color(0xFF1ED760)
    val VelvetEspresso = Color(0xFF1C1614)
    val EspressoCard = Color(0xDD261D19)
    val WarmCreamCard = Color(0xE8FFF6EE)
    val GlassBorderLight = Color(0x3DFFFFFF)
    val GlassBorderWarm = Color(0x55F6C28B)
}

/**
 * Animated Meowsic cat loader: bouncing kitty ears, natural blinking eyes,
 * coral nose, whiskers, and rhythmic equalizer music bars.
 */
@Composable
fun MeowsicCatLoader(
    modifier: Modifier = Modifier,
    size: Dp = 44.dp,
    accentColor: Color = MeowsicPalette.WarmCoral,
    earInnerColor: Color = MeowsicPalette.ChampagneGold,
    showLabel: Boolean = false,
    labelText: String = "Meow... memuat musik",
) {
    val infinite = rememberInfiniteTransition(label = "meowsicCatLoader")
    val bounce by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec =
            infiniteRepeatable(
                animation = tween(durationMillis = 850, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse,
            ),
        label = "catBounce",
    )
    val blinkPhase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec =
            infiniteRepeatable(
                animation = tween(durationMillis = 2800, easing = LinearEasing),
                repeatMode = RepeatMode.Restart,
            ),
        label = "catBlink",
    )
    val wavePhase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2.0 * PI).toFloat(),
        animationSpec =
            infiniteRepeatable(
                animation = tween(durationMillis = 1200, easing = LinearEasing),
                repeatMode = RepeatMode.Restart,
            ),
        label = "catEqualizer",
    )

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Canvas(modifier = Modifier.size(size)) {
            val w = this.size.width
            val h = this.size.height
            val lift = (bounce - 0.5f) * h * 0.08f
            val cx = w * 0.5f
            val cy = h * 0.56f + lift
            val headR = w * 0.30f

            // Subtle ambient glow behind cat
            drawCircle(
                brush =
                    Brush.radialGradient(
                        colors = listOf(accentColor.copy(alpha = 0.28f), Color.Transparent),
                        center = Offset(cx, cy),
                        radius = w * 0.48f,
                    ),
                radius = w * 0.48f,
                center = Offset(cx, cy),
            )

            // Left & right pointed ears
            val earWiggle = (bounce - 0.5f) * w * 0.03f
            val leftEar =
                Path().apply {
                    moveTo(cx - headR * 0.85f, cy - headR * 0.25f)
                    lineTo(cx - headR * 0.92f - earWiggle, cy - headR * 1.18f)
                    lineTo(cx - headR * 0.20f, cy - headR * 0.78f)
                    close()
                }
            val rightEar =
                Path().apply {
                    moveTo(cx + headR * 0.85f, cy - headR * 0.25f)
                    lineTo(cx + headR * 0.92f + earWiggle, cy - headR * 1.18f)
                    lineTo(cx + headR * 0.20f, cy - headR * 0.78f)
                    close()
                }
            drawPath(leftEar, color = accentColor)
            drawPath(rightEar, color = accentColor)

            // Inner ear triangles
            val leftInner =
                Path().apply {
                    moveTo(cx - headR * 0.72f, cy - headR * 0.36f)
                    lineTo(cx - headR * 0.76f - earWiggle * 0.6f, cy - headR * 0.94f)
                    lineTo(cx - headR * 0.33f, cy - headR * 0.68f)
                    close()
                }
            val rightInner =
                Path().apply {
                    moveTo(cx + headR * 0.72f, cy - headR * 0.36f)
                    lineTo(cx + headR * 0.76f + earWiggle * 0.6f, cy - headR * 0.94f)
                    lineTo(cx + headR * 0.33f, cy - headR * 0.68f)
                    close()
                }
            drawPath(leftInner, color = earInnerColor.copy(alpha = 0.85f))
            drawPath(rightInner, color = earInnerColor.copy(alpha = 0.85f))

            // Cat head oval
            drawOval(
                color = accentColor,
                topLeft = Offset(cx - headR, cy - headR * 0.84f),
                size = Size(headR * 2f, headR * 1.72f),
            )

            // Eyes (blink briefly near end of cycle)
            val isBlinking = blinkPhase > 0.88f && blinkPhase < 0.95f
            val eyeColor = Color(0xFF1A1210)
            val eyeY = cy - headR * 0.08f
            val eyeDx = headR * 0.38f
            if (isBlinking) {
                val stroke = Stroke(width = w * 0.045f, cap = StrokeCap.Round)
                drawLine(eyeColor, Offset(cx - eyeDx - headR * 0.14f, eyeY), Offset(cx - eyeDx + headR * 0.14f, eyeY), strokeWidth = stroke.width, cap = StrokeCap.Round)
                drawLine(eyeColor, Offset(cx + eyeDx - headR * 0.14f, eyeY), Offset(cx + eyeDx + headR * 0.14f, eyeY), strokeWidth = stroke.width, cap = StrokeCap.Round)
            } else {
                val eyeR = headR * 0.14f
                drawCircle(eyeColor, radius = eyeR, center = Offset(cx - eyeDx, eyeY))
                drawCircle(eyeColor, radius = eyeR, center = Offset(cx + eyeDx, eyeY))
                // Specular sparkles
                drawCircle(Color.White, radius = eyeR * 0.36f, center = Offset(cx - eyeDx - eyeR * 0.25f, eyeY - eyeR * 0.25f))
                drawCircle(Color.White, radius = eyeR * 0.36f, center = Offset(cx + eyeDx - eyeR * 0.25f, eyeY - eyeR * 0.25f))
            }

            // Tiny triangle nose + cute 'w' mouth
            val noseY = cy + headR * 0.16f
            drawCircle(earInnerColor, radius = headR * 0.09f, center = Offset(cx, noseY))
            val mouthPath =
                Path().apply {
                    moveTo(cx - headR * 0.22f, noseY + headR * 0.16f)
                    quadraticTo(cx - headR * 0.10f, noseY + headR * 0.28f, cx, noseY + headR * 0.14f)
                    quadraticTo(cx + headR * 0.10f, noseY + headR * 0.28f, cx + headR * 0.22f, noseY + headR * 0.16f)
                }
            drawPath(
                mouthPath,
                color = Color(0xFF1A1210),
                style = Stroke(width = w * 0.032f, cap = StrokeCap.Round, join = StrokeJoin.Round),
            )

            // 3 dancing equalizer bars above cat head
            val barW = w * 0.055f
            val barGap = w * 0.09f
            val barBaseY = cy - headR * 1.15f
            for (i in -1..1) {
                val hFrac = 0.45f + 0.55f * ((sin(wavePhase + i * 1.2f) + 1f) * 0.5f)
                val barH = h * 0.15f * hFrac
                val bx = cx + i * barGap - barW / 2f
                drawRoundRect(
                    color = if (i == 0) MeowsicPalette.SpotifyEmerald else earInnerColor,
                    topLeft = Offset(bx, barBaseY - barH),
                    size = Size(barW, barH),
                    cornerRadius = CornerRadius(barW / 2f, barW / 2f),
                )
            }
        }

        if (showLabel) {
            Spacer(Modifier.height(6.dp))
            Row(
                modifier =
                    Modifier
                        .clip(RoundedCornerShape(50))
                        .background(MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.85f))
                        .border(1.dp, MeowsicPalette.GlassBorderWarm, RoundedCornerShape(50))
                        .padding(horizontal = 12.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Box(
                    modifier =
                        Modifier
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(MeowsicPalette.SpotifyEmerald),
                )
                Text(
                    text = labelText,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold, letterSpacing = 0.2.sp),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

/** Crisp static/mini Meowsic cat + music-note badge icon for headers and glass cards. */
@Composable
fun MeowsicCatBadgeIcon(
    modifier: Modifier = Modifier,
    size: Dp = 28.dp,
    tint: Color = MeowsicPalette.ChampagneGold,
    cutoutColor: Color = MeowsicPalette.VelvetEspresso,
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val cx = w * 0.5f
        val cy = h * 0.55f
        val r = w * 0.36f

        val leftEar =
            Path().apply {
                moveTo(cx - r * 0.82f, cy - r * 0.18f)
                lineTo(cx - r * 0.86f, cy - r * 1.15f)
                lineTo(cx - r * 0.16f, cy - r * 0.72f)
                close()
            }
        val rightEar =
            Path().apply {
                moveTo(cx + r * 0.82f, cy - r * 0.18f)
                lineTo(cx + r * 0.86f, cy - r * 1.15f)
                lineTo(cx + r * 0.16f, cy - r * 0.72f)
                close()
            }
        drawPath(leftEar, color = tint)
        drawPath(rightEar, color = tint)
        drawOval(
            color = tint,
            topLeft = Offset(cx - r, cy - r * 0.80f),
            size = Size(r * 2f, r * 1.65f),
        )
        // Minimal music note inside cat silhouette
        val noteR = r * 0.22f
        drawCircle(cutoutColor, radius = noteR, center = Offset(cx - r * 0.12f, cy + r * 0.22f))
        drawLine(
            color = cutoutColor,
            start = Offset(cx + r * 0.08f, cy + r * 0.20f),
            end = Offset(cx + r * 0.08f, cy - r * 0.36f),
            strokeWidth = w * 0.09f,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = cutoutColor,
            start = Offset(cx + r * 0.08f, cy - r * 0.36f),
            end = Offset(cx + r * 0.38f, cy - r * 0.26f),
            strokeWidth = w * 0.09f,
            cap = StrokeCap.Round,
        )
    }
}
