package models

data class Book(
    var id:Int = 0,
    var title: String = "",
    var genre: String = "",
    var publicationYear: String = "",
    var pageCount: Int = 0,
    var readingStatus: String = " To Read",
    var rating: Int = 0,
    var isFavourite: Boolean = false
)