
package com.sedaturkoz.qrbox.viewmodel

import androidx.lifecycle.ViewModel
import com.sedaturkoz.qrbox.data.repository.SharedEventRepository
import com.sedaturkoz.qrbox.model.SharedEvent



class SharedEventViewModel(private val repository: SharedEventRepository) : ViewModel() {

    fun getSharedEventsByNoteId(noteId: Int): List<SharedEvent> {
        return repository.getSharedEventsByNoteId(noteId)
    }
}
