package com.xlabs.dailyease.contactapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xlabs.dailyease.contactapp.data.database.Contact
import com.xlabs.dailyease.contactapp.data.database.ContactDataBAse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactViewModel @Inject constructor(
    var database: ContactDataBAse
) : ViewModel() {

    private var isShortedByName = MutableStateFlow(true)
    private var contact = isShortedByName.flatMapLatest {
        if (it) {
            database.getDao().getContactsSortedByName()
        } else {
            database.getDao().getContactsSortedByDate()
        }

    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())


    val _state = MutableStateFlow(ContactState())
    val state = combine(_state, contact, isShortedByName) { _state, contacts, isShortedByName ->
        _state.copy(contacts = contacts)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ContactState())

    fun changeIsSorted() {
        isShortedByName.value = !isShortedByName.value
    }

    fun saveContact() {
        var contact = Contact(
            id = _state.value.id.value,
            name = _state.value.name.value,
            phone = _state.value.phone.value,
            email = _state.value.email.value,
            isActive = true,
            dateOfCreation = System.currentTimeMillis().toLong(),
            image = _state.value.image.value
        )
        viewModelScope.launch {
            database.getDao().upsertContact(contact)
        }

        state.value.id.value = 0
        state.value.name.value = ""
        state.value.phone.value = ""
        state.value.email.value = ""
//        state.value.dateOfCreation.value = 0
        state.value.image.value = null


    }

    fun deleteContact() {
        val contact = Contact(
            id = state.value.id.value,
            name = _state.value.name.value,
            phone = _state.value.phone.value,
            email = _state.value.email.value,
            isActive = true,
            dateOfCreation = System.currentTimeMillis().toLong(),
            image = state.value.image.value
        )
        viewModelScope.launch {
            database.getDao().deleteContact(contact)
        }
        state.value.id.value = 0
        state.value.name.value = ""
        state.value.phone.value = ""
        state.value.email.value = ""
        state.value.dateOfCreation.value = 0

    }


}