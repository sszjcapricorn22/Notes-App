package sszj.s.notesapp.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import sszj.s.notesapp.models.Note
import sszj.s.notesapp.repository.NotesRepository
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(
    private val repository: NotesRepository
) : ViewModel() {

    val notes: StateFlow<List<Note>> get() = repository.notes

    init {
        fetchNotes()
    }

    fun fetchNotes() = viewModelScope.launch {
        repository.refreshNotes()
    }
    fun addNote(title: String, content: String) =
        viewModelScope.launch {
            repository.addNote(title, content)
            fetchNotes()
        }

    fun updateNote(id: Int, title: String, content: String) =
        viewModelScope.launch {
            repository.updateNote(id, title, content)
            fetchNotes()
        }

    fun deleteNote(id: Int) = viewModelScope.launch {
        repository.deleteNote(id)
        fetchNotes()
    }
}
