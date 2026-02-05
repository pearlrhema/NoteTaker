/**
 * Prompts the user for input and ensures the value is not empty.
 * Continues prompting until a valid, non-empty string is entered.
 *
 * @param prompt The message shown to the user when requesting input
 * @param error The message displayed when the input is invalid
 * @return A non-empty string entered by the user
 */
fun readNonEmptyInput(prompt: String, error: String): String {
    // Loop until valid input is provided
    while (true) {
        // Display the input prompt
        print(prompt)

        // Read and trim user input
        val input = readLine()?.trim()

        // Return input if it is not null or empty
        if (!input.isNullOrEmpty()) return input

        // Display error message for invalid input
        println(error)
    }
}

/**
 * Reads an integer value from the user.
 * Continues prompting until a valid integer is entered.
 *
 * @return A valid integer provided by the user
 */
fun readIntInput(): Int {
    // Loop until a valid integer is entered
    while (true) {
        // Attempt to convert user input to an integer
        val input = readLine()?.toIntOrNull()

        // Return the integer if conversion is successful
        if (input != null) return input as Int

        // Prompt user to enter a valid number
        print("Enter a valid number: ")
    }
}
