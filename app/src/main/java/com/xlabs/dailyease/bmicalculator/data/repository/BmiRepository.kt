package com.xlabs.dailyease.bmicalculator.data.repository

import com.xlabs.dailyease.bmicalculator.data.local.BmiDao
import com.xlabs.dailyease.bmicalculator.data.local.BmiEntity


class BmiRepository(private val dao: BmiDao) {
    suspend fun insert(bmi: BmiEntity) = dao.insert(bmi)
    fun getHistory() = dao.getAllHistory()
    suspend fun delete(bmi: BmiEntity) = dao.delete(bmi)
}