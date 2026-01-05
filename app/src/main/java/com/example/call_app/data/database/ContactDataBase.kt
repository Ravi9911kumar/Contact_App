package com.example.call_app.data.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [ContactDataClass::class], version = 2, exportSchema = true)
 abstract class ContactDataBase : RoomDatabase() {
     abstract fun dao() : ContactDao


}