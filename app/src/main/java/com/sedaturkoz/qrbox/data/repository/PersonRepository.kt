package com.sedaturkoz.qrbox.data.repository

import android.content.ContentValues
import com.sedaturkoz.qrbox.data.db.NoteDbHelper
import com.sedaturkoz.qrbox.model.Person

class PersonRepository(private val dbHelper: NoteDbHelper) {

    fun insertPerson(person: Person): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("name", person.name)
        }
        return db.insert("people", null, values)
    }

    fun getAllPeople(): List<Person> {
        val db = dbHelper.readableDatabase
        val cursor = db.query("people", null, null, null, null, null, "name ASC")
        val people = mutableListOf<Person>()

        with(cursor) {
            while (moveToNext()) {
                val id = getInt(getColumnIndexOrThrow("id"))
                val name = getString(getColumnIndexOrThrow("name"))
                people.add(Person(id, name))
            }
            close()
        }

        return people
    }

    fun deletePersonById(id: Int): Int {
        val db = dbHelper.writableDatabase
        return db.delete("people", "id=?", arrayOf(id.toString()))
    }
}
