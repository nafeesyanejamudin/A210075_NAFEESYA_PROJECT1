package com.example.a210075_nafeesya_drrimaniza_project1.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.a210075_nafeesya_drrimaniza_project1.navigation.Screen
import com.example.a210075_nafeesya_drrimaniza_project1.ui.theme.A210075_NAFEESYA_DRRIMANIZA_PROJECT1Theme

@Composable
fun NotificationScreen(
    navController: NavHostController
) {

    var selectedTab by remember {
        mutableStateOf("All")
    }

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
                .padding(horizontal = 16.dp)
                .padding(top = 20.dp, bottom = 16.dp)
        ) {

            // TOP BAR
            Row(
                modifier = Modifier.fillMaxWidth(),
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

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "Notifications",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.weight(1f))

                IconButton(
                    onClick = { }
                ) {

                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // FILTER TABS
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainer)
            ) {

                NotificationTab(
                    title = "All",
                    selected = selectedTab == "All",
                    onClick = {
                        selectedTab = "All"
                    },
                    modifier = Modifier.weight(1f)
                )

                NotificationTab(
                    title = "Alerts",
                    selected = selectedTab == "Alerts",
                    onClick = {
                        selectedTab = "Alerts"
                    },
                    modifier = Modifier.weight(1f)
                )

                NotificationTab(
                    title = "System",
                    selected = selectedTab == "System",
                    onClick = {
                        selectedTab = "System"
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {

                // TODAY SECTION
                item {

                    Text(
                        text = "Today",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                }

                item {

                    NotificationCard(
                        icon = Icons.Default.Security,
                        title = "Emergency Alert Sent",
                        description = "Alert sent to najiha",
                        time = "9:41 PM",
                        iconBackground = MaterialTheme.colorScheme.error,
                        navController = navController
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                }

                item {

                    NotificationCard(
                        icon = Icons.Default.Place,
                        title = "Location Shared",
                        description = "Your location was shared",
                        time = "9:40 PM",
                        iconBackground = MaterialTheme.colorScheme.tertiary,
                        navController = navController
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                }

                item {

                    NotificationCard(
                        icon = Icons.Default.PersonAdd,
                        title = "Contact Added",
                        description = "najiha added to your contacts",
                        time = "9:20 PM",
                        iconBackground = MaterialTheme.colorScheme.primary,
                        navController = navController
                    )

                    Spacer(modifier = Modifier.height(24.dp))
                }

                // EARLIER SECTION
                item {

                    Text(
                        text = "Earlier",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                }

                item {

                    NotificationCard(
                        icon = Icons.Default.Notifications,
                        title = "Welcome to S.O.Sync",
                        description = "Let's keep you safe and connected.",
                        time = "9:00 AM",
                        iconBackground = MaterialTheme.colorScheme.primary,
                        navController = navController
                    )

                    Spacer(modifier = Modifier.height(20.dp))
                }
            }

            // BOTTOM NAVIGATION
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(68.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainer),

                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {

                NotificationBottomNavItem(
                    icon = Icons.Default.Home,
                    label = "Home",
                    selected = false,
                    onClick = {
                        navController.navigate(Screen.Home.route)
                    }
                )

                NotificationBottomNavItem(
                    icon = Icons.Default.PersonAdd,
                    label = "Contacts",
                    selected = false,
                    onClick = {
                        navController.navigate(Screen.ContactList.route)
                    }
                )

                NotificationBottomNavItem(
                    icon = Icons.Default.Settings,
                    label = "Settings",
                    selected = true,
                    onClick = { }
                )
            }
        }
    }
}

@Composable
fun NotificationCard(
    icon: ImageVector,
    title: String,
    description: String,
    time: String,
    iconBackground: androidx.compose.ui.graphics.Color,
    navController: NavHostController
) {

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(22.dp),

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(iconBackground.copy(alpha = 0.18f)),

                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconBackground
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = description,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = time,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun NotificationTab(
    title: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .fillMaxHeight()
            .padding(6.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(
                if (selected)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.surfaceContainer
            )
            .clickable {
                onClick()
            },

        contentAlignment = Alignment.Center
    ) {

        Text(
            text = title,
            fontWeight = FontWeight.SemiBold,

            color =
                if (selected)
                    MaterialTheme.colorScheme.onPrimary
                else
                    MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun NotificationBottomNavItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Column(
        modifier = Modifier.clickable {
            onClick()
        },

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Icon(
            imageVector = icon,
            contentDescription = label,

            tint =
                if (selected)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = label,
            fontSize = 12.sp,

            color =
                if (selected)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}


@Preview(showBackground = true)
@Composable
fun NotificationScreenPreview() {

    A210075_NAFEESYA_DRRIMANIZA_PROJECT1Theme {

        NotificationScreen(
            navController = rememberNavController()
        )
    }
}