package services

import models.Book
import kotlin.test.Test
import kotlin.test.assertEquals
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
        val service = BookService ()

        assertEquals(0, service.numberOfBooks())


    }

    @Test
    fun cannotAddBookWithEmptyTitle() {
        val service = BookService()
        val book = Book(title = "")

        assertEquals(false, service.addBook(book))
        assertEquals(0, service.numberOfBooks())
    }
}