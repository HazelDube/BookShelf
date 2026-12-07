package models

/**
 * Links books and authors using their IDs.
 */

data class BookAuthor(
    var bookId: Int = 0,
    var authorId: Int = 0,
)
