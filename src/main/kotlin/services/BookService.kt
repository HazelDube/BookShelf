package services

import models.Book
import utils.ValidateInput

/**
 * Manages books, including adding, updating, deleting,
 * searching and filtering books.
 */

class BookService {
    private val books = ArrayList<Book>()
    private var nextId = 1

    // add a new book to the library

    fun addBook(book: Book): Boolean {
        if (book.title.isBlank()) {
            return false
        }
        book.id = nextId++
        return books.add(book)
    }

    // return the total number of books
    fun numberOfBooks(): Int = books.size

    // list all books
    fun listAllBooks(): List<Book> = books.toList()

    // find a book using its ID
    fun findBook(id: Int): Book? = books.find { it.id == id }

    // Update an existing book
    fun updateBook(
        id: Int,
        updatedBook: Book,
    ): Boolean {
        val book = findBook(id) ?: return false

        if (updatedBook.title.isBlank()) {
            return false
        }

        book.title = updatedBook.title
        book.genre = updatedBook.genre
        book.publicationYear = updatedBook.publicationYear
        book.pageCount = updatedBook.pageCount
        book.readingStatus = updatedBook.readingStatus
        book.rating = updatedBook.rating
        book.isFavourite = updatedBook.isFavourite

        return true
    }

    // Delete a book using its ID
    fun deleteBook(id: Int): Boolean {
        val book = findBook(id) ?: return false
        return books.remove(book)
    }

    // Search for books by title
    fun searchByTitle(title: String): List<Book> =
        books.filter {
            it.title.contains(title, ignoreCase = true)
        }

    // Filter books by genre
    fun filterByGenre(genre: String): List<Book> =
        books.filter {
            it.genre.equals(genre, ignoreCase = true)
        }

    // Filter books by reading status
    fun filterByStatus(status: String): List<Book> =
        books.filter {
            it.readingStatus.equals(status, ignoreCase = true)
        }

    // Update reading status
    fun updateReadingStatus(
        id: Int,
        status: String,
    ): Boolean {
        val book = findBook(id) ?: return false

        if (!ValidateInput.isValidReadingStatus(status)) {
            return false
        }

        book.readingStatus =
            ValidateInput.readingStatuses.first {
                it.equals(status, ignoreCase = true)
            }

        return true
    }

    // Rate a book
    fun rateBook(
        id: Int,
        rating: Int,
    ): Boolean {
        val book = findBook(id) ?: return false

        if (!ValidateInput.isValidRating(rating)) {
            return false
        }

        book.rating = rating
        return true
    }

    // Add or remove a favourite
    fun toggleFavourite(id: Int): Boolean {
        val book = findBook(id) ?: return false

        book.isFavourite = !book.isFavourite
        return true
    }

    // List favourite books
    fun listFavourites(): List<Book> = books.filter { it.isFavourite }

    // Recommend an unread book
    fun recommendBook(): Book? = filterByStatus("To Read").randomOrNull()

    fun loadBooks(savedBooks: List<Book>) {
        books.clear()
        books.addAll(savedBooks)

        nextId = (books.maxOfOrNull { it.id } ?: 0) + 1
    }
}
