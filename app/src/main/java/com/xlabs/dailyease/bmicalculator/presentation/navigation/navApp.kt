package com.xlabs.dailyease.bmicalculator.presentation.navigation

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
//import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.xlabs.dailyease.bmicalculator.presentation.src.BmiFormScreen
import com.xlabs.dailyease.bmicalculator.presentation.src.GuidelineScreen
//import com.example.bmicalculator.presentation.src.BmiFormScreen
import com.xlabs.dailyease.bmicalculator.presentation.src.HistoryScreen
import com.xlabs.dailyease.bmicalculator.presentation.src.HomeScreen
import com.xlabs.dailyease.bmicalculator.presentation.src.ResultScreen
//import com.example.bmicalculator.presentation.src.ResultScreen
import com.xlabs.dailyease.bmicalculator.presentation.viewmodel.BmiViewModel



@Composable
fun navApp() {

    val navController = rememberNavController()
    val bmiViewModel: BmiViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.HomeRoute.route
    ) {


        composable(Routes.HomeRoute.route) {
            HomeScreen(navController)
//            HomeScreen()
        }
        composable(Routes.GuideLine.route) {
            GuidelineScreen(navController)
        }

        composable(Routes.BmiForm.route) {
            BmiFormScreen(
                navController = navController,
                viewModel = bmiViewModel
            )
        }

        composable(Routes.Result.route) {
            ResultScreen(
                navController = navController,
                viewModel = bmiViewModel
            )
        }

        composable(Routes.History.route) {
            HistoryScreen(
//                navController = navController,
                viewModel = bmiViewModel
            )
        }

//        composable(Routes.Profile.route) {
//            ProfileScreen(
//                navController = navController
//            )
//        }
    }


}
