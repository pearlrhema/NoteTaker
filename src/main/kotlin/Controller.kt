package notetaker

import java.time.LocalDateTime

/**
 * Creates a new note by collecting user input,
 * generating a unique ID and timestamp,
 * and adding the note to the notes list.
 */
fun createNote() {
    // Prompt user for required note details (cannot be empty)
    val title = readNonEmptyInput("Enter title: ", "Title cannot be empty.")
    val content = readNonEmptyInput("Enter content: ", "Content cannot be empty.")
    val category = readNonEmptyInput("Enter category: ", "Category cannot be empty.")

    // Generate a unique ID based on the highest existing ID
    val id = if (notes.isEmpty()) 1 else notes.maxOf { it.id } + 1

    // Capture the current date and time as a timestamp
    val timestamp = LocalDateTime.now().toString()

    // Add the new note to the notes collection
    notes.add(Note(id, title, content, category, timestamp))
    println("Note created successfully.")
}

/**
 * Displays all saved notes.
 * If no notes exist, a message is shown instead.
 */
fun displayNotes() {
    // Check if there are any notes to display
    if (notes.isEmpty()) {
        println("No notes available.")
        return
    }

    // Print each note using a helper function
    notes.forEach { printNote(it) }
}

/**
 * Allows the user to edit an existing note.
 * Users may leave fields blank to keep current values.
 */
fun editNote() {
    // Prevent editing when there are no notes
    if (notes.isEmpty()) {
        println("No notes to edit.")
        return
    }

    // Display all notes so the user can choose one
    displayNotes()
    print("Enter note ID to edit: ")
    val id = readIntInput()

    // Find the note with the matching ID
    val note = notes.find { it.id == id }
    if (note == null) {
        println("Note not found.")
        return
    }

    // Update title if the user enters a non-blank value
    print("New title (leave blank to keep): ")
    readLine()?.takeIf { it.isNotBlank() }?.let { note.title = it }

    // Update content if the user enters a non-blank value
    print("New content (leave blank to keep): ")
    readLine()?.takeIf { it.isNotBlank() }?.let { note.content = it }

    // Update category if the user enters a non-blank value
    print("New category (leave blank to keep): ")
    readLine()?.takeIf { it.isNotBlank() }?.let { note.category = it }

    println("Note updated.")
}

/**
 * Deletes a selected note after user confirmation.
 */
fun deleteNote() {
    // Prevent deletion when there are no notes
    if (notes.isEmpty()) {
        println("No notes to delete.")
        return
    }

    // Display notes so the user can choose which one to delete
    displayNotes()
    print("Enter note ID to delete: ")
    val id = readIntInput()

    // Find the note with the matching ID
    val note = notes.find { it.id == id }
    if (note == null) {
        println("Note not found.")
        return
    }

    // Ask for confirmation before deleting
    print("Confirm delete (y/n): ")
    when (readLine()?.lowercase()) {
        "y" -> {
            notes.remove(note)
            println("Note deleted.")
        }
        else -> println("Delete cancelled.")
    }
}

/**
 * Displays notes that belong to a specific category.
 * Category matching is case-insensitive.
 */
fun viewNotesByCategory() {
    // Prompt user for the category to search
    val category = readNonEmptyInput("Enter category: ", "Category cannot be empty.")

    // Filter notes that match the given category
    val filtered = notes.filter { it.category.equals(category, true) }

    // Handle case where no matching notes are found
    if (filtered.isEmpty()) {
        println("No notes found.")
        return
    }

    // Display all matching notes
    filtered.forEach { printNote(it) }
}
