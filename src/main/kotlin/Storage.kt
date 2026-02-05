package notetaker

import java.io.File

// Name of the file used to store notes persistently
const val FILE_NAME = "notes.txt"

/**
 * Saves all notes in memory to a text file.
 * Each note is written on a new line using a pipe (|) as a delimiter.
 */
fun saveNotesToFile() {
    // Create a File object pointing to the application's working directory
    val file = File(System.getProperty("user.dir"), FILE_NAME)

    // Create the file if it does not already exist
    if (!file.exists()) {
        file.createNewFile()
        println("$FILE_NAME did not exist. Created new file at ${file.absolutePath}")
    }

    // Write each note to the file
    file.bufferedWriter().use { out ->
        notes.forEach {
            // Store note fields in a structured, delimited format
            out.write("${it.id}|${it.title}|${it.content}|${it.category}|${it.createdAt}\n")
        }
    }

    // Confirm successful save operation
    println("Notes saved to $FILE_NAME at ${file.absolutePath}")
}

/**
 * Loads notes from the text file into memory.
 * Each line is parsed and converted back into a Note object.
 */
fun loadNotesFromFile() {
    // Create a File object pointing to the application's working directory
    val file = File(System.getProperty("user.dir"), FILE_NAME)

    // Create an empty file if it does not exist and exit early
    if (!file.exists()) {
        file.createNewFile()
        println("$FILE_NAME did not exist. Created new empty file at ${file.absolutePath}")
        return
    }

    // Read each line from the file
    file.forEachLine { line ->
        // Split the line into components using the pipe delimiter
        val parts = line.split("|")

        // Ensure the line contains all required note fields
        if (parts.size == 5) {
            // Reconstruct the note and add it to the notes list
            notes.add(
                Note(
                    parts[0].toInt(),
                    parts[1],
                    parts[2],
                    parts[3],
                    parts[4]
                )
            )
        }
    }
}
