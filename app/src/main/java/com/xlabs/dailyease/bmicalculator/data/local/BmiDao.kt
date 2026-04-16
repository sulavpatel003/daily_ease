package com.xlabs.dailyease.bmicalculator.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface BmiDao {

    @Insert
    suspend fun insert(bmi: BmiEntity)

    @Delete
    suspend fun delete(bmi: BmiEntity)

    @Query("SELECT * FROM bmi_table ORDER BY id DESC")
    fun getAllHistory(): Flow<List<BmiEntity>>
}

