package com.example.ui.screens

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
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.config.OwnerConfig
import com.example.data.BookingFormData
import com.example.data.BookingValidationErrors
import com.example.data.CountryOption
import com.example.data.InternationalDirectory
import com.example.data.ServiceCategoryId
import com.example.ui.components.DevotionalCard
import com.example.ui.components.SacredBadge
import com.example.util.ExternalIntentHelper
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(
    form: BookingFormData,
    errors: BookingValidationErrors,
    preparedSummary: String?,
    onCustomerNameChange: (String) -> Unit,
    onCountrySelected: (CountryOption) -> Unit,
    onEmailChange: (String) -> Unit,
    onWhatsappChange: (String) -> Unit,
    onBookingForSelected: (ServiceCategoryId) -> Unit,
    onPurposeChange: (String) -> Unit,
    onPreferredDateChange: (String) -> Unit,
    onSpecialPrayerChange: (String) -> Unit,
    onSubmitClick: () -> Unit,
    onEditDetailsClick: () -> Unit,
    onClearFormClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    var showDatePicker by remember { mutableStateOf(false) }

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
                text = "Book 1080 Ram Naam Jaap",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SacredBadge(text = "PAID SERVICE")
                SacredBadge(text = "No Account Required")
            }

            if (preparedSummary == null) {
                // Privacy & Paid Service Banner
                DevotionalCard(highlighted = true) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LockOpen,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Instant Enquiry — Zero Sign-Up",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "No registration, password, or OTP needed. Your enquiry details stay in session memory only and are sent directly by you via WhatsApp or Email. Booking is confirmed only after the owner responds.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Form Card
                DevotionalCard {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        OutlinedTextField(
                            value = form.customerName,
                            onValueChange = onCustomerNameChange,
                            label = { Text("Customer Name *") },
                            placeholder = { Text("Enter devotee full name") },
                            isError = errors.customerName != null,
                            supportingText = errors.customerName?.let { msg -> { Text(msg) } },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("booking_name_input")
                        )

                        CountryDropdownSelector(
                            selectedCountry = form.selectedCountry,
                            onCountrySelected = onCountrySelected
                        )

                        OutlinedTextField(
                            value = form.emailAddress,
                            onValueChange = onEmailChange,
                            label = { Text("Email Address *") },
                            placeholder = { Text("devotee@example.com") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            isError = errors.emailAddress != null,
                            supportingText = errors.emailAddress?.let { msg -> { Text(msg) } },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("booking_email_input")
                        )

                        OutlinedTextField(
                            value = form.whatsappNumber,
                            onValueChange = onWhatsappChange,
                            label = { Text("WhatsApp Number with Country Code *") },
                            placeholder = { Text("+91 98XXXXXXXX") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            isError = errors.whatsappNumber != null,
                            supportingText = errors.whatsappNumber?.let { msg -> { Text(msg) } },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("booking_whatsapp_input")
                        )

                        ServiceCategoryDropdown(
                            selected = form.bookingFor,
                            onSelected = onBookingForSelected
                        )

                        OutlinedTextField(
                            value = form.purposeOfJaap,
                            onValueChange = onPurposeChange,
                            label = { Text("Purpose of Jaap *") },
                            placeholder = { Text("e.g., Health, Peace, Gratitude, New Venture") },
                            isError = errors.purposeOfJaap != null,
                            supportingText = errors.purposeOfJaap?.let { msg -> { Text(msg) } },
                            minLines = 2,
                            maxLines = 3,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("booking_purpose_input")
                        )

                        OutlinedTextField(
                            value = form.preferredDate,
                            onValueChange = onPreferredDateChange,
                            label = { Text("Preferred Date *") },
                            placeholder = { Text("Select or enter date (e.g., 15 Dec 2026)") },
                            isError = errors.preferredDate != null,
                            supportingText = errors.preferredDate?.let { msg -> { Text(msg) } },
                            trailingIcon = {
                                TextButton(
                                    onClick = { showDatePicker = true },
                                    modifier = Modifier.testTag("booking_pick_date_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.CalendarMonth,
                                        contentDescription = "Choose Date"
                                    )
                                }
                            },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("booking_date_input")
                        )

                        OutlinedTextField(
                            value = form.specialPrayer,
                            onValueChange = onSpecialPrayerChange,
                            label = { Text("Special Prayer or Message (Optional)") },
                            placeholder = { Text("Any specific sankalp, names, or occasion note") },
                            minLines = 2,
                            maxLines = 4,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("booking_prayer_input")
                        )

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Payments,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "${OwnerConfig.SERVICE_PRICE_LABEL}. Payment is arranged directly with the owner only after confirmation.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }

                        Button(
                            onClick = onSubmitClick,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("booking_submit_button"),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Text(
                                text = "Generate Booking Enquiry Summary",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            } else {
                // Booking Summary & Acknowledgement View
                DevotionalCard(highlighted = true) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Booking Enquiry Prepared",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Important: Your booking is NOT confirmed yet. It is subject to owner confirmation and direct payment arrangement via WhatsApp or Email.",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(12.dp)
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = preparedSummary,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(14.dp)
                            )
                        }

                        if (OwnerConfig.WHATSAPP_NUMBER.isBlank() || OwnerConfig.BUSINESS_EMAIL.isBlank()) {
                            Text(
                                text = "Owner Setup Notice: Owner WhatsApp/Email in OwnerConfig.kt is currently blank, so sending will open your device share/composer with the formatted booking message ready.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Button(
                            onClick = {
                                ExternalIntentHelper.openWhatsAppWithMessage(context, preparedSummary)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("booking_send_whatsapp_button"),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Chat,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Send Booking via WhatsApp")
                        }

                        OutlinedButton(
                            onClick = {
                                ExternalIntentHelper.openEmailEnquiry(
                                    context = context,
                                    subject = "1080 Ram Naam Jaap Booking Enquiry — ${form.customerName.trim()}",
                                    body = preparedSummary
                                )
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("booking_send_email_button"),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Email,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Send Booking via Email Enquiry")
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    ExternalIntentHelper.copyToClipboard(
                                        context,
                                        "Ram Ram 1080 Booking",
                                        preparedSummary
                                    )
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("booking_copy_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ContentCopy,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Copy")
                            }
                            OutlinedButton(
                                onClick = onEditDetailsClick,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("booking_edit_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Edit,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Edit")
                            }
                        }

                        TextButton(
                            onClick = onClearFormClick,
                            modifier = Modifier
                                .align(Alignment.CenterHorizontally)
                                .testTag("booking_new_enquiry_button")
                        ) {
                            Text("Start Fresh Enquiry")
                        }

                        Text(
                            text = "Note: WhatsApp and Email are external communication services outside this app.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val formatter = SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH).apply {
                                timeZone = TimeZone.getTimeZone("UTC")
                            }
                            onPreferredDateChange(formatter.format(Date(millis)))
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("Select")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountryDropdownSelector(
    selectedCountry: CountryOption,
    onCountrySelected: (CountryOption) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = "${selectedCountry.name} (${selectedCountry.dialCode})",
            onValueChange = {},
            readOnly = true,
            label = { Text("Country *") },
            leadingIcon = {
                Icon(imageVector = Icons.Filled.Public, contentDescription = null)
            },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
                .testTag("country_selector_dropdown")
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            InternationalDirectory.countries.forEach { country ->
                DropdownMenuItem(
                    text = { Text("${country.name} (${country.dialCode}) • ${country.region}") },
                    onClick = {
                        onCountrySelected(country)
                        expanded = false
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ServiceCategoryDropdown(
    selected: ServiceCategoryId,
    onSelected: (ServiceCategoryId) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = Modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = selected.title,
            onValueChange = {},
            readOnly = true,
            label = { Text("Booking For Whom *") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
                .testTag("booking_for_dropdown")
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            ServiceCategoryId.entries.forEach { category ->
                DropdownMenuItem(
                    text = { Text(category.title) },
                    onClick = {
                        onSelected(category)
                        expanded = false
                    }
                )
            }
        }
    }
}
