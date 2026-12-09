package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.BookingFormData
import com.example.data.BookingValidationErrors
import com.example.data.BookingValidator
import com.example.data.CountryOption
import com.example.data.InternationalDirectory
import com.example.data.JaapCounterRepository
import com.example.data.ServiceCategoryId
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ContactFormData(
    val name: String = "",
    val country: CountryOption = InternationalDirectory.countries.first(),
    val email: String = "",
    val message: String = ""
)

data class ContactValidationErrors(
    val name: String? = null,
    val email: String? = null,
    val message: String? = null
) {
    val hasErrors: Boolean
        get() = name != null || email != null || message != null
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val jaapRepository = JaapCounterRepository(application.applicationContext)

    val jaapCount: StateFlow<Int> = jaapRepository.jaapCountFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )

    // Strictly in-memory session state (never stored in DataStore/local storage for privacy)
    private val _bookingForm = MutableStateFlow(BookingFormData())
    val bookingForm: StateFlow<BookingFormData> = _bookingForm.asStateFlow()

    private val _bookingErrors = MutableStateFlow(BookingValidationErrors())
    val bookingErrors: StateFlow<BookingValidationErrors> = _bookingErrors.asStateFlow()

    private val _bookingSummary = MutableStateFlow<String?>(null)
    val bookingSummary: StateFlow<String?> = _bookingSummary.asStateFlow()

    private val _contactForm = MutableStateFlow(ContactFormData())
    val contactForm: StateFlow<ContactFormData> = _contactForm.asStateFlow()

    private val _contactErrors = MutableStateFlow(ContactValidationErrors())
    val contactErrors: StateFlow<ContactValidationErrors> = _contactErrors.asStateFlow()

    private val _contactPreparedMessage = MutableStateFlow<String?>(null)
    val contactPreparedMessage: StateFlow<String?> = _contactPreparedMessage.asStateFlow()

    fun incrementJaapCount() {
        viewModelScope.launch {
            jaapRepository.incrementCount()
        }
    }

    fun resetJaapCount() {
        viewModelScope.launch {
            jaapRepository.resetCount()
        }
    }

    fun updateCustomerName(value: String) {
        _bookingForm.update { it.copy(customerName = value) }
        _bookingErrors.update { it.copy(customerName = null) }
    }

    fun updateCountry(country: CountryOption) {
        _bookingForm.update { current ->
            val currentPhone = current.whatsappNumber.trim()
            val updatedPhone = if (currentPhone.isEmpty() || currentPhone.startsWith("+") && currentPhone.length <= 6) {
                "${country.dialCode} "
            } else {
                current.whatsappNumber
            }
            current.copy(selectedCountry = country, whatsappNumber = updatedPhone)
        }
    }

    fun updateEmail(value: String) {
        _bookingForm.update { it.copy(emailAddress = value) }
        _bookingErrors.update { it.copy(emailAddress = null) }
    }

    fun updateWhatsappNumber(value: String) {
        _bookingForm.update { it.copy(whatsappNumber = value) }
        _bookingErrors.update { it.copy(whatsappNumber = null) }
    }

    fun updateBookingFor(category: ServiceCategoryId) {
        _bookingForm.update { current ->
            val updatedPurpose = if (current.purposeOfJaap.isBlank()) {
                category.defaultPurpose
            } else {
                current.purposeOfJaap
            }
            current.copy(bookingFor = category, purposeOfJaap = updatedPurpose)
        }
    }

    fun preselectServiceForBooking(category: ServiceCategoryId) {
        _bookingForm.update {
            it.copy(
                bookingFor = category,
                purposeOfJaap = category.defaultPurpose
            )
        }
        _bookingSummary.value = null
        _bookingErrors.value = BookingValidationErrors()
    }

    fun updatePurposeOfJaap(value: String) {
        _bookingForm.update { it.copy(purposeOfJaap = value) }
        _bookingErrors.update { it.copy(purposeOfJaap = null) }
    }

    fun updatePreferredDate(value: String) {
        _bookingForm.update { it.copy(preferredDate = value) }
        _bookingErrors.update { it.copy(preferredDate = null) }
    }

    fun updateSpecialPrayer(value: String) {
        _bookingForm.update { it.copy(specialPrayer = value) }
    }

    fun submitBookingEnquiry(): Boolean {
        val form = _bookingForm.value
        val errors = BookingValidator.validate(form)
        _bookingErrors.value = errors
        return if (!errors.hasErrors) {
            _bookingSummary.value = BookingValidator.formatBookingMessage(form)
            true
        } else {
            false
        }
    }

    fun editBookingDetails() {
        _bookingSummary.value = null
    }

    fun clearBookingForm() {
        _bookingForm.value = BookingFormData()
        _bookingErrors.value = BookingValidationErrors()
        _bookingSummary.value = null
    }

    fun updateContactName(value: String) {
        _contactForm.update { it.copy(name = value) }
        _contactErrors.update { it.copy(name = null) }
    }

    fun updateContactCountry(country: CountryOption) {
        _contactForm.update { it.copy(country = country) }
    }

    fun updateContactEmail(value: String) {
        _contactForm.update { it.copy(email = value) }
        _contactErrors.update { it.copy(email = null) }
    }

    fun updateContactMessage(value: String) {
        _contactForm.update { it.copy(message = value) }
        _contactErrors.update { it.copy(message = null) }
    }

    fun submitContactEnquiry(): String? {
        val form = _contactForm.value
        val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        val errors = ContactValidationErrors(
            name = if (form.name.trim().length < 2) "Please enter your name." else null,
            email = if (!emailRegex.matches(form.email.trim())) "Please enter a valid email." else null,
            message = if (form.message.trim().length < 5) "Please enter your enquiry message." else null
        )
        _contactErrors.value = errors
        if (errors.hasErrors) return null

        val formatted = buildString {
            appendLine("🙏 Jai Shri Ram — General / Worldwide Enquiry")
            appendLine()
            appendLine("Name: ${form.name.trim()}")
            appendLine("Country: ${form.country.name}")
            appendLine("Email: ${form.email.trim()}")
            appendLine()
            appendLine("Message:")
            append(form.message.trim())
        }
        _contactPreparedMessage.value = formatted
        return formatted
    }

    fun clearPreparedContactMessage() {
        _contactPreparedMessage.value = null
    }
}
