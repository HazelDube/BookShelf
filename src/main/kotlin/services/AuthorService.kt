package services

import models.Author

/**
 * Manages author information in the library.
 */

class AuthorService {
    private val authors = ArrayList<Author>()
    private var nextId = 1

    // Add a new author
    fun addAuthor(author: Author): Boolean {
        if (author.name.isBlank()) {
            return false
        }

        author.id = nextId++
        return authors.add(author)
    }

    // Return the number of authors
    fun numberOfAuthors(): Int = authors.size

    // List all authors
    fun listAllAuthors(): List<Author> = authors.toList()

    // Find an author by ID
    fun findAuthor(id: Int): Author? = authors.find { it.id == id }

    // Update an existing author
    fun updateAuthor(
        id: Int,
        updatedAuthor: Author,
    ): Boolean {
        val author = findAuthor(id) ?: return false

        if (updatedAuthor.name.isBlank()) {
            return false
        }

        author.name = updatedAuthor.name
        author.nationality = updatedAuthor.nationality
        author.birthYear = updatedAuthor.birthYear
        author.biography = updatedAuthor.biography

        return true
    }

    // Delete an author
    fun deleteAuthor(id: Int): Boolean {
        val author = findAuthor(id) ?: return false
        return authors.remove(author)
    }

    // Search authors by name
    fun searchByName(name: String): List<Author> =
        authors.filter {
            it.name.contains(name, ignoreCase = true)
        }

    fun loadAuthors(savedAuthors: List<Author>) {
        authors.clear()
        authors.addAll(savedAuthors)

        nextId = (authors.maxOfOrNull { it.id } ?: 0) + 1
    }
}
