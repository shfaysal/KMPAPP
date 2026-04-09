package com.example.kmpapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import com.example.kmpapp.screens.CameraScreen
import com.example.kmpapp.screens.HomeScreen
import com.example.kmpapp.screens.ProfileScreen


sealed class Screen(val route: String, val label: String) {
    data object Home : Screen("home", "Home")
    data object Camera : Screen("camera", "Camera")
    data object Profile : Screen("profile", "Profile")
}

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val items = listOf(Screen.Home, Screen.Camera, Screen.Profile)

    Scaffold(
        bottomBar = {
            NavigationBar {
                val currentRoute =
                    navController.currentBackStackEntryAsState().value?.destination?.route

                items.forEach { screen ->
                    NavigationBarItem(
                        selected = currentRoute == screen.route,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(Screen.Home.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        label = { Text(screen.label) },
                        icon = {}
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Home.route) { HomeScreen() }
            composable(Screen.Camera.route) { CameraScreen() }
            composable(Screen.Profile.route) { ProfileScreen() }
        }
    }
}