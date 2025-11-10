package com.sedaturkoz.qrbox


import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModelProvider
import com.sedaturkoz.qrbox.data.db.NoteDbHelper
import com.sedaturkoz.qrbox.data.repository.NoteRepository
import com.sedaturkoz.qrbox.data.repository.PersonRepository
import com.sedaturkoz.qrbox.data.repository.SharedEventRepository
import com.sedaturkoz.qrbox.model.Note
import com.sedaturkoz.qrbox.model.SharedEvent
import com.sedaturkoz.qrbox.model.Person
import com.sedaturkoz.qrbox.ui.MainScreen
import com.sedaturkoz.qrbox.ui.NoteEditScreen
import com.sedaturkoz.qrbox.ui.QRGeneratorScreen
import com.sedaturkoz.qrbox.ui.QRScannerScreen
import com.sedaturkoz.qrbox.viewmodel.*
import com.sedaturkoz.qrbox.viewmodel.factory.NoteViewModelFactory
import com.sedaturkoz.qrbox.viewmodel.factory.PersonViewModelFactory
import com.sedaturkoz.qrbox.viewmodel.factory.SharedEventViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dbHelper = NoteDbHelper(this)

        val noteRepository = NoteRepository(dbHelper)
        val personRepository = PersonRepository(dbHelper)
        val sharedEventRepository = SharedEventRepository(dbHelper)

        val noteViewModel = ViewModelProvider(this, NoteViewModelFactory(noteRepository))[NoteViewModel::class.java]
        val personViewModel = ViewModelProvider(this, PersonViewModelFactory(personRepository))[PersonViewModel::class.java]
        val sharedEventViewModel = ViewModelProvider(this, SharedEventViewModelFactory(sharedEventRepository))[SharedEventViewModel::class.java]

        setContent {
            var currentScreen by remember { mutableStateOf("main") }
            var selectedNote by remember { mutableStateOf<Note?>(null) }
            var editScreenNote by remember { mutableStateOf<Note?>(null) }
            var selectedNotePerson by remember { mutableStateOf<SharedEvent?>(null) }
            var sharedPeoplePairs by remember { mutableStateOf<List<Pair<Person, SharedEvent>>>(emptyList()) }

            when (currentScreen) {
                "main" -> MainScreen(
                    noteViewModel = noteViewModel,
                    selectedNote = selectedNote,
                    onNoteSelected = { selectedNote = it },
                    selectedNotePerson=selectedNotePerson,
                    onEditNote = { note ->
                        editScreenNote = note

                        val sharedEvents = sharedEventViewModel.getSharedEventsByNoteId(note.id)
                        val people = personViewModel.getAllPeople()

                        val result = sharedEvents.mapNotNull { event ->
                            val person = people.find { it.id == event.personId }
                            person?.let {
                                it to event  // == Pair(person, event)
                            }
                        }

                        sharedPeoplePairs = result
                        currentScreen = "edit"
                    }




                    ,onGoToQRGenerator = {
                        if (selectedNote != null) {
                            currentScreen = "qr"
                        } else {
                            Toast.makeText(this, "Please select a note", Toast.LENGTH_SHORT).show()
                        }
                    },
                    onGoToQRScanner = { currentScreen = "scanner" }
                )

                "qr" -> selectedNote?.let {
                    QRGeneratorScreen(
                        selectedNote = it,
                        onBackToMain = { currentScreen = "main" }
                    )
                }

                "scanner" -> QRScannerScreen(
                    onBack = { currentScreen = "main" }
                )






                "edit" -> editScreenNote?.let { noteToEdit ->
                    NoteEditScreen(
                        note = noteToEdit,
                       // selectedNotePerson = selectedNotePerson, // artık null olabilir
                        sharedPeoplePairs = sharedPeoplePairs,
                        onSave = { updatedNote ->
                            noteViewModel.updateNote(updatedNote)
                            selectedNote = null
                            editScreenNote = null
                            currentScreen = "main"
                        },
                        onBack = {
                            currentScreen = "main"
                        }
                    )
                }






            }
        }
    }
}
