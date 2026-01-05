package com.example.call_app.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
 interface  ContactDao {
     @Upsert
     suspend fun upsertContact(contact: ContactDataClass)

     @Delete
     suspend fun deleteContact(contact: ContactDataClass)


     @Query("SELECT * FROM contacts_table ORDER BY name ASC")
     fun getContactsOrderedByName(): Flow<List<ContactDataClass>>
}