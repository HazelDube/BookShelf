package services

import models.Author
import models.Book
import models.BookAuthor

/**
 * Manages relationships between books and authors.
 */

class BookAuthorService(
    private val bookService: BookService,
    private val authorService: AuthorService,
) {
    private val links = ArrayList<BookAuthor>()

    // Link a book to an author
    fun addLink(
        bookId: Int,
        authorId: Int,
    ): Boolean {
        if (bookService.findBook(bookId) == null) {
            return false
        }

        if (authorService.findAuthor(authorId) == null) {
            return false
        }

        val link = BookAuthor(bookId, authorId)

        if (links.contains(link)) {
            return false
        }

        return links.add(link)
    }

    // Remove a relationship
    fun removeLink(
        bookId: Int,
        authorId: Int,
    ): Boolean = links.remove(BookAuthor(bookId, authorId))

    // List all relationships
    fun listAllLinks(): List<BookAuthor> = links.toList()

    // Find all authors of a book
    fun authorsForBook(bookId: Int): List<Author> =
        links
            .filter { it.bookId == bookId }
            .mapNotNull { authorService.findAuthor(it.authorId) }

    // Find all books by an author
    fun booksForAuthor(authorId: Int): List<Book> =
        links
            .filter { it.authorId == authorId }
            .mapNotNull { bookService.findBook(it.bookId) }

    // Remove links belonging to a deleted book
    fun removeLinksForBook(bookId: Int) {
        links.removeAll { it.bookId == bookId }
    }

    // Remove links belonging to a deleted author
    fun removeLinksForAuthor(authorId: Int) {
        links.removeAll { it.authorId == authorId }
    }

    fun loadLinks(savedLinks: List<BookAuthor>) {
        links.clear()

        savedLinks.forEach {
            addLink(it.bookId, it.authorId)
        }
    }
}
