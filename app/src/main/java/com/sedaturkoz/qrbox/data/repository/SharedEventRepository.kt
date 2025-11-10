package com.sedaturkoz.qrbox.data.repository

import android.content.ContentValues
import com.sedaturkoz.qrbox.data.db.NoteDbHelper
import com.sedaturkoz.qrbox.model.SharedEvent

class SharedEventRepository(private val dbHelper: NoteDbHelper) {

    fun insertSharedEvent(event: SharedEvent): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("note_id", event.noteId)
            put("person_id", event.personId)
            put("timestamp", event.timestamp)
        }
        return db.insert("shared_events", null, values)
    }

    fun getAllSharedEvents(): List<SharedEvent> {
        val db = dbHelper.readableDatabase
        val cursor = db.query("shared_events", null, null, null, null, null, null)
        val events = mutableListOf<SharedEvent>()

        with(cursor) {
            while (moveToNext()) {
                val id = getInt(getColumnIndexOrThrow("id"))
                val noteId = getInt(getColumnIndexOrThrow("note_id"))
                val personId = getInt(getColumnIndexOrThrow("person_id"))
                val timestamp = getString(getColumnIndexOrThrow("timestamp"))
                events.add(SharedEvent(id, noteId, personId, timestamp))
            }
            close()
        }

        return events
    }

    fun deleteSharedEventById(id: Int): Int {
        val db = dbHelper.writableDatabase
        return db.delete("shared_events", "id=?", arrayOf(id.toString()))
    }

    fun getSharedEventsByNoteId(noteId: Int): List<SharedEvent> {
        val db = dbHelper.readableDatabase
        val sharedEvents = mutableListOf<SharedEvent>()

        val cursor = db.rawQuery(
            "SELECT * FROM shared_events WHERE note_id = ?",
            arrayOf(noteId.toString())
        )

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
                val personId = cursor.getInt(cursor.getColumnIndexOrThrow("person_id"))
                val date = cursor.getString(cursor.getColumnIndexOrThrow("timestamp"))

                sharedEvents.add(SharedEvent(id, noteId, personId, date))
            } while (cursor.moveToNext())
        }

        cursor.close()
        return sharedEvents
    }
}

