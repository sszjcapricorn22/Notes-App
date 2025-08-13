package sszj.s.notesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.hilt.navigation.compose.hiltViewModel
import dagger.hilt.android.AndroidEntryPoint
import sszj.s.notesapp.screens.*
import sszj.s.notesapp.viewModels.NotesViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val vm: NotesViewModel = hiltViewModel()
            val notes by vm.notes.collectAsState()

            var showDialog by remember { mutableStateOf(false) }
            var editId by remember { mutableStateOf<Int?>(null) }
            var title by remember { mutableStateOf("") }
            var content by remember { mutableStateOf("") }

            fun resetForm() {
                editId = null
                title = ""
                content = ""
            }

            Scaffold(
                floatingActionButton = {
                    FloatingActionButton(onClick = {
                        resetForm()
                        showDialog = true
                    }) {
                        Icon(Icons.Default.Add, contentDescription = "Add")
                    }
                }
            ) { padding ->
                Box(modifier = Modifier.padding(padding)) {
                    NotesScreen(
                        notes = notes,
                        onEdit = { note ->
                            editId = note.id
                            title = note.title
                            content = note.content
                            showDialog = true
                        },
                        onDelete = { id -> vm.deleteNote(id) }
                    )
                }
            }

            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    title = { Text(if (editId == null) "Add Note" else "Edit Note") },
                    text = {
                        Column {
                            OutlinedTextField(
                                value = title,
                                onValueChange = { title = it },
                                label = { Text("Title") }
                            )
                            Spacer(Modifier.height(8.dp))
                            OutlinedTextField(
                                value = content,
                                onValueChange = { content = it },
                                label = { Text("Content") }
                            )
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = {
                            if (title.isNotBlank() && content.isNotBlank()) {
                                if (editId == null) vm.addNote(title, content)
                                else vm.updateNote(editId!!, title, content)
                            }
                            showDialog = false
                        }) { Text("Save") }
                    },
                    dismissButton = {
                        TextButton(onClick = { showDialog = false }) { Text("Cancel") }
                    }
                )
            }
        }
    }
}
