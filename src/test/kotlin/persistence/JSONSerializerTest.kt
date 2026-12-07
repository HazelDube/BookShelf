package persistence

import models.Author
import models.Book
import models.BookAuthor
import models.LibraryData
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFails
import kotlin.test.assertTrue

class JSONSerializerTest {
    @Test
    fun saveAndLoadLibrary() {
        val file = File.createTempFile("library", ".json")

        try {
            val serializer = JSONSerializer(file)

            val data =
                LibraryData(
                    books = listOf(Book(id = 1, title = "The Hobbit")),
                    authors = listOf(Author(id = 1, name = "Tolkien")),
                    links = listOf(BookAuthor(1, 1)),
                )

            serializer.write(data)

            val loaded = serializer.read(LibraryData::class.java)

            assertEquals(data, loaded)
        } finally {
            file.delete()
        }
    }

    @Test
    fun saveAndLoadEmptyLibrary() {
        val file = File.createTempFile("library", ".json")

        try {
            val serializer = JSONSerializer(file)

            serializer.write(LibraryData())

            val loaded = serializer.read(LibraryData::class.java)

            assertTrue(loaded.books.isEmpty())
            assertTrue(loaded.authors.isEmpty())
            assertTrue(loaded.links.isEmpty())
        } finally {
            file.delete()
        }
    }

    @Test
    fun loadingInvalidJsonThrowsException() {
        val file = File.createTempFile("library", ".json")

        try {
            file.writeText("Invalid JSON")

            val serializer = JSONSerializer(file)

            assertFails {
                serializer.read(LibraryData::class.java)
            }
        } finally {
            file.delete()
        }
    }
}
