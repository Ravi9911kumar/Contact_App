package com.example.call_app.data

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.call_app.data.database.ContactDataBase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DIModules {
    @Provides
    @Singleton
    fun provideContactDatabase(@ApplicationContext context: Context): ContactDataBase {
        return Room.databaseBuilder(
            context,
            ContactDataBase::class.java,
            "contacts_table"
        ).build()
    }

}
