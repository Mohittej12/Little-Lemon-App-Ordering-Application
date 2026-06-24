package com.littlelemon.menu

import android.content.SharedPreferences
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ProfileScreen(navController: NavController, prefs: SharedPreferences) {
    val firstName = prefs.getString("first_name", "") ?: ""
    val lastName = prefs.getString("last_name", "") ?: ""
    val email = prefs.getString("email", "") ?: ""

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Personal Information", style = MaterialTheme.typography.h5)
        Spacer(modifier = Modifier.height(20.dp))

        Text("First Name: $firstName", style = MaterialTheme.typography.body1)
        Spacer(modifier = Modifier.height(10.dp))
        Text("Last Name: $lastName", style = MaterialTheme.typography.body1)
        Spacer(modifier = Modifier.height(10.dp))
        Text("Email: $email", style = MaterialTheme.typography.body1)

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = {
                prefs.edit().clear().apply()
                navController.navigate("Onboarding") {
                    popUpTo("Home") { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Log out")
        }
    }
}
