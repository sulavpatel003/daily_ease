package com.xlabs.dailyease.notes

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MainScreen(viewModel: NoteViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "noteList") {

        composable("noteList") {
            NoteListPage(
                navController = navController,
                viewModel = viewModel
            )
        }
        composable("note") {
            NoteScreen(
                navController = navController, viewModel = viewModel, noteId = null
            )
        }

        composable(
            route = "note/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getInt("id")
            NoteScreen(
                navController = navController,
                viewModel = viewModel,
                noteId = todoId
            )
        }
    }
}