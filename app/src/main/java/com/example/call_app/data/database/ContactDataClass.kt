package com.example.call_app.data.database
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contacts_table")
data class ContactDataClass(
    @PrimaryKey(autoGenerate = true)
    val id:Int? = null,
    val name: String,
    val phoneNumber: String,
    val email: String,
    val address: String,
    val image: ByteArray? =null,
)
