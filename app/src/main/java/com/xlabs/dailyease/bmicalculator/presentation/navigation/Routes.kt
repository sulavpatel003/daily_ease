package com.xlabs.dailyease.bmicalculator.presentation.navigation



sealed class Routes(val route: String) {


    //    @Serializable
    object HomeRoute : Routes("home")

    object GuideLine : Routes("guideline")

    object Profile : Routes("profile")


    object BmiForm : Routes("bmi_form")
    object Result : Routes("result")
    object History : Routes("history")

}