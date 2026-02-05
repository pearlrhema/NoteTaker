package notetaker

import notetaker.Note

/**
 * Stores all notes created in the application.
 * This list is mutable to allow adding, editing, and deleting notes.
 */
val notes: MutableList<Note> = mutableListOf()
