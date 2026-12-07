package utils

import java.time.Year
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ValidateInputTest {
    @Test
    fun validReadingStatus() {
        assertTrue(ValidateInput.isValidReadingStatus("Reading"))
        assertTrue(ValidateInput.isValidReadingStatus("completed"))
    }

    @Test
    fun invalidReadingStatus() {
        assertFalse(ValidateInput.isValidReadingStatus("Unknown"))
    }

    @Test
    fun validRating() {
        assertTrue(ValidateInput.isValidRating(5))
        assertTrue(ValidateInput.isValidRating(0))
    }

    @Test
    fun invalidRating() {
        assertFalse(ValidateInput.isValidRating(6))
        assertFalse(ValidateInput.isValidRating(-1))
    }

    @Test
    fun validPageCount() {
        assertTrue(ValidateInput.isValidPageCount(200))
    }

    @Test
    fun invalidPageCount() {
        assertFalse(ValidateInput.isValidPageCount(-10))
        assertFalse(ValidateInput.isValidPageCount(0))
    }

    @Test
    fun validPublicationYear() {
        assertTrue(ValidateInput.isValidYear(2020))
    }

    @Test
    fun invalidPublicationYear() {
        assertFalse(ValidateInput.isValidYear(-1))
        assertFalse(ValidateInput.isValidYear(3000))
    }

    @Test
    fun allReadingStatusesAreValid() {
        assertTrue(ValidateInput.isValidReadingStatus("To Read"))
        assertTrue(ValidateInput.isValidReadingStatus("Reading"))
        assertTrue(ValidateInput.isValidReadingStatus("Completed"))
    }

    @Test
    fun blankReadingStatusIsInvalid() {
        assertFalse(ValidateInput.isValidReadingStatus(""))
        assertFalse(ValidateInput.isValidReadingStatus(" "))
    }

    @Test
    fun middleRatingsAreValid() {
        for (rating in 1..4) {
            assertTrue(ValidateInput.isValidRating(rating))
        }
    }

    @Test
    fun minimumPageCountIsValid() {
        assertTrue(ValidateInput.isValidPageCount(1))
    }

    @Test
    fun publicationYearBoundaries() {
        val currentYear = Year.now().value

        assertTrue(ValidateInput.isValidYear(1))
        assertTrue(ValidateInput.isValidYear(currentYear))
    }

    @Test
    fun invalidYearBoundaries() {
        val currentYear = Year.now().value

        assertFalse(ValidateInput.isValidYear(0))
        assertFalse(ValidateInput.isValidYear(currentYear + 1))
    }
}
