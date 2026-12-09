package com.example

import com.example.config.OwnerConfig
import com.example.data.BookingFormData
import com.example.data.BookingValidator
import com.example.data.InternationalDirectory
import com.example.data.ServiceCategoryId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BookingAndConfigUnitTest {

    @Test
    fun `empty booking form fails required validations`() {
        val form = BookingFormData(whatsappNumber = "")
        val errors = BookingValidator.validate(form)

        assertTrue(errors.hasErrors)
        assertNotNull(errors.customerName)
        assertNotNull(errors.emailAddress)
        assertNotNull(errors.whatsappNumber)
        assertNotNull(errors.purposeOfJaap)
        assertNotNull(errors.preferredDate)
    }

    @Test
    fun `valid booking form passes validation and generates summary`() {
        val form = BookingFormData(
            customerName = "Aarav Sharma",
            selectedCountry = InternationalDirectory.countries.first(),
            emailAddress = "aarav@example.com",
            whatsappNumber = "+91 9876543210",
            bookingFor = ServiceCategoryId.PARENTS,
            purposeOfJaap = "Health and peace for parents",
            preferredDate = "15 Dec 2026",
            specialPrayer = "Jai Shri Ram"
        )
        val errors = BookingValidator.validate(form)
        assertFalse(errors.hasErrors)

        val summary = BookingValidator.formatBookingMessage(form)
        assertTrue(summary.contains("Aarav Sharma"))
        assertTrue(summary.contains("Jaap for Parents"))
        assertTrue(summary.contains("subject to owner confirmation"))
    }

    @Test
    fun `all seven service categories are defined and social links match`() {
        assertEquals(7, ServiceCategoryId.entries.size)
        assertEquals("https://www.youtube.com/@RamRam1080Times", OwnerConfig.YOUTUBE_URL)
        assertEquals("https://www.instagram.com/ramram1080times/", OwnerConfig.INSTAGRAM_URL)
        assertEquals(1080, OwnerConfig.JAAP_TARGET)
    }
}
