package notetaker

/**
 * Entry point of the Note Taker application.
 * Loads saved notes, displays the menu,
 * and processes user actions until exit.
 */
fun main() {
    // Load existing notes from file at startup
    loadNotesFromFile()

    // Controls the main application loop
    var running = true
    while (running) {
        // Display menu options to the user
        showMenu()

        // Read and process the user's menu selection
        when (readLine()?.trim()) {
            "1" -> createNote()              // Create a new note
            "2" -> displayNotes()            // Display all notes
            "3" -> editNote()                // Edit an existing note
            "4" -> deleteNote()              // Delete a note
            "5" -> viewNotesByCategory()     // View notes filtered by category
            "6" -> {
                // Save notes before exiting the application
                saveNotesToFile()
                println("Notes saved. Exiting application...")
                running = false
            }
            // Handle invalid menu selections
            else -> println("Invalid option. Choose between 1 and 6.")
        }
    }
}
