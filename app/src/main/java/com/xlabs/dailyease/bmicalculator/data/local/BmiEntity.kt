package com.xlabs.dailyease.bmicalculator.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "bmi_table")
data class BmiEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val gender: String,
    val weight: Double,
    val height: Double,
    val bmi: Double,
    val category: String,
    val measuredDate: String?,
    val createdDateTime: String
)
