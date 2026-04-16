package com.xlabs.dailyease.dictionary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.xlabs.dailyease.dictionary.view.DictionaryScreen
import com.xlabs.dailyease.dictionary.viewmodel.DictionaryViewModel
import com.xlabs.dailyease.ui.theme.DailyEaseTheme

class DictionaryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DailyEaseTheme {

                val dictinaryViewModel : DictionaryViewModel = viewModel()
                DictionaryScreen(viewModel = dictinaryViewModel)
            }
        }
    }
}
