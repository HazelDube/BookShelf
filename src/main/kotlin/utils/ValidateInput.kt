package utils

import java.time.Year

/**
 * Checks whether user input is valid.
 */

object ValidateInput {
    val readingStatuses = setOf("To Read", "Reading", "Completed")

    fun isValidReadingStatus(status: String): Boolean =
        readingStatuses.any {
            it.equals(status, ignoreCase = true)
        }

    fun isValidRating(rating: Int): Boolean = rating in 0..5

    fun isValidPageCount(pages: Int): Boolean = pages > 0

    fun isValidYear(year: Int): Boolean {
        val currentYear = Year.now().value
        return year in 1..currentYear
    }
}
