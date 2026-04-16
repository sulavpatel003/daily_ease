package com.xlabs.dailyease.contactapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.*
import com.xlabs.dailyease.contactapp.presentation.ContactViewModel
import com.xlabs.dailyease.contactapp.presentation.ContactState
//import com.xlabs.dailyease.contactapp.presentation.ContactViewModel
import com.xlabs.dailyease.contactapp.presentation.scr.AddEditScreen
import com.xlabs.dailyease.contactapp.presentation.scr.HomeScreen


@Composable
fun navApp(
    viewModel: ContactViewModel = hiltViewModel()
) {
    val navController = rememberNavController()
//    val state by viewModel.state.collectAsState()
    val state: ContactState by viewModel.state.collectAsState()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(
                navController = navController,
                state = state,
                viewModel = viewModel
            )
        }

        composable("add_edit") {
            AddEditScreen(
                navController = navController,
                state = state,
                onEvent = {
                    viewModel.saveContact()
                }
            )
        }
    }
}