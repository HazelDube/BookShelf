package utils

/**
 * Handles input entered by the user.
 */
object UserInput {
    fun readString(prompt: String): String {
        print(prompt)
        return readlnOrNull()?.trim() ?: ""
    }

    fun readInt(prompt: String): Int {
        while (true) {
            print(prompt)
            val input = readlnOrNull() ?: return 0
            val number = input.toIntOrNull()

            if (number != null) {
                return number
            }

            println("Invalid input. Please enter a number.")
        }
    }
}
