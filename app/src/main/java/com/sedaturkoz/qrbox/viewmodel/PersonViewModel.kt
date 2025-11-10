package com.sedaturkoz.qrbox.viewmodel

import androidx.lifecycle.ViewModel
import com.sedaturkoz.qrbox.data.repository.PersonRepository
import com.sedaturkoz.qrbox.model.Person


class PersonViewModel(private val repository: PersonRepository) : ViewModel() {


    fun insertPerson(person: Person): Long {
        return repository.insertPerson(person)
    }

    fun getAllPeople(): List<Person> {
        return repository.getAllPeople()
    }

    fun deletePerson(id: Int): Int {
        return repository.deletePersonById(id)
    }
}
