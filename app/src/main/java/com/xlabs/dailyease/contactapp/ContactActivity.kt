package com.xlabs.dailyease.contactapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.xlabs.dailyease.contactapp.presentation.navigation.navApp
import com.xlabs.dailyease.ui.theme.DailyEaseTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ContactActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            DailyEaseTheme {
                navApp()
            }
        }
    }
}
