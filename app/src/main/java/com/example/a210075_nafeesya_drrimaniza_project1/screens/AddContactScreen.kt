package com.example.a210075_nafeesya_drrimaniza_project1.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.a210075_nafeesya_drrimaniza_project1.model.EmergencyContact
import com.example.a210075_nafeesya_drrimaniza_project1.navigation.Screen
import com.example.a210075_nafeesya_drrimaniza_project1.ui.theme.A210075_NAFEESYA_DRRIMANIZA_PROJECT1Theme
import com.example.a210075_nafeesya_drrimaniza_project1.viewmodel.ContactViewModel

@Composable
fun AddContactScreen(
    navController: NavHostController,
    viewModel: ContactViewModel = viewModel()
) {

    var name by remember { mutableStateOf("") }
    var relationship by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.background,
            MaterialTheme.colorScheme.surfaceContainerHigh,
            MaterialTheme.colorScheme.surfaceContainerLowest
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
                .padding(top = 24.dp, bottom = 20.dp)
        ) {

            // TOP BAR
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),

                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {

                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }

                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "Add Contact",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // MAIN CARD
            Card(
                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(28.dp),

                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer.copy(
                        alpha = 0.95f
                    )
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {

                    Text(
                        text = "Personal Information",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // FULL NAME
                    CustomField(
                        value = name,
                        onValueChange = { name = it },
                        placeholder = "Full Name",
                        icon = Icons.Default.Person
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // RELATIONSHIP
                    CustomField(
                        value = relationship,
                        onValueChange = { relationship = it },
                        placeholder = "Relationship",
                        icon = Icons.Default.Favorite
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // PHONE
                    CustomField(
                        value = phone,
                        onValueChange = { phone = it },
                        placeholder = "Phone Number",
                        icon = Icons.Default.Phone
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // EMAIL
                    CustomField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = "Email Address (Optional)",
                        icon = Icons.Default.Email
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // ADDRESS
                    CustomField(
                        value = address,
                        onValueChange = { address = it },
                        placeholder = "Address (Optional)",
                        icon = Icons.Default.LocationOn
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // NOTES
                    // NOTES
                    OutlinedTextField(
                        value = notes,

                        onValueChange = {
                            notes = it
                        },

                        placeholder = {
                            Text("Notes (Optional)")
                        },

                        leadingIcon = {

                            Box(
                                modifier = Modifier
                                    .padding(top = 4.dp)
                                    .fillMaxHeight(),

                                contentAlignment = Alignment.TopCenter
                            ) {

                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.List,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp),

                        shape = RoundedCornerShape(18.dp),

                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor =
                                MaterialTheme.colorScheme.surfaceContainerHighest,

                            unfocusedContainerColor =
                                MaterialTheme.colorScheme.surfaceContainerHighest,

                            focusedBorderColor =
                                MaterialTheme.colorScheme.primary,

                            unfocusedBorderColor =
                                MaterialTheme.colorScheme.surfaceVariant
                        )
                    )

                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // SAVE BUTTON
            Button(
                onClick = {
                    val contact = EmergencyContact(
                        name = name,
                        relationship = relationship,
                        phone = phone,
                        email = email,
                        address = address,
                        notes = notes
                    )//call data clas
                    viewModel.addContact(contact)
                    navController.navigate(Screen.ContactList.route)
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),

                shape = RoundedCornerShape(50.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),

                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 8.dp
                )
            ) {

                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "Save Contact",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun CustomField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {

    OutlinedTextField(
        value = value,

        onValueChange = onValueChange,

        placeholder = {
            Text(placeholder)
        },

        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        },

        modifier = Modifier.fillMaxWidth(),

        singleLine = true,

        shape = RoundedCornerShape(18.dp),

        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor =
                MaterialTheme.colorScheme.surfaceContainerHighest,

            unfocusedContainerColor =
                MaterialTheme.colorScheme.surfaceContainerHighest,

            focusedBorderColor =
                MaterialTheme.colorScheme.primary,

            unfocusedBorderColor =
                MaterialTheme.colorScheme.surfaceVariant
        )
    )
}

@Preview(showBackground = true)
@Composable
fun AddContactScreenPreview() {

    A210075_NAFEESYA_DRRIMANIZA_PROJECT1Theme {

        AddContactScreen(
            navController = rememberNavController(),
            viewModel = viewModel()
        )
    }
}