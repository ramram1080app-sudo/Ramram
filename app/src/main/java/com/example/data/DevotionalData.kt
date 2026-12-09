package com.example.data

import com.example.config.OwnerConfig

enum class ServiceCategoryId(
    val title: String,
    val subtitle: String,
    val description: String,
    val defaultPurpose: String
) {
    YOURSELF(
        title = "Ram Naam Jaap for Yourself",
        subtitle = "Personal Sankalp & Inner Peace",
        description = "Our team chants 1080 sacred Ram Naam Jaap on your behalf for clarity, strength, gratitude, and spiritual upliftment.",
        defaultPurpose = "Personal peace, spiritual strength & blessings"
    ),
    PARENTS(
        title = "Jaap for Parents",
        subtitle = "Honouring Mother & Father",
        description = "Dedicate 1080 Ram Naam Jaap to pray for the health, serenity, longevity, and well-being of your parents.",
        defaultPurpose = "Health, peace & longevity of parents"
    ),
    FAMILY(
        title = "Jaap for Family Members",
        subtitle = "Harmony & Protection at Home",
        description = "Sacred collective chanting performed on behalf of your entire household for unity, harmony, and gentle grace.",
        defaultPurpose = "Family harmony, protection & well-being"
    ),
    LOVED_ONES(
        title = "Jaap for Loved Ones",
        subtitle = "Care Across Any Distance",
        description = "Send spiritual blessings to a friend, relative, or loved one going through milestones, recovery, or life transitions.",
        defaultPurpose = "Comfort, recovery & blessings for a loved one"
    ),
    BIRTHDAY_ANNIVERSARY(
        title = "Birthday & Anniversary Devotional Offerings",
        subtitle = "Sacred Milestone Blessings",
        description = "Celebrate birthdays, wedding anniversaries, or auspicious family dates with 1080 Ram Naam Jaap offered in gratitude.",
        defaultPurpose = "Birthday / Anniversary gratitude & blessings"
    ),
    BUSINESS_ORGANISATION(
        title = "Jaap for Businesses & Organisations",
        subtitle = "Ethical Growth & Auspicious Beginnings",
        description = "Dedicated 1080 Ram Naam Jaap for new ventures, workplace harmony, ethical prosperity, and organisational gratitude.",
        defaultPurpose = "Auspicious growth & harmony for business/organisation"
    ),
    SPECIAL_OFFERING(
        title = "Special Devotional Offerings",
        subtitle = "Custom Sankalp & Occasions",
        description = "Tailored 1080 Ram Naam Jaap offerings for specific festivals, housewarmings, remembrance prayers, or personal vows.",
        defaultPurpose = "Special devotional sankalp"
    )
}

data class CountryOption(
    val name: String,
    val dialCode: String,
    val region: String
)

object InternationalDirectory {
    val countries: List<CountryOption> = listOf(
        CountryOption("India", "+91", "South Asia"),
        CountryOption("United States", "+1", "North America"),
        CountryOption("United Kingdom", "+44", "Europe"),
        CountryOption("Canada", "+1", "North America"),
        CountryOption("Australia", "+61", "Oceania"),
        CountryOption("United Arab Emirates", "+971", "Middle East"),
        CountryOption("Singapore", "+65", "Southeast Asia"),
        CountryOption("New Zealand", "+64", "Oceania"),
        CountryOption("Germany", "+49", "Europe"),
        CountryOption("France", "+33", "Europe"),
        CountryOption("Netherlands", "+31", "Europe"),
        CountryOption("Switzerland", "+41", "Europe"),
        CountryOption("Ireland", "+353", "Europe"),
        CountryOption("Italy", "+39", "Europe"),
        CountryOption("Spain", "+34", "Europe"),
        CountryOption("Japan", "+81", "East Asia"),
        CountryOption("Malaysia", "+60", "Southeast Asia"),
        CountryOption("Indonesia", "+62", "Southeast Asia"),
        CountryOption("Thailand", "+66", "Southeast Asia"),
        CountryOption("Nepal", "+977", "South Asia"),
        CountryOption("Sri Lanka", "+94", "South Asia"),
        CountryOption("Mauritius", "+230", "Africa"),
        CountryOption("South Africa", "+27", "Africa"),
        CountryOption("Kenya", "+254", "Africa"),
        CountryOption("Fiji", "+679", "Oceania"),
        CountryOption("Trinidad & Tobago", "+1-868", "Caribbean"),
        CountryOption("Guyana", "+592", "South America"),
        CountryOption("Suriname", "+597", "South America"),
        CountryOption("Saudi Arabia", "+966", "Middle East"),
        CountryOption("Qatar", "+974", "Middle East"),
        CountryOption("Oman", "+968", "Middle East"),
        CountryOption("Kuwait", "+965", "Middle East"),
        CountryOption("Bahrain", "+973", "Middle East"),
        CountryOption("Brazil", "+55", "South America"),
        CountryOption("Mexico", "+52", "North America"),
        CountryOption("Sweden", "+46", "Europe"),
        CountryOption("Norway", "+47", "Europe"),
        CountryOption("Denmark", "+45", "Europe"),
        CountryOption("Poland", "+48", "Europe"),
        CountryOption("South Korea", "+82", "East Asia"),
        CountryOption("Hong Kong", "+852", "East Asia"),
        CountryOption("Philippines", "+63", "Southeast Asia"),
        CountryOption("Other Country", "+", "Worldwide")
    )

    val regionalReachHighlights: List<Pair<String, String>> = listOf(
        "South & Southeast Asia" to "Welcoming devotees from India, Nepal, Sri Lanka, Singapore, Malaysia, and across Asia.",
        "North America & Caribbean" to "Accessible enquiries from the USA, Canada, Trinidad & Tobago, and diaspora families.",
        "Europe & United Kingdom" to "Direct digital WhatsApp and email enquiries across the UK, Germany, France, and Europe.",
        "Middle East, Africa & Oceania" to "Open to devotees in the UAE, Oman, Mauritius, South Africa, Australia, New Zealand, and Fiji."
    )
}

data class BookingFormData(
    val customerName: String = "",
    val selectedCountry: CountryOption = InternationalDirectory.countries.first(),
    val emailAddress: String = "",
    val whatsappNumber: String = "+91 ",
    val bookingFor: ServiceCategoryId = ServiceCategoryId.YOURSELF,
    val purposeOfJaap: String = "",
    val preferredDate: String = "",
    val specialPrayer: String = ""
)

data class BookingValidationErrors(
    val customerName: String? = null,
    val emailAddress: String? = null,
    val whatsappNumber: String? = null,
    val purposeOfJaap: String? = null,
    val preferredDate: String? = null
) {
    val hasErrors: Boolean
        get() = customerName != null ||
            emailAddress != null ||
            whatsappNumber != null ||
            purposeOfJaap != null ||
            preferredDate != null
}

object BookingValidator {
    private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun validate(form: BookingFormData): BookingValidationErrors {
        val trimmedName = form.customerName.trim()
        val trimmedEmail = form.emailAddress.trim()
        val digitsOnlyPhone = form.whatsappNumber.filter { it.isDigit() }
        val trimmedPurpose = form.purposeOfJaap.trim()
        val trimmedDate = form.preferredDate.trim()

        return BookingValidationErrors(
            customerName = when {
                trimmedName.isEmpty() -> "Please enter your name."
                trimmedName.length < 2 -> "Name must be at least 2 characters."
                else -> null
            },
            emailAddress = when {
                trimmedEmail.isEmpty() -> "Please enter your email address."
                !EMAIL_REGEX.matches(trimmedEmail) -> "Please enter a valid email address."
                else -> null
            },
            whatsappNumber = when {
                form.whatsappNumber.trim().isEmpty() -> "Please enter your WhatsApp number with country code."
                digitsOnlyPhone.length < 7 -> "Please enter a valid WhatsApp number including country code."
                else -> null
            },
            purposeOfJaap = when {
                trimmedPurpose.isEmpty() -> "Please mention the purpose or sankalp for the Jaap."
                trimmedPurpose.length < 3 -> "Please provide a brief purpose (at least 3 characters)."
                else -> null
            },
            preferredDate = when {
                trimmedDate.isEmpty() -> "Please choose a preferred date."
                else -> null
            }
        )
    }

    fun formatBookingMessage(form: BookingFormData): String = buildString {
        appendLine("🙏 *Jai Shri Ram — ${OwnerConfig.BRAND_NAME} Booking Enquiry*")
        appendLine()
        appendLine("*Service Requested:* ${OwnerConfig.MAIN_PACKAGE_NAME} (Paid Service — Performed on Behalf)")
        appendLine("*Price Status:* ${OwnerConfig.SERVICE_PRICE_LABEL}")
        appendLine()
        appendLine("*Devotee Details:*")
        appendLine("• Name: ${form.customerName.trim()}")
        appendLine("• Country: ${form.selectedCountry.name}")
        appendLine("• Email: ${form.emailAddress.trim()}")
        appendLine("• WhatsApp: ${form.whatsappNumber.trim()}")
        appendLine()
        appendLine("*Offering Details:*")
        appendLine("• Booking For: ${form.bookingFor.title}")
        appendLine("• Purpose of Jaap: ${form.purposeOfJaap.trim()}")
        appendLine("• Preferred Date: ${form.preferredDate.trim()}")
        if (form.specialPrayer.isNotBlank()) {
            appendLine("• Special Prayer / Message: ${form.specialPrayer.trim()}")
        }
        appendLine()
        append("Note: Booking enquiry is subject to owner confirmation and direct payment arrangement.")
    }
}
