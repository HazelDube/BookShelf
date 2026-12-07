import models.Book
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class BookTest {
    @Test
    fun defaultReadingStatusIsToRead() {
        val book = Book()

        assertEquals("To Read", book.readingStatus)
    }

    @Test
    fun defaultRatingIsZero() {
        val book = Book()
        assertEquals(0, book.rating)
    }

    @Test
    fun bookIsNotFavouriteByDefault() {
        val book = Book()

        assertFalse(book.isFavourite)
    }

    @Test
    fun bookStoresCorrectTitle() {
        val book = Book(title = "The Hobbit")

        assertEquals("The Hobbit", book.title)
    }
}
