package com.example.a210075_nafeesya_drrimaniza_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.a210075_nafeesya_drrimaniza_project1.navigation.AppNavigation
import com.example.a210075_nafeesya_drrimaniza_project1.ui.theme.A210075_NAFEESYA_DRRIMANIZA_PROJECT1Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            A210075_NAFEESYA_DRRIMANIZA_PROJECT1Theme(
                darkTheme = true,
                dynamicColor = false
            ) {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    // create NavController- guna untuk navigation antara screen
                    val navController = rememberNavController()

                    // panggil AppNavigation
                    // semua route dan screen setup dekat sini
                    AppNavigation(navController)
                }
            }
        }
    }
}