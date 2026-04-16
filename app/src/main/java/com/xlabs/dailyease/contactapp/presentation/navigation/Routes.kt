package com.xlabs.dailyease.contactapp.presentation.navigation

import kotlinx.serialization.Serializable

sealed class Routes() {

    @Serializable
    object  Home

    @Serializable
    data object AddEdit
}