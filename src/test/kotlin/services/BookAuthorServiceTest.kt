package services

import models.Book
import models.Author
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertFalse

class BookAuthorServiceTest {

    private val books = BookService()
    private val authors = AuthorService()
    private val links = BookAuthorService(books, authors)

    @Test
    fun linkBookToAuthor() {
        books.addBook(Book(title = "The Hobbit"))
        authors.addAuthor(Author(name = "Tolkien"))

        assertTrue(links.addLink(1, 1))
    }

    @Test
    fun cannotAddDuplicateLink() {
        books.addBook(Book(title = "The Hobbit"))
        authors.addAuthor(Author(name = "Tolkien"))

        links.addLink(1, 1)

        assertFalse(links.addLink(1, 1))
    }

    @Test
    fun cannotLinkNonExistingBook() {
        authors.addAuthor(Author(name = "Tolkien"))

        assertFalse(links.addLink(99, 1))
    }

    @Test
    fun cannotLinkNonExistingAuthor() {
        books.addBook(Book(title = "The Hobbit"))

        assertFalse(links.addLink(1, 99))
    }

    @Test
    fun bookCanHaveMultipleAuthors() {
        books.addBook(Book(title = "Good Omens"))
        authors.addAuthor(Author(name = "Neil Gaiman"))
        authors.addAuthor(Author(name = "Terry Pratchett"))

        links.addLink(1, 1)
        links.addLink(1, 2)

        assertEquals(2, links.authorsForBook(1).size)
    }

    @Test
    fun authorCanHaveMultipleBooks() {
        books.addBook(Book(title = "The Hobbit"))
        books.addBook(Book(title = "The Lord of the Rings"))
        authors.addAuthor(Author(name = "Tolkien"))

        links.addLink(1, 1)
        links.addLink(2, 1)

        assertEquals(2, links.booksForAuthor(1).size)
    }

    @Test
    fun removeRelationship() {
        books.addBook(Book(title = "The Hobbit"))
        authors.addAuthor(Author(name = "Tolkien"))
        links.addLink(1, 1)

        assertTrue(links.removeLink(1, 1))
        assertEquals(0, links.authorsForBook(1).size)
    }

    }

