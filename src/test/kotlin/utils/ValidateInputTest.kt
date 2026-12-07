package utils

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
}
