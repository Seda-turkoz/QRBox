package com.sedaturkoz.qrbox.data.db
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class NoteDbHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(CREATE_NOTES_TABLE)
        db.execSQL(CREATE_PEOPLE_TABLE)
        db.execSQL(CREATE_SHARED_EVENTS_TABLE)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS notes")
        db.execSQL("DROP TABLE IF EXISTS people")
        db.execSQL("DROP TABLE IF EXISTS shared_events")
        onCreate(db)
    }

    companion object {
        private const val DATABASE_NAME = "qrbox.db"
        private const val DATABASE_VERSION = 1

        private const val CREATE_NOTES_TABLE = """
            CREATE TABLE IF NOT EXISTS notes (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT,
                content TEXT,
                date TEXT
            )
        """

        private const val CREATE_PEOPLE_TABLE = """
            CREATE TABLE IF NOT EXISTS people (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT
            )
        """

        private const val CREATE_SHARED_EVENTS_TABLE = """
            CREATE TABLE IF NOT EXISTS shared_events (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                note_id INTEGER,
                person_id INTEGER,
                timestamp TEXT,
                FOREIGN KEY (note_id) REFERENCES notes(id),
                FOREIGN KEY (person_id) REFERENCES people(id)
            )
        """
    }
}
