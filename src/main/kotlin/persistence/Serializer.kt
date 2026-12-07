package persistence

/**
 * Defines the functions used to save and load data.
 */
interface Serializer {
    fun write(obj: Any?)

    fun <T> read(classType: Class<T>): T
}
