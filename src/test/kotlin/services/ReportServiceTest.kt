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

    @Test
    fun countUnreadBooks() {
        books.addBook(Book(title = "The Hobbit", readingStatus = "To Read"))
        books.addBook(Book(title = "Dracula", readingStatus = "Completed"))

        assertEquals(1, reports.unreadBooks())
    }

    @Test
    fun countCurrentlyReadingBooks() {
        books.addBook(Book(title = "The Hobbit", readingStatus = "Reading"))
        books.addBook(Book(title = "Dracula", readingStatus = "Completed"))

        assertEquals(1, reports.currentlyReading())
    }

    @Test
    fun countBooksByGenre() {
        books.addBook(Book(title = "The Hobbit", genre = "Fantasy"))
        books.addBook(Book(title = "Harry Potter", genre = "Fantasy"))
        books.addBook(Book(title = "Dracula", genre = "Horror"))

        assertEquals(2, reports.booksByGenre()["Fantasy"])
        assertEquals(1, reports.booksByGenre()["Horror"])
    }

    @Test
    fun displayTopRatedBooks() {
        books.addBook(Book(title = "Book One", rating = 3))
        books.addBook(Book(title = "Book Two", rating = 5))
        books.addBook(Book(title = "Book Three", rating = 4))

        assertEquals(
            listOf("Book Two", "Book Three", "Book One"),
            reports.topRatedBooks().map { it.title },
        )
    }

    @Test
    fun averageRatingIgnoresUnratedBooks() {
        books.addBook(Book(title = "Book One", rating = 5))
        books.addBook(Book(title = "Book Two", rating = 3))
        books.addBook(Book(title = "Book Three", rating = 0))

        assertEquals(4.0, reports.averageRating())
    }

    @Test
    fun onlyCompletedBooksCountTowardsPagesRead() {
        books.addBook(
            Book(title = "The Hobbit", pageCount = 310, readingStatus = "Completed"),
        )
        books.addBook(
            Book(title = "Dracula", pageCount = 200, readingStatus = "Reading"),
        )

        assertEquals(310, reports.totalPagesRead())
    }

    @Test
    fun emptyLibraryReports() {
        assertEquals(0, reports.totalBooks())
        assertEquals(0, reports.totalAuthors())
        assertEquals(0, reports.unreadBooks())
        assertEquals(0, reports.completedBooks())
        assertEquals(0, reports.currentlyReading())
        assertEquals(0, reports.totalPagesRead())
        assertEquals(0, reports.topRatedBooks().size)
        assertEquals(0, reports.booksByGenre().size)
    }
}
