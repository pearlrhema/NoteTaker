// Validate user input, print out error message
package notetaker

fun readNonEmptyInput(prompt: String, error: String): String {
    while (true) {
        print(prompt)
        val input = readLine()?.trim()
        if (!input.isNullOrEmpty()) return input
        println(error)
    }
}

fun readIntInput(): Int {
    while (true) {
        val input = readLine()?.toIntOrNull()
        if (input != null) return input
        print("Enter a valid number: ")
    }
}
