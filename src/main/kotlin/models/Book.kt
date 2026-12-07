package models

/**
 * Stores information about a book in the library.
 */
data class Book(
    var id: Int = 0,
    var title: String = "",
    var genre: String = "",
    var publicationYear: Int = 0,
    var pageCount: Int = 0,
    var readingStatus: String = "To Read",
    var rating: Int = 0,
    var isFavourite: Boolean = false,
)
