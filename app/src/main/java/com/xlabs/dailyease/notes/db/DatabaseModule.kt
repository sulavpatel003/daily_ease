package com.xlabs.dailyease.notes.db


import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideNoteDatabase(@ApplicationContext context: Context): NoteDB {
        return Room.databaseBuilder(
            context,
            NoteDB::class.java,
            NoteDB.NAME
        ).build()
    }


    @Provides
    fun provideNoteDao(noteDatabase: NoteDB): NoteDao1 {
    return noteDatabase.noteDao()
    }
}

