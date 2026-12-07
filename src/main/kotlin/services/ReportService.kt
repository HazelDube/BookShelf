package services

import models.Book

/**
 * Generates reports and statistics about the library.
 */

class ReportService(
    private val bookService: BookService,
    private val authorService: AuthorService,
) {
    fun totalBooks(): Int = bookService.numberOfBooks()

    fun totalAuthors(): Int = authorService.numberOfAuthors()

    fun completedBooks(): Int = bookService.filterByStatus("Completed").size

    fun unreadBooks(): Int = bookService.filterByStatus("To Read").size

    fun currentlyReading(): Int = bookService.filterByStatus("Reading").size

    fun totalPagesRead(): Int =
        bookService
            .filterByStatus("Completed")
            .sumOf { it.pageCount }

    fun completionPercentage(): Double {
        if (totalBooks() == 0) {
            return 0.0
        }

        return completedBooks().toDouble() / totalBooks() * 100
    }

    fun averageRating(): Double {
        val ratedBooks =
            bookService
                .listAllBooks()
                .filter { it.rating > 0 }

        if (ratedBooks.isEmpty()) {
            return 0.0
        }

        return ratedBooks.map { it.rating }.average()
    }

    fun topRatedBooks(): List<Book> =
        bookService
            .listAllBooks()
            .filter { it.rating > 0 }
            .sortedByDescending { it.rating }
            .take(5)

    fun booksByGenre(): Map<String, Int> =
        bookService
            .listAllBooks()
            .groupingBy { it.genre }
            .eachCount()
}
