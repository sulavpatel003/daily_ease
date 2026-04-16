package com.xlabs.dailyease.notes.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.xlabs.dailyease.notes.Note
import kotlinx.coroutines.flow.Flow


@Dao
interface NoteDao1 {

    @Query("SELECT * FROM Note ORDER BY createdAt DESC")
    fun getAllNotes(): Flow<List<Note>>

    @Insert
    fun insert(note: Note)

    @Delete
    fun delete(note: Note)

    @Update
    suspend fun update(note: Note)
}

