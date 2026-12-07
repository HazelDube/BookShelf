package services

import models.Author
import models.Book
import kotlin.test.Test
import kotlin.test.assertEquals

class ReportServiceTest {
    private val books = BookService()
    private val authors = AuthorService()
    private val reports = ReportService(books, authors)

    @Test
    fun countTotalBooks() {
        books.addBook(Book(title = "The Hobbit"))

        assertEquals(1, reports.totalBooks())
    }

    @Test
    fun countTotalAuthors() {
        authors.addAuthor(Author(name = "Tolkien"))

        assertEquals(1, reports.totalAuthors())
    }

    @Test
    fun countCompletedBooks() {
        books.addBook(
            Book(
                title = "The Hobbit",
                readingStatus = "Completed",
            ),
        )

        assertEquals(1, reports.completedBooks())
    }

    @Test
    fun calculatePagesRead() {
        books.addBook(
            Book(
                title = "The Hobbit",
                pageCount = 310,
                readingStatus = "Completed",
            ),
        )

        assertEquals(310, reports.totalPagesRead())
    }

    @Test
    fun calculateCompletionPercentage() {
        books.addBook(
            Book(
                title = "The Hobbit",
                readingStatus = "Completed",
            ),
        )

        books.addBook(Book(title = "1984"))

        assertEquals(50.0, reports.completionPercentage())
    }

    @Test
    fun emptyLibraryCompletionPercentage() {
        assertEquals(0.0, reports.completionPercentage())
    }

    @Test
    fun calculateAverageRating() {
        books.addBook(Book(title = "Book One", rating = 5))
        books.addBook(Book(title = "Book Two", rating = 3))

        assertEquals(4.0, reports.averageRating())
    }

    @Test
    fun emptyLibraryAverageRating() {
        assertEquals(0.0, reports.averageRating())
    }
}
