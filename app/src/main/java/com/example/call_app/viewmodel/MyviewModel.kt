package com.example.call_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.call_app.data.database.ContactDataBase
import com.example.call_app.data.database.ContactDataClass
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class MyviewModel
    @Inject constructor(
        private val database: ContactDataBase): ViewModel()
{
            private val _contacts = MutableStateFlow<List<ContactDataClass>>(emptyList())
            val contacts = _contacts.asStateFlow()



    fun getContacts(){
        viewModelScope.launch(Dispatchers.IO) {
            database.dao().getContactsOrderedByName().collect{
                _contacts.value = it
            }
        }
    }
    fun upsertContact(contact : ContactDataClass){
        viewModelScope.launch(Dispatchers.IO) {
            database.dao().upsertContact(contact)
        }
    }
    fun deleteContact(contact : ContactDataClass){
        viewModelScope.launch(Dispatchers.IO) {
            database.dao().deleteContact(contact)
        }

    }



}