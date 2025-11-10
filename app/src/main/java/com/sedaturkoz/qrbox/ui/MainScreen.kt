package com.sedaturkoz.qrbox.ui

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sedaturkoz.qrbox.viewmodel.NoteViewModel
import com.sedaturkoz.qrbox.model.Note
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.foundation.combinedClickable
import androidx.compose.ui.platform.LocalContext
import android.content.Intent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.material.icons.filled.Share
import com.sedaturkoz.qrbox.model.SharedEvent

fun getCurrentDate(): String {
    val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    return formatter.format(Date())
}


@Composable
fun MainScreen(noteViewModel: NoteViewModel,
               selectedNote: Note?,
               selectedNotePerson:SharedEvent?,
               onNoteSelected: (Note?) -> Unit,
               onEditNote: (Note) -> Unit,
               onGoToQRGenerator: () -> Unit,
               onGoToQRScanner: () -> Unit) {



    var notes by remember { mutableStateOf(emptyList<Note>()) }

    var titleText by remember { mutableStateOf("") }

    val context = LocalContext.current


    var noteText by remember { mutableStateOf("") }

    var showDeleteDialog by remember { mutableStateOf(false) }
    var noteToDelete by remember { mutableStateOf<Note?>(null) }



    LaunchedEffect(Unit) {
        val newNotes = noteViewModel.getAllNotes()
        notes = newNotes

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        OutlinedTextField(
            value = titleText,
            onValueChange = { titleText = it },
            label = { Text("Enter note title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = noteText,
            onValueChange = { noteText = it },
            label = { Text("Write your note") },
            modifier = Modifier.fillMaxWidth()
        )


        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (noteText.isNotBlank()) {
                    val newNote = Note(
                        id = 0, // Otomatik atanacak
                        title = titleText, // boşsa yine “Untitled” olsun
                        content = noteText,
                        date = getCurrentDate()
                    )
                    noteViewModel.addNote(newNote)
                    noteText = ""
                    notes = noteViewModel.getAllNotes()
                    titleText= ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Note")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Saved Notes:", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(8.dp))

        notes.forEach { note ->
            @OptIn(ExperimentalFoundationApi::class)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .combinedClickable(
                        onClick = {
                            onNoteSelected(note)
                            onEditNote(note)

                        },
                        onLongClick = {
                            onNoteSelected(if (selectedNote == note) null else note)

                        }
                    )
                    .background(if (selectedNote == note) Color.LightGray else Color.Transparent),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("• ${note.title}")
                IconButton(onClick = {
                    noteToDelete = note
                    showDeleteDialog = true
                }) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete note",
                        tint = Color.Red
                    )
                }
            }
        }
        Button(
            onClick = onGoToQRGenerator,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text("Go to QR Generator")
        }
        Button(
            onClick = onGoToQRScanner,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text("Go to QR Scanner")
        }

        IconButton(
            onClick = {
                if (selectedNote == null) {
                    Toast.makeText(context, "Select a note please", Toast.LENGTH_SHORT).show()
                } else {
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_SUBJECT, selectedNote!!.title)
                        putExtra(Intent.EXTRA_TEXT, "${selectedNote!!.title}\n\n${selectedNote!!.content}")
                    }
                    context.startActivity(Intent.createChooser(shareIntent, "Share via:"))
                }
            },
            modifier = Modifier
                .padding(top = 16.dp)
                .size(56.dp)
                .align(Alignment.CenterHorizontally)
        ) {
            Icon(
                imageVector = Icons.Default.Share,
                contentDescription = "Share",
                tint = Color.Black
            )
        }



        if (showDeleteDialog && noteToDelete != null) {
            AlertDialog(
                onDismissRequest = { showDeleteDialog = false },
                title = { Text("Confirm Delete") },
                text = { Text("Are you sure you want to delete this note?") },
                confirmButton = {
                    TextButton(onClick = {
                        noteViewModel.deleteNoteById(noteToDelete!!.id)
                        notes = noteViewModel.getAllNotes()
                        showDeleteDialog = false
                        noteToDelete = null
                    }) {
                        Text("Yes")
                    }
                },
                dismissButton = {
                    TextButton(onClick = {
                        showDeleteDialog = false
                        noteToDelete = null
                    }) {
                        Text("Cancel")
                    }
                }
            )
        }

    }

}


