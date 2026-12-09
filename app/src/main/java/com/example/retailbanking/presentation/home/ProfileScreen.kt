package com.example.retailbanking.presentation.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun ProfileScreen(
    name: String?, username: String?, email: String?, onLogout: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(24.dp)) {
        Text("Profile", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(20.dp))
        Text("Name: ${name ?: "Not available"}")
        Text("Username: ${username ?: "Not available"}")
        Text("Email: ${email ?: "Not available"}")
        Spacer(Modifier.height(24.dp))
        OutlinedButton(onClick = onLogout) { Text("Logout") }
    }
}