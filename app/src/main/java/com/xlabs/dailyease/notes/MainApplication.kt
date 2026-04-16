package com.xlabs.dailyease.notes

import android.app.Application
import androidx.room.Room
import com.xlabs.dailyease.notes.db.NoteDB

class MainApplication : Application() {

    companion object {
        lateinit var noteDatabase: NoteDB
    }

    override fun onCreate() {
        super.onCreate()
        noteDatabase = Room.databaseBuilder(
            applicationContext,
            NoteDB::class.java,
            NoteDB.NAME
        ).build()
    }

}