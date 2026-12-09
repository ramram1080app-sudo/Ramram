package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.config.OwnerConfig
import com.example.data.CountryOption
import com.example.data.InternationalDirectory
import com.example.ui.components.DevotionalCard
import com.example.ui.components.SacredDivider
import com.example.util.ExternalIntentHelper
import com.example.viewmodel.ContactFormData
import com.example.viewmodel.ContactValidationErrors

@Composable
fun ConnectScreen(
    contactForm: ContactFormData,
    contactErrors: ContactValidationErrors,
    preparedContactMessage: String?,
    onContactNameChange: (String) -> Unit,
    onContactCountrySelected: (CountryOption) -> Unit,
    onContactEmailChange: (String) -> Unit,
    onContactMessageChange: (String) -> Unit,
    onSubmitContactEnquiry: () -> Unit,
    onClearPreparedContactMessage: () -> Unit,
    onOpenPrivacyPolicy: () -> Unit,
    onOpenTermsOfService: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 680.dp)
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "About, Global Reach & Contact",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            // About Us Section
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
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "About Us",
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }
                    Text(
                        text = OwnerConfig.MISSION_STATEMENT,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Every paid 1080 Ram Naam Jaap offering is performed with reverence by our team on behalf of the devotee. There are no memberships, no logins, and no hidden subscriptions.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Global Reach Section
            DevotionalCard {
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
                            text = "Global Reach",
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }
                    Text(
                        text = "Devotees from around the world can reach us directly through WhatsApp or Email. We welcome enquiries respectfully across cultures and time zones, and confirm every booking personally.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    InternationalDirectory.regionalReachHighlights.forEach { (region, detail) ->
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = "• $region",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = detail,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(start = 10.dp)
                            )
                        }
                    }
                }
            }

            // Direct Contact & Social Channels
            DevotionalCard {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Direct Contact & Social Media",
                        style = MaterialTheme.typography.headlineSmall
                    )

                    val emailDisplay = OwnerConfig.BUSINESS_EMAIL.ifBlank {
                        "Not yet set (configure BUSINESS_EMAIL in OwnerConfig.kt)"
                    }
                    val whatsappDisplay = OwnerConfig.WHATSAPP_DISPLAY.ifBlank {
                        if (OwnerConfig.WHATSAPP_NUMBER.isNotBlank()) "+${OwnerConfig.WHATSAPP_NUMBER}"
                        else "Not yet set (configure WHATSAPP_NUMBER in OwnerConfig.kt)"
                    }

                    Text(
                        text = "Email: $emailDisplay\nWhatsApp: $whatsappDisplay",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                ExternalIntentHelper.openWhatsAppWithMessage(
                                    context,
                                    "🙏 Jai Shri Ram — I would like to enquire about ${OwnerConfig.MAIN_PACKAGE_NAME}."
                                )
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("connect_whatsapp_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Chat,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("WhatsApp")
                        }
                        OutlinedButton(
                            onClick = {
                                ExternalIntentHelper.openEmailEnquiry(
                                    context = context,
                                    subject = "Enquiry — ${OwnerConfig.BRAND_NAME}",
                                    body = "Jai Shri Ram,\n\nI would like to enquire about 1080 Ram Naam Jaap services."
                                )
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("connect_email_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Email,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Email")
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                ExternalIntentHelper.openUrl(context, OwnerConfig.YOUTUBE_URL)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("connect_youtube_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PlayCircle,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("YouTube")
                        }
                        OutlinedButton(
                            onClick = {
                                ExternalIntentHelper.openUrl(context, OwnerConfig.INSTAGRAM_URL)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("connect_instagram_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Favorite,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Instagram")
                        }
                    }
                }
            }

            // Worldwide Contact Enquiry Form
            DevotionalCard {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Worldwide Enquiry Form",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Have a question from anywhere in the world? Prepare your message below and send it via Email or WhatsApp.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (preparedContactMessage == null) {
                        OutlinedTextField(
                            value = contactForm.name,
                            onValueChange = onContactNameChange,
                            label = { Text("Your Name *") },
                            isError = contactErrors.name != null,
                            supportingText = contactErrors.name?.let { msg -> { Text(msg) } },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_name_input")
                        )

                        CountryDropdownSelector(
                            selectedCountry = contactForm.country,
                            onCountrySelected = onContactCountrySelected
                        )

                        OutlinedTextField(
                            value = contactForm.email,
                            onValueChange = onContactEmailChange,
                            label = { Text("Your Email *") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            isError = contactErrors.email != null,
                            supportingText = contactErrors.email?.let { msg -> { Text(msg) } },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_email_input")
                        )

                        OutlinedTextField(
                            value = contactForm.message,
                            onValueChange = onContactMessageChange,
                            label = { Text("Enquiry Message *") },
                            isError = contactErrors.message != null,
                            supportingText = contactErrors.message?.let { msg -> { Text(msg) } },
                            minLines = 3,
                            maxLines = 5,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("contact_message_input")
                        )

                        Button(
                            onClick = onSubmitContactEnquiry,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("contact_submit_button")
                        ) {
                            Text("Prepare Worldwide Enquiry")
                        }
                    } else {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = preparedContactMessage,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = {
                                    ExternalIntentHelper.openWhatsAppWithMessage(
                                        context,
                                        preparedContactMessage
                                    )
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("contact_send_whatsapp_button")
                            ) {
                                Text("WhatsApp")
                            }
                            OutlinedButton(
                                onClick = {
                                    ExternalIntentHelper.openEmailEnquiry(
                                        context = context,
                                        subject = "Worldwide Enquiry — ${contactForm.name.trim()}",
                                        body = preparedContactMessage
                                    )
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("contact_send_email_button")
                            ) {
                                Text("Email")
                            }
                        }
                        OutlinedButton(
                            onClick = onClearPreparedContactMessage,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Edit Enquiry")
                        }
                    }
                }
            }

            SacredDivider()

            // Legal & Privacy Links
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onOpenPrivacyPolicy,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("connect_privacy_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.PrivacyTip,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Privacy Policy")
                }
                OutlinedButton(
                    onClick = onOpenTermsOfService,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("connect_terms_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Gavel,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Terms of Service")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun LegalPolicyScreen(
    isPrivacyPolicy: Boolean,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val scrollState = rememberScrollState()
    val title = if (isPrivacyPolicy) "Privacy Policy" else "Terms of Service"

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("legal_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back"
                )
            }
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.widthIn(max = 680.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                DevotionalCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "${OwnerConfig.OPERATOR_DISPLAY_NAME} • ${OwnerConfig.LAST_UPDATED_LABEL}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        if (isPrivacyPolicy) {
                            PolicySection(
                                heading = "1. No Registration & No Tracking",
                                body = "This platform requires zero registration, no login, no passwords, and no OTP verification. We do not use analytics trackers, advertising SDKs, or tracking cookies."
                            )
                            PolicySection(
                                heading = "2. Local Device Storage",
                                body = "Only your personal Ram Jaap Counter progress (an integer from 0 to 1080) is stored locally on your device. Booking enquiries and contact form inputs are kept strictly in active memory while composing and are NOT written to device storage or any backend database."
                            )
                            PolicySection(
                                heading = "3. External Communication Services",
                                body = "When you choose to send a booking or contact enquiry via WhatsApp or Email, your device opens those external third-party applications. Communications sent there are governed by WhatsApp's and your email provider's respective privacy policies."
                            )
                            PolicySection(
                                heading = "4. Contact for Privacy Questions",
                                body = "Owner contact details can be updated anytime in OwnerConfig.kt and viewed on the Contact section."
                            )
                        } else {
                            PolicySection(
                                heading = "1. Paid Performed-on-Behalf Service",
                                body = "RAM RAM 1080 TIMES offers a paid devotional service in which our team performs 1080 Ram Naam Jaap on behalf of devotees. Submitting a booking form prepares an enquiry only and does NOT constitute a confirmed booking."
                            )
                            PolicySection(
                                heading = "2. Confirmation & Direct Payment",
                                body = "A booking becomes confirmed only after the owner directly reviews your enquiry via WhatsApp or Email and confirms availability, Dakshina/fee, and direct payment instructions. No automated card processing occurs inside this app."
                            )
                            PolicySection(
                                heading = "3. Free Personal Ram Jaap Counter",
                                body = "The built-in 0–1080 Ram Jaap Counter is provided freely for personal spiritual practice and is completely separate from paid team-performed offerings."
                            )
                            PolicySection(
                                heading = "4. Respectful Use",
                                body = "All public sections of this app are open immediately without fees or accounts. Please provide accurate contact information when submitting genuine devotional booking enquiries."
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun PolicySection(heading: String, body: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = heading,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = body,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
