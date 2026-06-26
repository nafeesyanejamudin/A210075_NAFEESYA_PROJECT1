package com.example.a210075_nafeesya_drrimaniza_project1.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.a210075_nafeesya_drrimaniza_project1.screens.AddContactScreen
import com.example.a210075_nafeesya_drrimaniza_project1.screens.ContactListScreen
import com.example.a210075_nafeesya_drrimaniza_project1.screens.EmergencyAlertScreen
//import com.example.a210075_nafeesya_drrimaniza_project1.screens.EmergencyGuideScreen
import com.example.a210075_nafeesya_drrimaniza_project1.screens.HomeScreen
import com.example.a210075_nafeesya_drrimaniza_project1.screens.ShareLocationScreen
import com.example.a210075_nafeesya_drrimaniza_project1.screens.NotificationScreen
import com.example.a210075_nafeesya_drrimaniza_project1.viewmodel.ContactViewModel

sealed class Screen(val route: String) {

    // HOME SCREEN
    object Home : Screen("home")

    // ADD CONTACT SCREEN
    object AddContact : Screen("add_contact")

    // CONTACT LIST SCREEN
    object ContactList : Screen("contact_list")

    // EMERGENCY ALERT SCREEN
    object Alert : Screen("alert")

    // EMERGENCY GUIDE SCREEN
    //object EmergencyGuide : Screen("emergency_guide")

    // SHARE LOCATION SCREEN
    object ShareLocation : Screen("share_location")

    // NOTIFICATION SCREEN
    object Notification : Screen("notification")
}

@Composable
fun AppNavigation(
    navController: NavHostController
) {

    // SHARED VIEWMODEL
    val viewModel: ContactViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {

        // HOME SCREEN
        composable(Screen.Home.route) {

            HomeScreen(
                navController = navController
            )
        }

        // ADD CONTACT SCREEN
        composable(Screen.AddContact.route) {

            AddContactScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        // CONTACT LIST SCREEN
        composable(Screen.ContactList.route) {

            ContactListScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        // EMERGENCY ALERT SCREEN
        composable(Screen.Alert.route) {

            EmergencyAlertScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        // EMERGENCY GUIDE SCREEN
        /*composable(Screen.EmergencyGuide.route) {

            EmergencyGuideScreen(
                navController = navController
            )
        }*/

        // SHARE LOCATION SCREEN
        composable(Screen.ShareLocation.route) {

            ShareLocationScreen(
                navController = navController
            )
        }

        // NOTIFICATION SCREEN
        composable(Screen.Notification.route) {

            NotificationScreen(
                navController = navController
            )
        }
    }
}