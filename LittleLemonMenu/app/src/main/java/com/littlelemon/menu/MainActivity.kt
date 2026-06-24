package com.littlelemon.menu

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val sharedPreferences = getSharedPreferences("LittleLemonPrefs", Context.MODE_PRIVATE)
        // Check if user has already completed onboarding registration
        val isUserLoggedIn = sharedPreferences.getBoolean("user_logged_in", false)

        setContent {
            val navController = rememberNavController()
            val startDestination = if (isUserLoggedIn) "Home" else "Onboarding"

            NavHost(navController = navController, startDestination = startDestination) {
                composable("Onboarding") {
                    OnboardingScreen(navController, sharedPreferences)
                }
                composable("Home") {
                    HomeScreen(navController)
                }
                composable("Profile") {
                    ProfileScreen(navController, sharedPreferences)
                }
            }
        }
    }
}
