package com.xlabs.dailyease.notes

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.xlabs.dailyease.notes.db.NoteDao1
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.time.Instant
import java.util.Date
import javax.inject.Inject


@HiltViewModel
class NoteViewModel @Inject constructor(
    private val noteDao: NoteDao1
) : ViewModel() {

val noteList: LiveData<List<Note>> = noteDao.getAllNotes().asLiveData()

    @RequiresApi(Build.VERSION_CODES.O)
    fun addTodo(title: String, note: String) {
        viewModelScope.launch(Dispatchers.IO) {
            noteDao.insert(Note(title = title, note = note, createdAt = Date.from(Instant.now())))
        }
    }

    fun editTodo(todo: Note) {
        viewModelScope.launch(Dispatchers.IO) {
            noteDao.update(todo)
        }
    }

    fun deleteTodo(todo: Note) {
        viewModelScope.launch(Dispatchers.IO) {
            noteDao.delete(todo)
        }
    }
}

