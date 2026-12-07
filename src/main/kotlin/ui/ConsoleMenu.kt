package ui

import models.Book
import services.BookService
import services.AuthorService
import services.BookAuthorService
import utils.UserInput
import models.Author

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
                2 -> authorMenu()
                3 -> relationshipMenu()
                in 4..9 -> println("Feature coming soon.")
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
    private fun authorMenu() {
        do {
            println("""
            ===== MANAGE AUTHORS =====
            1. Add Author
            2. List Authors
            3. Update Author
            4. Delete Author
            0. Back
        """.trimIndent())

            val option = UserInput.readInt("Enter option: ")

            when (option) {
                1 -> addAuthor()
                2 -> listAuthors()
                3 -> updateAuthor()
                4 -> deleteAuthor()
                0 -> println("Returning to main menu.")
                else -> println("Invalid option.")
            }
        } while (option != 0)
    }

    private fun readAuthorDetails(): Author {
        val name = UserInput.readString("Author name: ")
        val nationality = UserInput.readString("Nationality: ")
        val birthYear = UserInput.readInt("Birth year (0 if unknown): ")
        val biography = UserInput.readString("Biography: ")

        return Author(
            name = name,
            nationality = nationality,
            birthYear = birthYear,
            biography = biography
        )
    }

    private fun addAuthor() {
        if (authors.addAuthor(readAuthorDetails())) {
            println("Author added successfully.")
        } else {
            println("Unable to add author.")
        }
    }

    private fun listAuthors() {
        if (authors.numberOfAuthors() == 0) {
            println("No authors in your library.")
        } else {
            authors.listAllAuthors().forEach {
                println("${it.id}. ${it.name} | ${it.nationality}")
            }
        }
    }

    private fun updateAuthor() {
        listAuthors()
        val id = UserInput.readInt("Enter author ID: ")

        if (authors.findAuthor(id) == null) {
            println("Author not found.")
            return
        }

        if (authors.updateAuthor(id, readAuthorDetails())) {
            println("Author updated successfully.")
        } else {
            println("Unable to update author.")
        }
    }

    private fun deleteAuthor() {
        listAuthors()
        val id = UserInput.readInt("Enter author ID: ")

        if (authors.findAuthor(id) == null) {
            println("Author not found.")
            return
        }

        val confirm = UserInput.readString("Delete this author? (yes/no): ")

        if (confirm.equals("yes", ignoreCase = true)) {
            if (authors.deleteAuthor(id)) {
                links.removeLinksForAuthor(id)
                println("Author deleted successfully.")
            }
        } else {
            println("Deletion cancelled.")
        }
    }

    private fun relationshipMenu() {
        do {
            println("""
            ===== BOOK-AUTHOR LINKS =====
            1. Assign Author to Book
            2. Remove Author from Book
            3. View Authors of a Book
            4. View Books by an Author
            0. Back
        """.trimIndent())

            val option = UserInput.readInt("Enter option: ")

            when (option) {
                1 -> assignAuthor()
                2 -> removeAuthorLink()
                3 -> viewAuthorsForBook()
                4 -> viewBooksForAuthor()
                0 -> println("Returning to main menu.")
                else -> println("Invalid option.")
            }
        } while (option != 0)
    }

    private fun assignAuthor() {
        if (books.numberOfBooks() == 0 ||
            authors.numberOfAuthors() == 0) {
            println("Add a book and an author first.")
            return
        }

        listBooks()
        val bookId = UserInput.readInt("Enter book ID: ")

        listAuthors()
        val authorId = UserInput.readInt("Enter author ID: ")

        if (links.addLink(bookId, authorId)) {
            println("Author assigned successfully.")
        } else {
            println("Invalid IDs or relationship already exists.")
        }
    }

    private fun removeAuthorLink() {
        listBooks()
        val bookId = UserInput.readInt("Enter book ID: ")

        listAuthors()
        val authorId = UserInput.readInt("Enter author ID: ")

        if (links.removeLink(bookId, authorId)) {
            println("Relationship removed successfully.")
        } else {
            println("Relationship not found.")
        }
    }

    private fun viewAuthorsForBook() {
        listBooks()
        val bookId = UserInput.readInt("Enter book ID: ")

        if (books.findBook(bookId) == null) {
            println("Book not found.")
            return
        }

        val result = links.authorsForBook(bookId)

        if (result.isEmpty()) {
            println("No authors assigned to this book.")
        } else {
            result.forEach {
                println("${it.id}. ${it.name}")
            }
        }
    }

    private fun viewBooksForAuthor() {
        listAuthors()
        val authorId = UserInput.readInt("Enter author ID: ")

        if (authors.findAuthor(authorId) == null) {
            println("Author not found.")
            return
        }

        val result = links.booksForAuthor(authorId)

        if (result.isEmpty()) {
            println("No books assigned to this author.")
        } else {
            result.forEach {
                println("${it.id}. ${it.title}")
            }
        }
    }
}