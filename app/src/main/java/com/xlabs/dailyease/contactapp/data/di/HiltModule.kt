package com.xlabs.dailyease.contactapp.data.di

import android.app.Application
import androidx.room.Room
import com.xlabs.dailyease.contactapp.data.database.ContactDataBAse
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object HiltModule {

    @Provides
    fun provideDatabase(application: Application) : ContactDataBAse{
        return Room.databaseBuilder(
            application.baseContext,
            ContactDataBAse::class.java,
            "contact_db"
        ).fallbackToDestructiveMigration().build()
    }
}