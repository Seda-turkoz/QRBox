package com.sedaturkoz.qrbox.viewmodel.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sedaturkoz.qrbox.data.repository.PersonRepository
import com.sedaturkoz.qrbox.viewmodel.PersonViewModel


class PersonViewModelFactory(
    private val repository: PersonRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PersonViewModel::class.java)) {
            return PersonViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}