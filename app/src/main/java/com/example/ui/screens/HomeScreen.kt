package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.config.OwnerConfig
import com.example.data.InternationalDirectory
import com.example.ui.components.AnimatedDiyaIcon
import com.example.ui.components.BrandCrestLogo
import com.example.ui.components.DevotionalCard
import com.example.ui.components.FloatingGoldenParticles
import com.example.ui.components.SacredBadge
import com.example.ui.components.SacredDivider
import com.example.ui.theme.DeepSanctum
import com.example.ui.theme.LuminousGold
import com.example.util.ExternalIntentHelper

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    jaapCount: Int,
    onBookJaapClick: () -> Unit,
    onExploreServicesClick: () -> Unit,
    onOpenCounterClick: () -> Unit,
    onOpenConnectClick: () -> Unit,
    onOpenLegalPolicy: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        FloatingGoldenParticles(
            modifier = Modifier.fillMaxSize(),
            particleColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f),
            particleCount = 14
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                // Brand Header Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        BrandCrestLogo(size = 48.dp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = OwnerConfig.BRAND_NAME,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = OwnerConfig.TAGLINE,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    AnimatedDiyaIcon(size = 38.dp)
                }

                // Lord Shri Ram Devotional Hero Banner
                Surface(
                    shape = MaterialTheme.shapes.extraLarge,
                    color = DeepSanctum,
                    shadowElevation = 4.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_ram_hero),
                            contentDescription = "Sacred devotional artwork of Lord Shri Ram in temple radiance",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(270.dp)
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(270.dp)
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            DeepSanctum.copy(alpha = 0.30f),
                                            DeepSanctum.copy(alpha = 0.55f),
                                            DeepSanctum.copy(alpha = 0.94f)
                                        )
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp)
                                .align(Alignment.BottomStart),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                SacredBadge(
                                    text = "🙏 ${OwnerConfig.GREETING}",
                                    containerColor = LuminousGold.copy(alpha = 0.22f),
                                    contentColor = LuminousGold
                                )
                                SacredBadge(
                                    text = "No Login Needed",
                                    containerColor = Color.White.copy(alpha = 0.14f),
                                    contentColor = Color(0xFFFFF4E3)
                                )
                            }

                            Text(
                                text = "1080 Ram Naam Jaap\nPerformed With Devotion",
                                style = MaterialTheme.typography.headlineLarge,
                                color = Color(0xFFFFF4E3)
                            )

                            Text(
                                text = OwnerConfig.HERO_WELCOME,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFFF6E3C6)
                            )
                        }
                    }
                }

                // Primary Hero CTA Buttons
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onBookJaapClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("home_book_jaap_button"),
                        shape = MaterialTheme.shapes.medium,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        contentPadding = PaddingValues(horizontal = 20.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CalendarMonth,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Book Your Ram Naam Jaap",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }

                    OutlinedButton(
                        onClick = onExploreServicesClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("home_explore_services_button"),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Spa,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Explore Our Services",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                // Transparency Callout: Paid Performed-on-Behalf Service vs Free Counter
                DevotionalCard(highlighted = true) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.VerifiedUser,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Our Worldwide Mission",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Text(
                            text = OwnerConfig.MISSION_STATEMENT,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            SacredBadge(text = "PAID 1080 JAAP SERVICE")
                            SacredBadge(text = "Open Worldwide Access")
                        }
                    }
                }

                // Quick-Launch Personal Ram Jaap Counter Card
                DevotionalCard(
                    modifier = Modifier
                        .clickable(onClick = onOpenCounterClick)
                        .testTag("home_counter_shortcut_card")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.size(52.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.SelfImprovement,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    text = "Personal Ram Jaap Counter",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Saved locally on your device: $jaapCount / ${OwnerConfig.JAAP_TARGET}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = "Free personal practice tool (separate from paid service)",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open Jaap Counter",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                // Worldwide Devotional Community Section
                DevotionalCard {
                    Column {
                        Image(
                            painter = painterResource(id = R.drawable.img_worldwide_mission),
                            contentDescription = "Worldwide devotional community globe with diyas and lotus petals",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(168.dp)
                                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                        )
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Public,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = "Worldwide Devotional Community",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Text(
                                text = "Devotees across continents can reach out directly via WhatsApp or email to request 1080 Ram Naam Jaap offerings for themselves, elders, families, and milestones—wherever they live.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            InternationalDirectory.regionalReachHighlights.forEach { (region, detail) ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Favorite,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier
                                            .padding(top = 3.dp)
                                            .size(14.dp)
                                    )
                                    Column {
                                        Text(
                                            text = region,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = detail,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                SacredDivider()

                // Footer with Contact Info, Social Channels & Legal Policies
                DevotionalCard(highlighted = true) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = OwnerConfig.BRAND_NAME,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = OwnerConfig.TAGLINE,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        val emailInfo = OwnerConfig.BUSINESS_EMAIL.ifBlank {
                            "Owner email configurable in OwnerConfig"
                        }
                        val whatsappInfo = OwnerConfig.WHATSAPP_DISPLAY.ifBlank {
                            if (OwnerConfig.WHATSAPP_NUMBER.isNotBlank()) "+${OwnerConfig.WHATSAPP_NUMBER}"
                            else "WhatsApp configurable in OwnerConfig"
                        }

                        Text(
                            text = "Email: $emailInfo\nWhatsApp: $whatsappInfo",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            OutlinedButton(
                                onClick = {
                                    ExternalIntentHelper.openUrl(context, OwnerConfig.YOUTUBE_URL)
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("footer_youtube_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.PlayCircle,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("YouTube", style = MaterialTheme.typography.labelMedium)
                            }
                            OutlinedButton(
                                onClick = {
                                    ExternalIntentHelper.openUrl(context, OwnerConfig.INSTAGRAM_URL)
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("footer_instagram_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Favorite,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Instagram", style = MaterialTheme.typography.labelMedium)
                            }
                        }

                        Row(
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TextButton(
                                onClick = onOpenConnectClick,
                                modifier = Modifier.testTag("footer_contact_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Email,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Contact Us")
                            }
                            Text("•", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            TextButton(
                                onClick = { onOpenLegalPolicy(true) },
                                modifier = Modifier.testTag("footer_privacy_button")
                            ) {
                                Text("Privacy")
                            }
                            Text("•", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            TextButton(
                                onClick = { onOpenLegalPolicy(false) },
                                modifier = Modifier.testTag("footer_terms_button")
                            ) {
                                Text("Terms")
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}
