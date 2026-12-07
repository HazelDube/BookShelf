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
}
