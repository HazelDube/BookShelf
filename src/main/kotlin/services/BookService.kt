package services

import models.Book

class BookService {

  private val books = ArrayList<Book>()
  private var nextId = 1


  //add a new book to the library

    fun addBook(book: Book): Boolean {
        if (book.title.isBlank()) {
            return false
        }
        book.id = nextId++
        return books.add(book)
    }

    //return the total number of books
    fun numberOfBooks(): Int {
        return books.size
    }

    //list all books
    fun listAllBooks() : List<Book> {
        return books.toList()
    }

    //find a book using its ID
    fun findBook(id: Int): Book? {
        return books.find { it.id == id}
    }

    //Update an existing book
    fun updateBook(id: Int, updatedBook: Book): Boolean {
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
    //Delete a book using its ID
    fun deleteBook(id: Int): Boolean {
        val book = findBook(id) ?: return false
        return books.remove(book)

    }
}