package utils

object ValidateInput {

    val readingStatuses = setOf("To Read", "Reading", "Completed")

    fun isValidReadingStatus(status: String): Boolean {
        return readingStatuses.any {
            it.equals(status, ignoreCase = true)
        }
    }

    fun isValidRating(rating: Int): Boolean {
        return rating in 0..5
    }

    fun isValidPageCount(pages: Int): Boolean {
        return pages > 0
    }

    fun isValidYear(year: Int): Boolean {
        return year in 1..java.time.Year.now().value
    }
}