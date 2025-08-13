package sszj.s.notesapp.models

data class GetNotes(
    val data: List<Note>,
    val limit: Int,
    val page: Int
)
