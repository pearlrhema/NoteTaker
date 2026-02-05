package notetaker

/**
 * Represents a single note in the Note Taker application.
 *
 * @property id Unique identifier for the note
 * @property title Title of the note
 * @property content Main text/content of the note
 * @property category Category used to organize notes
 * @property createdAt Timestamp indicating when the note was created
 */
data class Note(
    val id: Int,            // Unique ID for identifying the note
    var title: String,      // Note title (editable)
    var content: String,    // Note content/body (editable)
    var category: String,   // Note category (editable)
    val createdAt: String   // Creation date and time (read-only)
)
