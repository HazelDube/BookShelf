package services

import models.Book
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class BookServiceTest {
    @Test
    fun addBookSuccessfully() {
        val service = BookService()
        val book = Book(title = "The Hobbit")

        assertTrue { service.addBook(book) }
        assertEquals(1, service.numberOfBooks())
    }

    @Test
    fun newLibraryIsEmpty() {
        val service = BookService()

        assertEquals(0, service.numberOfBooks())
    }

    @Test
    fun cannotAddBookWithEmptyTitle() {
        val service = BookService()
        val book = Book(title = "")

        assertEquals(false, service.addBook(book))
        assertEquals(0, service.numberOfBooks())
    }

    @Test
    fun listAllBooksSuccesfully() {
        val service = BookService()

        service.addBook(Book(title = "The Hobbit"))
        service.addBook(Book(title = "Harry Potter"))

        assertEquals(2, service.listAllBooks().size)
    }

    @Test
    fun findBookById() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit"))
        assertEquals("The Hobbit", service.findBook(1)?.title)
    }

    @Test
    fun cannotFindNonExistingBook() {
        val service = BookService()

        assertNull(service.findBook(99))
    }

    @Test
    fun updateBookSuccesfully() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit"))

        assertTrue(service.updateBook(1, Book(title = "The Great Gatsby")))
        assertEquals("The Great Gatsby", service.findBook(1)?.title)
    }

    @Test
    fun deleteBookSuccessfully() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit"))

        assertTrue(service.deleteBook(1))
        assertEquals(0, service.numberOfBooks())
    }

    @Test
    fun cannotDeleteNonExistingBook() {
        val service = BookService()

        assertFalse(service.deleteBook(99))
    }

    @Test
    fun searchBookByTitle() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit"))
        service.addBook(Book(title = "Harry Potter"))

        assertEquals(1, service.searchByTitle("hobbit").size)
        assertTrue(service.searchByTitle("Unknown").isEmpty())
    }

    @Test
    fun filterBooksByGenre() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit", genre = "Fantasy"))
        service.addBook(Book(title = "Dracula", genre = "Horror"))

        assertEquals(1, service.filterByGenre("Fantasy").size)
        assertTrue(service.filterByGenre("Romance").isEmpty())
    }

    @Test
    fun filterBooksByReadingStatus() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit", readingStatus = "Completed"))
        service.addBook(Book(title = "Dracula", readingStatus = "To Read"))

        assertEquals(1, service.filterByStatus("Completed").size)
        assertEquals(1, service.filterByStatus("To Read").size)
    }

    @Test
    fun cannotUpdateMissingBook() {
        val service = BookService()

        assertFalse(service.updateBook(99, Book(title = "New Book")))
    }

    @Test
    fun cannotUpdateBookWithBlankTitle() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit"))

        assertFalse(service.updateBook(1, Book(title = "")))
        assertEquals("The Hobbit", service.findBook(1)?.title)
    }

    @Test
    fun updateReadingStatusSuccessfully() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit"))

        assertTrue(service.updateReadingStatus(1, "Completed"))
        assertEquals("Completed", service.findBook(1)?.readingStatus)
    }

    @Test
    fun rejectInvalidReadingStatus() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit"))

        assertFalse(service.updateReadingStatus(1, "Invalid"))
        assertFalse(service.updateReadingStatus(99, "Completed"))
    }

    @Test
    fun rateBookSuccessfully() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit"))

        assertTrue(service.rateBook(1, 5))
        assertEquals(5, service.findBook(1)?.rating)
    }

    @Test
    fun rejectInvalidRating() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit"))

        assertFalse(service.rateBook(1, 6))
        assertFalse(service.rateBook(1, -1))
        assertFalse(service.rateBook(99, 5))
    }

    @Test
    fun addAndRemoveFavourite() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit"))

        assertTrue(service.toggleFavourite(1))
        assertEquals(1, service.listFavourites().size)

        assertTrue(service.toggleFavourite(1))
        assertTrue(service.listFavourites().isEmpty())
    }

    @Test
    fun cannotFavouriteMissingBook() {
        val service = BookService()

        assertFalse(service.toggleFavourite(99))
    }

    @Test
    fun recommendUnreadBook() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit", readingStatus = "To Read"))
        service.addBook(Book(title = "Dracula", readingStatus = "Completed"))

        assertEquals("The Hobbit", service.recommendBook()?.title)
    }

    @Test
    fun noRecommendationWhenAllBooksAreRead() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit", readingStatus = "Completed"))

        assertNull(service.recommendBook())
    }

    @Test
    fun restoreBookIdsAfterLoading() {
        val service = BookService()
        service.loadBooks(listOf(Book(id = 10, title = "The Hobbit")))

        service.addBook(Book(title = "Dracula"))

        assertEquals(2, service.numberOfBooks())
        assertEquals("Dracula", service.findBook(11)?.title)
    }

    @Test
    fun loadingEmptyListClearsBooks() {
        val service = BookService()
        service.addBook(Book(title = "The Hobbit"))

        service.loadBooks(emptyList())

        assertEquals(0, service.numberOfBooks())
    }
}
