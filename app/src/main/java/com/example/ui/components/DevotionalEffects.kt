package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.config.OwnerConfig
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.DeepSaffron
import com.example.ui.theme.DeepSanctum
import com.example.ui.theme.LuminousGold
import com.example.ui.theme.RadiantSaffron
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private data class GoldenParticle(
    val xFraction: Float,
    val yOffset: Float,
    val radiusDp: Float,
    val speedFactor: Float,
    val driftAmplitude: Float,
    val alpha: Float
)

/**
 * Subtle floating golden light particles for peaceful devotional atmosphere.
 */
@Composable
fun FloatingGoldenParticles(
    modifier: Modifier = Modifier,
    particleColor: Color = LuminousGold,
    particleCount: Int = 18
) {
    val particles = remember(particleCount) {
        List(particleCount) { index ->
            val seed = (index * 73 + 19) % 100
            GoldenParticle(
                xFraction = (index + 0.5f) / particleCount,
                yOffset = seed / 100f,
                radiusDp = 1.6f + (index % 4) * 0.8f,
                speedFactor = 0.65f + (index % 5) * 0.14f,
                driftAmplitude = 10f + (index % 3) * 8f,
                alpha = 0.18f + (index % 4) * 0.11f
            )
        }
    }

    val transition = rememberInfiniteTransition(label = "particles")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 16000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "particle_progress"
    )

    Canvas(modifier = modifier) {
        particles.forEachIndexed { idx, p ->
            val cycle = (progress * p.speedFactor + p.yOffset) % 1f
            val y = size.height * (1f - cycle)
            val sway = sin((cycle * 2f * PI + idx).toDouble()).toFloat() * p.driftAmplitude
            val x = (size.width * p.xFraction + sway).coerceIn(0f, size.width)
            val edgeFade = sin(cycle * PI).toFloat().coerceIn(0f, 1f)
            val r = p.radiusDp.dp.toPx()

            drawCircle(
                color = particleColor.copy(alpha = p.alpha * edgeFade),
                radius = r * 2.4f,
                center = Offset(x, y)
            )
            drawCircle(
                color = particleColor.copy(alpha = (p.alpha * 1.6f).coerceAtMost(0.75f) * edgeFade),
                radius = r,
                center = Offset(x, y)
            )
        }
    }
}

/**
 * Animated brass diya flame illustration drawn with Compose Canvas.
 */
@Composable
fun AnimatedDiyaIcon(
    modifier: Modifier = Modifier,
    size: Dp = 36.dp
) {
    val transition = rememberInfiniteTransition(label = "diya_flame")
    val flicker by transition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 950, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "flicker"
    )
    val glowAlpha by transition.animateFloat(
        initialValue = 0.25f,
        targetValue = 0.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow_alpha"
    )

    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f

        // Warm outer halo
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    LuminousGold.copy(alpha = glowAlpha),
                    RadiantSaffron.copy(alpha = glowAlpha * 0.45f),
                    Color.Transparent
                ),
                center = Offset(cx, h * 0.36f),
                radius = w * 0.48f
            ),
            radius = w * 0.48f,
            center = Offset(cx, h * 0.36f)
        )

        // Outer flame
        val flameTop = h * (0.10f + (1.12f - flicker) * 0.06f)
        val flameBase = h * 0.56f
        val flameWidth = w * 0.19f * flicker
        val outerFlame = Path().apply {
            moveTo(cx, flameTop)
            cubicTo(
                cx + flameWidth, h * 0.34f,
                cx + flameWidth * 0.9f, flameBase,
                cx, flameBase
            )
            cubicTo(
                cx - flameWidth * 0.9f, flameBase,
                cx - flameWidth, h * 0.34f,
                cx, flameTop
            )
            close()
        }
        drawPath(
            path = outerFlame,
            brush = Brush.verticalGradient(
                colors = listOf(LuminousGold, RadiantSaffron, DeepSaffron)
            )
        )

        // Inner flame core
        val innerFlame = Path().apply {
            moveTo(cx, flameTop + h * 0.11f)
            cubicTo(
                cx + flameWidth * 0.45f, h * 0.42f,
                cx + flameWidth * 0.4f, flameBase - h * 0.03f,
                cx, flameBase - h * 0.03f
            )
            cubicTo(
                cx - flameWidth * 0.4f, flameBase - h * 0.03f,
                cx - flameWidth * 0.45f, h * 0.42f,
                cx, flameTop + h * 0.11f
            )
            close()
        }
        drawPath(path = innerFlame, color = Color(0xFFFFF8D6))

        // Brass bowl
        val bowlTop = h * 0.58f
        val bowlBottom = h * 0.84f
        val bowlPath = Path().apply {
            moveTo(w * 0.16f, bowlTop)
            lineTo(w * 0.84f, bowlTop)
            cubicTo(
                w * 0.78f, bowlBottom,
                w * 0.62f, bowlBottom,
                cx, bowlBottom
            )
            cubicTo(
                w * 0.38f, bowlBottom,
                w * 0.22f, bowlBottom,
                w * 0.16f, bowlTop
            )
            close()
        }
        drawPath(
            path = bowlPath,
            brush = Brush.horizontalGradient(
                colors = listOf(AntiqueGold, LuminousGold, AntiqueGold)
            )
        )

        // Diya base pedestal
        drawRoundRect(
            color = AntiqueGold,
            topLeft = Offset(w * 0.34f, h * 0.84f),
            size = androidx.compose.ui.geometry.Size(w * 0.32f, h * 0.08f),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(4f, 4f)
        )
    }
}

/**
 * Brand logo crest used on headers and welcome splash.
 */
@Composable
fun BrandCrestLogo(
    modifier: Modifier = Modifier,
    size: Dp = 44.dp
) {
    Surface(
        modifier = modifier.size(size),
        shape = CircleShape,
        color = DeepSanctum,
        border = BorderStroke(1.5.dp, LuminousGold)
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_launcher_emblem),
            contentDescription = "${OwnerConfig.BRAND_NAME} Emblem",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape)
        )
    }
}

/**
 * Ornamental golden lotus divider.
 */
@Composable
fun SacredDivider(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(1.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(Color.Transparent, MaterialTheme.colorScheme.secondary.copy(alpha = 0.65f))
                    )
                )
        )
        Text(
            text = "  ॐ  ",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.secondary,
            fontWeight = FontWeight.Bold
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .height(1.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(MaterialTheme.colorScheme.secondary.copy(alpha = 0.65f), Color.Transparent)
                    )
                )
        )
    }
}

/**
 * Reusable warm-elevated devotional card with gold hairline border.
 */
@Composable
fun DevotionalCard(
    modifier: Modifier = Modifier,
    highlighted: Boolean = false,
    content: @Composable () -> Unit
) {
    val borderColor = if (highlighted) {
        MaterialTheme.colorScheme.secondary.copy(alpha = 0.75f)
    } else {
        MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = if (highlighted) {
                MaterialTheme.colorScheme.surfaceVariant
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = BorderStroke(1.dp, borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = if (highlighted) 3.dp else 1.dp)
    ) {
        content()
    }
}

/**
 * Pill badge for status highlights (e.g., PAID SERVICE, No Registration Required).
 */
@Composable
fun SacredBadge(
    text: String,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.secondaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onSecondaryContainer
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = containerColor,
        border = BorderStroke(1.dp, contentColor.copy(alpha = 0.25f))
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = contentColor,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
        )
    }
}

/**
 * Attractively animated initial devotional loading veil.
 */
@Composable
fun DevotionalSplashOverlay(
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "splash_ring")
    val pulse by transition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DeepSanctum, Color(0xFF330F07), DeepSanctum)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        FloatingGoldenParticles(modifier = Modifier.fillMaxSize(), particleCount = 24)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(32.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Canvas(modifier = Modifier.size((128 * pulse).dp)) {
                    val radius = size.minDimension / 2f
                    for (i in 0 until 12) {
                        val angle = (i * 30.0) * PI / 180.0
                        val start = Offset(
                            center.x + (radius * 0.72f * cos(angle)).toFloat(),
                            center.y + (radius * 0.72f * sin(angle)).toFloat()
                        )
                        val end = Offset(
                            center.x + (radius * 0.96f * cos(angle)).toFloat(),
                            center.y + (radius * 0.96f * sin(angle)).toFloat()
                        )
                        drawLine(
                            color = LuminousGold.copy(alpha = 0.45f),
                            start = start,
                            end = end,
                            strokeWidth = 2.dp.toPx()
                        )
                    }
                }
                BrandCrestLogo(size = 88.dp)
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "JAI SHRI RAM",
                style = MaterialTheme.typography.labelLarge,
                color = LuminousGold,
                letterSpacing = androidx.compose.ui.unit.TextUnit(3f, androidx.compose.ui.unit.TextUnitType.Sp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = OwnerConfig.BRAND_NAME,
                style = MaterialTheme.typography.headlineLarge,
                color = Color(0xFFFFF4E3),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = OwnerConfig.TAGLINE,
                style = MaterialTheme.typography.bodyMedium,
                color = LuminousGold.copy(alpha = 0.85f),
                textAlign = TextAlign.Center,
                modifier = Modifier.alpha(0.9f)
            )
            Spacer(modifier = Modifier.height(20.dp))
            AnimatedDiyaIcon(size = 42.dp)
        }
    }
}
