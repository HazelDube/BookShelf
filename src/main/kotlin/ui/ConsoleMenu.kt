package ui

import models.Book
import services.BookService
import services.AuthorService
import services.BookAuthorService
import utils.UserInput

class ConsoleMenu {

    private val books = BookService()
    private val authors = AuthorService()
    private val links = BookAuthorService(books, authors)

    fun run() {
        do {
            println("""
                ==============================
                         BOOKSHELF
                   Personal Library Manager
                ==============================
                1. Manage Books
                2. Manage Authors
                3. Manage Book-Author Links
                4. Search and Filter
                5. Reports and Statistics
                6. Favourites
                7. Recommend a Book
                8. Save Library
                9. Load Library
                0. Exit
                ==============================
            """.trimIndent())

            val option = UserInput.readInt("Enter option: ")

            when (option) {
                1 -> bookMenu()
                in 2..9 -> println("Feature coming soon.")
                0 -> println("Thank you for using BookShelf!")
                else -> println("Invalid menu option.")
            }
        } while (option != 0)
    }

    private fun bookMenu() {
        do {
            println("""
                ===== MANAGE BOOKS =====
                1. Add Book
                2. List Books
                3. Update Book
                4. Delete Book
                0. Back
            """.trimIndent())

            val option = UserInput.readInt("Enter option: ")

            when (option) {
                1 -> addBook()
                2 -> listBooks()
                3 -> updateBook()
                4 -> deleteBook()
                0 -> println("Returning to main menu.")
                else -> println("Invalid option.")
            }
        } while (option != 0)
    }

    private fun readBookDetails(): Book {
        val title = UserInput.readString("Title: ")
        val genre = UserInput.readString("Genre: ")
        val year = UserInput.readInt("Publication year: ")
        val pages = UserInput.readInt("Number of pages: ")

        return Book(
            title = title,
            genre = genre,
            publicationYear = year,
            pageCount = pages
        )
    }

    private fun addBook() {
        if (books.addBook(readBookDetails())) {
            println("Book added successfully.")
        } else {
            println("Unable to add book.")
        }
    }

    private fun listBooks() {
        if (books.numberOfBooks() == 0) {
            println("No books in your library.")
        } else {
            books.listAllBooks().forEach {
                println("${it.id}. ${it.title} | ${it.genre} | ${it.readingStatus}")
            }
        }
    }

    private fun updateBook() {
        listBooks()
        val id = UserInput.readInt("Enter book ID: ")
        val existing = books.findBook(id)

        if (existing == null) {
            println("Book not found.")
            return
        }

        val updated = readBookDetails()
        updated.readingStatus = existing.readingStatus
        updated.rating = existing.rating
        updated.isFavourite = existing.isFavourite

        if (books.updateBook(id, updated)) {
            println("Book updated successfully.")
        } else {
            println("Unable to update book.")
        }
    }

    private fun deleteBook() {
        listBooks()
        val id = UserInput.readInt("Enter book ID: ")

        if (books.findBook(id) == null) {
            println("Book not found.")
            return
        }

        val confirm = UserInput.readString("Delete this book? (yes/no): ")

        if (confirm.equals("yes", ignoreCase = true)) {
            if (books.deleteBook(id)) {
                links.removeLinksForBook(id)
                println("Book deleted successfully.")
            }
        } else {
            println("Deletion cancelled.")
        }
    }
}