package com.example.a210075_nafeesya_drrimaniza_project1.model

data class EmergencyContact( // data class untuk simpan data contact

    val name: String = "",
    val relationship: String = "",
    val phone: String = "",
    val email: String = "",
    val address: String = "",
    val notes: String = ""

)
/*
data class ni guna dalam:
- AddContactScreen
- ContactViewModel
- ContactListScreen
- EmergencyAlertScreen
*/