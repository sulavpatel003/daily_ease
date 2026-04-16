package com.xlabs.dailyease

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.xlabs.dailyease.bmicalculator.presentation.navigation.navApp
import com.xlabs.dailyease.ui.theme.DailyEaseTheme

class BmiActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            DailyEaseTheme {
                navApp()
            }
        }
    }
}