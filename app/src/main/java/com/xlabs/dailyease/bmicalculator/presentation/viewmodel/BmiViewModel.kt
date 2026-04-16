package com.xlabs.dailyease.bmicalculator.presentation.viewmodel



import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.xlabs.dailyease.bmicalculator.data.local.BmiDatabase
import com.xlabs.dailyease.bmicalculator.data.local.BmiEntity
import com.xlabs.dailyease.bmicalculator.data.repository.BmiRepository
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class BmiViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = BmiDatabase.getDatabase(application).bmiDao()
    private val repository = BmiRepository(dao)

    val history = repository.getHistory().asLiveData()

    fun saveBmi(
        gender: String,
        weight: Double,
        height: Double,
        measuredDate: String? = null
    ) {
        val bmi = weight / (height * height)

        val category = when {
            bmi < 18.5 -> "Underweight"
            bmi < 25 -> "Normal"
            bmi < 30 -> "Overweight"
            else -> "Obese"
        }

        val createdDateTime = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date())


        val finalMeasuredDate = measuredDate ?: SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())

        val entity = BmiEntity(
            gender = gender,
            weight = weight,
            height = height,
            bmi = bmi,
            category = category,
            measuredDate = finalMeasuredDate,
            createdDateTime = createdDateTime
        )

        viewModelScope.launch { repository.insert(entity) }
    }



    fun deleteBmi(bmi: BmiEntity) {
        viewModelScope.launch {
            repository.delete(bmi)
        }
    }
}
