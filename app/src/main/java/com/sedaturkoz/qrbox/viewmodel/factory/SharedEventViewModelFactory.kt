package com.sedaturkoz.qrbox.viewmodel.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sedaturkoz.qrbox.data.repository.SharedEventRepository
import com.sedaturkoz.qrbox.viewmodel.SharedEventViewModel

class SharedEventViewModelFactory(
    private val repository: SharedEventRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SharedEventViewModel::class.java)) {
            return SharedEventViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
