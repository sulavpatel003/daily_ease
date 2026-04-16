package com.xlabs.dailyease.weather.api

data class Weather(
    val description: String,
    val icon: String,
    val id: Int,
    val main: String
)