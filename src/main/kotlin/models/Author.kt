package models

/**
 * Stores information about an author.
 */

data class Author(
    var id: Int = 0,
    var name: String = "",
    var nationality: String = "",
    var birthYear: Int = 0,
    var biography: String = "",
)
