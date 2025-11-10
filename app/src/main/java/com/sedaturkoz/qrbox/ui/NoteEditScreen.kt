package com.sedaturkoz.qrbox.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sedaturkoz.qrbox.model.Note
import com.sedaturkoz.qrbox.model.Person
import com.sedaturkoz.qrbox.model.SharedEvent

@Composable

fun NoteEditScreen(
    note: Note,
    sharedPeoplePairs: List<Pair<Person, SharedEvent>>,
    onSave: (Note) -> Unit,
    onBack: () -> Unit
)
{
    var updatedTitle by remember { mutableStateOf(note.title) }
    var updatedContent by remember { mutableStateOf(note.content) }



    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Edit Note  -- ${note.title}", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = updatedTitle,
            onValueChange = { updatedTitle = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = updatedContent,
            onValueChange = { updatedContent = it },
            label = { Text("Content") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val editedNote = note.copy(
                    title = updatedTitle,
                    content = updatedContent
                )
                onSave(editedNote)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Changes")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Main")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Shared With:", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        sharedPeoplePairs.forEach { (person, event) ->
            Text("${person.name} (${event.noteId}) on ${event.timestamp}")
            Spacer(modifier = Modifier.height(4.dp))
        }



    }
}
