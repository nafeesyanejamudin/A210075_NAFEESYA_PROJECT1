package com.example.a210075_nafeesya_drrimaniza_project1.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.a210075_nafeesya_drrimaniza_project1.model.EmergencyContact

class ContactViewModel : ViewModel() {
    // ViewModel - guna untuk simpan dan manage data app
    // data boleh guna dekat banyak screen
    private val _contactList = mutableStateListOf<EmergencyContact>()
    // mutableStateListOf → simpan data dan update UI automatik bila data berubah
    val contactList: List<EmergencyContact> = _contactList
    fun addContact(contact: EmergencyContact) {// receive object dari class
        // function untuk tambah contact baru ke dalam list
        _contactList.add(contact) //add data receive dalam list
        // simpan contact dalam ViewModel
    }

}