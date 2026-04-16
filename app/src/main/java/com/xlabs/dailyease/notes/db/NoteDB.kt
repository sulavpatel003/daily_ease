package com.xlabs.dailyease.notes.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.xlabs.dailyease.notes.Note


@Database(entities = [Note::class], version = 1)
@TypeConverters(Converters::class)
abstract class NoteDB : RoomDatabase() {
    abstract fun noteDao(): NoteDao1

    companion object {
        const val NAME = "Note_DB"
    }
}

