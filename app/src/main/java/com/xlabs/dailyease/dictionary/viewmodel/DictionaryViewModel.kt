package com.xlabs.dailyease.dictionary.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xlabs.dailyease.dictionary.model.DictionaryData
import com.xlabs.dailyease.dictionary.model.RetrofitInstance
import kotlinx.coroutines.launch

class DictionaryViewModel : ViewModel() {

    var isLoading by mutableStateOf(false)
        private set

    var wordData by mutableStateOf<DictionaryData?>(null)
        private set

    fun searchWord(word: String) {

        // Reset state if input is empty
        if (word.isBlank()) {
            wordData = null
            return
        }

        viewModelScope.launch {
            isLoading = true

            try {
                val response = RetrofitInstance.api.getWordMeaning(word)

                // Handle empty API response properly
                wordData = if (response.isNotEmpty()) {
                    response.first()
                } else {
                    null   // word not found
                }

            } catch (e: Exception) {
                //  API error / network error
                Log.e("DictionaryViewModel", "Error fetching word meaning", e)
                wordData = null
            }

            isLoading = false
        }
    }
}