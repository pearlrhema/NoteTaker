package notetaker

/**
 * Displays the main menu options for the Note Taker application.
 */
fun showMenu() {
    // Print application header
    println("\n=== Note Taker App ===")

    // Display available user actions
    println("1. Create Note")
    println("2. View All Notes")
    println("3. Edit Note")
    println("4. Delete Note")
    println("5. View Notes by Category")
    println("6. Save & Exit")

    // Prompt the user to select an option
    print("Select an option: ")
}

/**
 * Displays the details of a single note in a readable format.
 *
 * @param note The note object to be printed
 */
fun printNote(note: Note) {
    // Print note details
    println("\nID: ${note.id}")
    println("Title: ${note.title}")
    println("Content: ${note.content}")
    println("Category: ${note.category}")
    println("Created: ${note.createdAt}")

    // Separator for visual clarity
    println("-------------------------")
}
