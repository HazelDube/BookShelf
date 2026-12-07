package models

/**
 * Stores library data for saving and loading.
 */
data class LibraryData(
    var books: List<Book> = emptyList(),
    var authors: List<Author> = emptyList(),
    var links: List<BookAuthor> = emptyList(),
)
