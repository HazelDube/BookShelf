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
}