package com.sedaturkoz.qrbox.viewmodel

import androidx.lifecycle.ViewModel
import com.sedaturkoz.qrbox.model.Note
import com.sedaturkoz.qrbox.data.repository.NoteRepository

class NoteViewModel(private val noteRepository: NoteRepository) : ViewModel() {

    fun addNote(note: Note): Long {
        return noteRepository.addNote(note)
    }

    fun deleteNoteById(id: Int):Int {
     return noteRepository.deleteNoteById(id)
    }

    fun getAllNotes(): List<Note> {
        return noteRepository.getAllNotes()
    }
    fun updateNote(note: Note) {
      return noteRepository.updateNote(note)
    }
}
