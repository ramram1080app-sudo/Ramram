package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.config.OwnerConfig
import com.example.ui.components.AnimatedDiyaIcon
import com.example.ui.components.DevotionalCard
import com.example.ui.components.FloatingGoldenParticles
import com.example.ui.components.SacredBadge
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.DeepSaffron
import com.example.ui.theme.DeepSanctum
import com.example.ui.theme.LuminousGold
import com.example.ui.theme.RadiantSaffron

@Composable
fun CounterScreen(
    jaapCount: Int,
    onIncrementClick: () -> Unit,
    onResetConfirm: () -> Unit,
    onBookTeamJaapClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val haptics = LocalHapticFeedback.current
    val scrollState = rememberScrollState()
    var showResetDialog by remember { mutableStateOf(false) }

    val target = OwnerConfig.JAAP_TARGET
    val isComplete = jaapCount >= target
    val progress = (jaapCount.toFloat() / target.toFloat()).coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = spring(),
        label = "jaap_ring_progress"
    )
    val malasCompleted = jaapCount / 108
    val currentMalaBead = jaapCount % 108

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        DeepSanctum,
                        Color(0xFF2B0B05),
                        DeepSanctum
                    )
                )
            )
    ) {
        FloatingGoldenParticles(
            modifier = Modifier.fillMaxSize(),
            particleColor = LuminousGold,
            particleCount = if (isComplete) 34 else 18
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .padding(horizontal = 18.dp, vertical = 18.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                SacredBadge(
                    text = "FREE PERSONAL PRACTICE • SAVED ON DEVICE",
                    containerColor = LuminousGold.copy(alpha = 0.16f),
                    contentColor = LuminousGold
                )

                // Sacred RAM RAM RAM RAM RAM Banner
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = Color(0xFF351108),
                    border = BorderStroke(1.dp, LuminousGold.copy(alpha = 0.55f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 14.dp, horizontal = 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            AnimatedDiyaIcon(size = 28.dp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "RAM  RAM  RAM  RAM  RAM",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = LuminousGold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            AnimatedDiyaIcon(size = 28.dp)
                        }
                        Text(
                            text = "Personal 1080 Ram Naam Jaap Sankalp",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFF3DEC0)
                        )
                    }
                }

                // Completion Celebration Card
                AnimatedVisibility(
                    visible = isComplete,
                    enter = fadeIn() + scaleIn()
                ) {
                    Surface(
                        shape = MaterialTheme.shapes.large,
                        color = Color(0xFF4A2008),
                        border = BorderStroke(1.5.dp, LuminousGold),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("counter_completion_banner")
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Celebration,
                                contentDescription = "1080 Jaap Completed",
                                tint = LuminousGold,
                                modifier = Modifier.size(36.dp)
                            )
                            Text(
                                text = "1080 Ram Naam Jaap Completed!",
                                style = MaterialTheme.typography.headlineSmall,
                                color = LuminousGold,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Jai Shri Ram! May Lord Shri Ram's grace bring peace, clarity, and auspiciousness to you and your loved ones.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFFFFF4E3),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                // Circular Progress Mandala & Count Readout
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(230.dp)
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val strokeWidth = 14.dp.toPx()
                        drawArc(
                            color = Color.White.copy(alpha = 0.12f),
                            startAngle = -90f,
                            sweepAngle = 360f,
                            useCenter = false,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                        drawArc(
                            brush = Brush.sweepGradient(
                                colors = listOf(
                                    RadiantSaffron,
                                    LuminousGold,
                                    DeepSaffron,
                                    LuminousGold
                                )
                            ),
                            startAngle = -90f,
                            sweepAngle = 360f * animatedProgress,
                            useCenter = false,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$jaapCount",
                            style = MaterialTheme.typography.displayLarge,
                            color = Color(0xFFFFF4E3),
                            modifier = Modifier.testTag("counter_value_text")
                        )
                        Text(
                            text = "of $target Jaap",
                            style = MaterialTheme.typography.titleSmall,
                            color = LuminousGold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Malas: $malasCompleted / 10  •  Bead $currentMalaBead/108",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFE7CAA0)
                        )
                    }
                }

                // Linear Progress Bar
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Progress",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFFF3DEC0)
                        )
                        Text(
                            text = "${(progress * 100).toInt()}%",
                            style = MaterialTheme.typography.labelMedium,
                            color = LuminousGold,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    LinearProgressIndicator(
                        progress = { animatedProgress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp),
                        color = LuminousGold,
                        trackColor = Color.White.copy(alpha = 0.15f),
                        strokeCap = StrokeCap.Round
                    )
                }

                // Primary Manual Counting Button
                val buttonScale by animateFloatAsState(
                    targetValue = if (isComplete) 0.96f else 1f,
                    label = "chant_button_scale"
                )
                Button(
                    onClick = {
                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onIncrementClick()
                    },
                    enabled = !isComplete,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DeepSaffron,
                        contentColor = Color.White,
                        disabledContainerColor = AntiqueGold.copy(alpha = 0.35f),
                        disabledContentColor = Color(0xFFFFF4E3)
                    ),
                    border = BorderStroke(2.dp, LuminousGold),
                    modifier = Modifier
                        .size(144.dp)
                        .scale(buttonScale)
                        .testTag("counter_tap_button")
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.SelfImprovement,
                            contentDescription = null,
                            modifier = Modifier.size(30.dp)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (isComplete) "COMPLETE" else "CHANT\nRAM",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // Reset Button with Confirmation
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = { showResetDialog = true },
                        enabled = jaapCount > 0,
                        border = BorderStroke(1.dp, LuminousGold.copy(alpha = 0.55f)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = LuminousGold
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("counter_reset_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Reset Counter")
                    }
                }

                // Clear Separation Disclaimer
                DevotionalCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Personal Practice vs. Paid Service",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "This counter is a free personal devotional tool saved only on your device. It is separate from our paid team-performed 1080 Ram Naam Jaap service.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        TextButton(
                            onClick = onBookTeamJaapClick,
                            modifier = Modifier.testTag("counter_book_paid_service_button")
                        ) {
                            Text("Book Paid Team-Performed 1080 Jaap →")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset Personal Jaap Counter?") },
            text = {
                Text("This will reset your locally saved personal count from $jaapCount back to 0. Are you sure?")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onResetConfirm()
                        showResetDialog = false
                    },
                    modifier = Modifier.testTag("counter_reset_confirm_button")
                ) {
                    Text("Reset to 0")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showResetDialog = false },
                    modifier = Modifier.testTag("counter_reset_cancel_button")
                ) {
                    Text("Keep Count")
                }
            }
        )
    }
}
