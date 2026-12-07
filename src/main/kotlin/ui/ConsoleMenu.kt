package ui

import models.Author
import models.Book
import models.LibraryData
import persistence.JSONSerializer
import services.AuthorService
import services.BookAuthorService
import services.BookService
import services.ReportService
import utils.UserInput
import utils.ValidateInput
import java.io.File

/**
 * Displays the application menus and handles user choices.
 */
class ConsoleMenu {
    private val books = BookService()
    private val authors = AuthorService()
    private val links = BookAuthorService(books, authors)
    private val reports = ReportService(books, authors)
    private val serializer = JSONSerializer(File("library.json"))

    fun run() {
        do {
            println(
                """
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
                """.trimIndent(),
            )

            val option = UserInput.readInt("Enter option: ")

            when (option) {
                1 -> bookMenu()
                2 -> authorMenu()
                3 -> relationshipMenu()
                4 -> searchMenu()
                5 -> showReports()
                6 -> favouritesMenu()
                7 -> recommendBook()
                8 -> saveLibrary()
                9 -> loadLibrary()
                0 -> println("Thank you for using BookShelf!")
                else -> println("Invalid menu option.")
            }
        } while (option != 0)
    }

    private fun bookMenu() {
        do {
            println(
                """
                ===== MANAGE BOOKS =====
                1. Add Book
                2. List Books
                3. Update Book
                4. Delete Book
                5. Update Reading Status
                6.Rate Book
                0. Back
                """.trimIndent(),
            )

            val option = UserInput.readInt("Enter option: ")

            when (option) {
                1 -> addBook()
                2 -> listBooks()
                3 -> updateBook()
                4 -> deleteBook()
                5 -> updateReadingStatus()
                6 -> rateBook()
                0 -> println("Returning to main menu.")
                else -> println("Invalid option.")
            }
        } while (option != 0)
    }

    private fun readBookDetails(): Book {
        val title = UserInput.readString("Title: ")
        val genre = UserInput.readString("Genre: ")
        var year = UserInput.readInt("Publication year: ")

        while (!ValidateInput.isValidYear(year)) {
            println("Invalid publication year.")
            year = UserInput.readInt("Publication year: ")
        }

        var pages = UserInput.readInt("Number of pages: ")

        while (!ValidateInput.isValidPageCount(pages)) {
            println("Page count must be greater than zero.")
            pages = UserInput.readInt("Number of pages: ")
        }

        return Book(
            title = title,
            genre = genre,
            publicationYear = year,
            pageCount = pages,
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
        displayBooks(books.listAllBooks())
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
            println(
                """
                ===== MANAGE AUTHORS =====
                1. Add Author
                2. List Authors
                3. Update Author
                4. Delete Author
                0. Back
                """.trimIndent(),
            )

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
            biography = biography,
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
            println(
                """
                ===== BOOK-AUTHOR LINKS =====
                1. Assign Author to Book
                2. Remove Author from Book
                3. View Authors of a Book
                4. View Books by an Author
                0. Back
                """.trimIndent(),
            )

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
            authors.numberOfAuthors() == 0
        ) {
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

    private fun searchMenu() {
        do {
            println(
                """
                ===== SEARCH AND FILTER =====
                1. Search Books by Title
                2. Search Authors by Name
                3. Filter Books by Genre
                4. Filter Books by Reading Status
                0. Back
                """.trimIndent(),
            )

            val option = UserInput.readInt("Enter option: ")

            when (option) {
                1 -> {
                    val title = UserInput.readString("Enter title: ")
                    displayBooks(books.searchByTitle(title))
                }

                2 -> {
                    val name = UserInput.readString("Enter name: ")
                    val result = authors.searchByName(name)

                    if (result.isEmpty()) {
                        println("No matching authors found.")
                    } else {
                        result.forEach {
                            println("${it.id}. ${it.name}")
                        }
                    }
                }

                3 -> {
                    val genre = UserInput.readString("Enter genre: ")
                    displayBooks(books.filterByGenre(genre))
                }

                4 -> {
                    println("To Read, Reading, Completed")
                    val status = UserInput.readString("Enter status: ")
                    displayBooks(books.filterByStatus(status))
                }

                0 -> println("Returning to main menu.")
                else -> println("Invalid option.")
            }
        } while (option != 0)
    }

    private fun displayBooks(result: List<Book>) {
        if (result.isEmpty()) {
            println("No books found.")
        } else {
            result.forEach {
                println("${it.id}. ${it.title} | ${it.genre} | ${it.readingStatus} | Rating: ${it.rating}/5")
            }
        }
    }

    private fun updateReadingStatus() {
        listBooks()
        val id = UserInput.readInt("Enter book ID: ")

        println("Available statuses: To Read, Reading, Completed")

        val status = UserInput.readString("Enter status: ")

        if (books.updateReadingStatus(id, status)) {
            println("Reading status updated successfully.")
        } else {
            println("Invalid book ID or reading status.")
        }
    }

    private fun rateBook() {
        listBooks()
        val id = UserInput.readInt("Enter book ID: ")
        val rating = UserInput.readInt("Enter rating (1-5, or 0 to remove): ")

        if (books.rateBook(id, rating)) {
            println("Rating updated successfully.")
        } else {
            println("Invalid book ID or rating.")
        }
    }

    private fun favouritesMenu() {
        do {
            println(
                """
                ===== FAVOURITE BOOKS =====
                1. View Favourites
                2. Add or Remove Favourite
                0. Back
                """.trimIndent(),
            )

            val option = UserInput.readInt("Enter option: ")

            when (option) {
                1 -> displayBooks(books.listFavourites())

                2 -> {
                    listBooks()
                    val id = UserInput.readInt("Enter book ID: ")

                    if (books.toggleFavourite(id)) {
                        println("Favourite status updated.")
                    } else {
                        println("Book not found.")
                    }
                }

                0 -> println("Returning to main menu.")
                else -> println("Invalid option.")
            }
        } while (option != 0)
    }

    private fun recommendBook() {
        val book = books.recommendBook()

        if (book == null) {
            println("No unread books available.")
        } else {
            println("===== YOUR NEXT READ =====")
            println("Recommended book: ${book.title}")
            println("Genre: ${book.genre}")
            println("Pages: ${book.pageCount}")
        }
    }

    private fun showReports() {
        println("===== LIBRARY STATISTICS =====")
        println("Total books: ${reports.totalBooks()}")
        println("Total authors: ${reports.totalAuthors()}")
        println("Completed books: ${reports.completedBooks()}")
        println("Currently reading: ${reports.currentlyReading()}")
        println("Unread books: ${reports.unreadBooks()}")
        println("Total pages read: ${reports.totalPagesRead()}")

        println("Completion: %.1f%%".format(reports.completionPercentage()))
        println("Average rating: %.1f/5".format(reports.averageRating()))

        println("\n===== BOOKS BY GENRE =====")

        reports.booksByGenre().forEach { (genre, count) ->
            println("$genre: $count")
        }

        println("\n===== TOP RATED BOOKS =====")
        displayBooks(reports.topRatedBooks())
    }

    private fun saveLibrary() {
        try {
            val data =
                LibraryData(
                    books = books.listAllBooks(),
                    authors = authors.listAllAuthors(),
                    links = links.listAllLinks(),
                )

            serializer.write(data)
            println("Library saved successfully.")
        } catch (e: Exception) {
            println("Unable to save library: ${e.message}")
        }
    }

    private fun loadLibrary() {
        try {
            val data = serializer.read(LibraryData::class.java)

            books.loadBooks(data.books)
            authors.loadAuthors(data.authors)
            links.loadLinks(data.links)

            println("Library loaded successfully.")
        } catch (e: Exception) {
            println("Unable to load library: ${e.message}")
        }
    }
}
