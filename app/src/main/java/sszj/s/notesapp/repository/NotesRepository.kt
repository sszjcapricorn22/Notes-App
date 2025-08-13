package sszj.s.notesapp.repository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import sszj.s.notesapp.api.NotesApi
import sszj.s.notesapp.models.Note
import javax.inject.Inject

class NotesRepository @Inject constructor(
    private val notesApi: NotesApi
) {
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> get() = _notes

    suspend fun refreshNotes() {
        val res = notesApi.getNotes()
        if (res.isSuccessful && res.body() != null) {
            _notes.emit(res.body()!!.data)
        }
    }

    suspend fun addNote(title: String, content: String) {
        notesApi.createNote(title, content)
        refreshNotes()
    }

    suspend fun updateNote(id: Int, title: String, content: String) {
        notesApi.updateNote(id, title, content)
        refreshNotes()
    }

    suspend fun deleteNote(id: Int) {
        notesApi.deleteNote(id)
        refreshNotes()
    }
}
