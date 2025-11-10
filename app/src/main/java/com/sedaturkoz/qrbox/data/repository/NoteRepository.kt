package com.sedaturkoz.qrbox.data.repository

import android.content.ContentValues
import android.database.Cursor
import com.sedaturkoz.qrbox.data.db.NoteDbHelper
import com.sedaturkoz.qrbox.model.Note


class NoteRepository(private val dbHelper: NoteDbHelper) {

    fun addNote(note: Note): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("title", note.title)
            put("content", note.content)
            put("date", note.date)
        }
        return db.insert("notes", null, values)
    }

    fun getAllNotes(): List<Note> {
        val db = dbHelper.readableDatabase
        val cursor: Cursor = db.rawQuery("SELECT * FROM notes", null)
        val notes = mutableListOf<Note>()

        while (cursor.moveToNext()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
            val title = cursor.getString(cursor.getColumnIndexOrThrow("title"))
            val content = cursor.getString(cursor.getColumnIndexOrThrow("content"))
            val date = cursor.getString(cursor.getColumnIndexOrThrow("date"))
            notes.add(Note(id, title, content, date))

        }

        cursor.close()
        return notes
    }

    fun deleteNoteById(id: Int): Int {
        val db = dbHelper.writableDatabase
        return db.delete("notes", "id=?", arrayOf(id.toString()))
    }

    fun updateNote(note: Note) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("title", note.title)
            put("content", note.content)
            put("date", note.date)
        }
        db.update("notes", values, "id = ?", arrayOf(note.id.toString()))
        db.close()
    }

}
