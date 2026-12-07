package services

import models.Author
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class AuthorServiceTest {
    @Test
    fun addAuthorSuccessfully() {
        val service = AuthorService()
        val author = Author(name = "Stephen King")

        assertTrue(service.addAuthor(author))
        assertEquals(1, service.numberOfAuthors())
    }

    @Test
    fun cannotAddAuthorWithEmptyName() {
        val service = AuthorService()

        assertFalse(service.addAuthor(Author(name = "")))
    }

    @Test
    fun newAuthorListIsEmpty() {
        val service = AuthorService()

        assertEquals(0, service.numberOfAuthors())
    }

    @Test
    fun listAllAuthorsSuccessfullly() {
        val service = AuthorService()
        service.addAuthor(Author(name = "Stephen king"))
        service.addAuthor(Author(name = "J.R.R. Tolkien"))
        assertEquals(2, service.listAllAuthors().size)
    }

    @Test
    fun findAuthorById() {
        val service = AuthorService()
        service.addAuthor(Author(name = "Stephen King"))
        assertEquals("Stephen King", service.findAuthor(1)?.name)
    }

    @Test
    fun cannotFindNonExistentAuthor() {
        val service = AuthorService()
        assertNull(service.findAuthor(99))
    }

    @Test
    fun updateAuthorSuccesfully() {
        val service = AuthorService()
        service.addAuthor(Author(name = "Stephen King"))
        assertTrue(service.updateAuthor(1, Author(name = "George Orwell")))
        assertEquals("George Orwell", service.findAuthor(1)?.name)
    }

    @Test
    fun deleteAuthorSuccessfully() {
        val service = AuthorService()
        service.addAuthor(Author(name = "Stephen King"))

        assertTrue(service.deleteAuthor(1))
        assertEquals(0, service.numberOfAuthors())
    }

    @Test
    fun cannotDeleteNonExistingAuthor() {
        val service = AuthorService()
        assertFalse(service.deleteAuthor(99))
    }

    @Test
    fun searchAuthorByName() {
        val service = AuthorService()
        service.addAuthor(Author(name = "Stephen King"))
        service.addAuthor(Author(name = "George Orwell"))

        assertEquals(1, service.searchByName("king").size)
        assertEquals("Stephen King", service.searchByName("king").first().name)
    }

    @Test
    fun searchAuthorWithNoResults() {
        val service = AuthorService()
        service.addAuthor(Author(name = "Stephen King"))

        assertTrue(service.searchByName("Unknown").isEmpty())
    }

    @Test
    fun cannotUpdateMissingAuthor() {
        val service = AuthorService()

        assertFalse(service.updateAuthor(99, Author(name = "George Orwell")))
    }

    @Test
    fun cannotUpdateAuthorWithBlankName() {
        val service = AuthorService()
        service.addAuthor(Author(name = "Stephen King"))

        assertFalse(service.updateAuthor(1, Author(name = "")))
        assertEquals("Stephen King", service.findAuthor(1)?.name)
    }

    @Test
    fun restoreAuthorIdsAfterLoading() {
        val service = AuthorService()
        service.loadAuthors(listOf(Author(id = 10, name = "Stephen King")))

        service.addAuthor(Author(name = "George Orwell"))

        assertEquals(2, service.numberOfAuthors())
        assertEquals("George Orwell", service.findAuthor(11)?.name)
    }

    @Test
    fun loadingEmptyListClearsAuthors() {
        val service = AuthorService()
        service.addAuthor(Author(name = "Stephen King"))

        service.loadAuthors(emptyList())

        assertEquals(0, service.numberOfAuthors())
    }
}
