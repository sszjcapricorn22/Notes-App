package sszj.s.notesapp.models

data class Note(
    val content: String,
    val created_at: String,
    val deleted: Int,
    val id: Int,
    val last_modified: String,
    val title: String,
    val updated_at: String,
    val version: Int
)

