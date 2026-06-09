package com.example.a209855_zakirah_drnazatulaini_project1.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.a209855_zakirah_drnazatulaini_project1.HydrateViewModel

@Composable
fun ProfileScreen(viewModel: HydrateViewModel, padding: PaddingValues) {

    val state by viewModel.state.collectAsState()

    var nameInput     by remember { mutableStateOf(state.username) }
    var emailInput    by remember { mutableStateOf(state.email) }
    var passwordInput by remember { mutableStateOf(state.password) }
    var showPassword  by remember { mutableStateOf(false) }
    var saved         by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text("Profile", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        // ── EDIT PROFILE CARD ────────────────────────────────────────────
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {

                Text("Edit Profile", style = MaterialTheme.typography.titleMedium)

                Spacer(modifier = Modifier.height(12.dp))

                // Username
                Text("Username")
                Spacer(modifier = Modifier.height(4.dp))
                TextField(
                    value         = nameInput,
                    onValueChange = { nameInput = it; saved = false },
                    label         = { Text("Enter username") },
                    modifier      = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Email
                Text("Email")
                Spacer(modifier = Modifier.height(4.dp))
                TextField(
                    value         = emailInput,
                    onValueChange = { emailInput = it; saved = false },
                    label         = { Text("Enter email") },
                    modifier      = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Password
                Text("Password")
                Spacer(modifier = Modifier.height(4.dp))
                TextField(
                    value               = passwordInput,
                    onValueChange       = { passwordInput = it; saved = false },
                    label               = { Text("Enter password") },
                    visualTransformation = if (showPassword) VisualTransformation.None
                    else PasswordVisualTransformation(),
                    modifier            = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Show/Hide password toggle
                TextButton(onClick = { showPassword = !showPassword }) {
                    Text(if (showPassword) "Hide Password" else "Show Password")
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Save button
                Button(
                    onClick = {
                        if (nameInput.isNotBlank() && emailInput.isNotBlank() && passwordInput.isNotBlank()) {
                            viewModel.updateName(nameInput.trim())
                            viewModel.updateEmail(emailInput.trim())
                            viewModel.updatePassword(passwordInput.trim())
                            saved = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Save Changes")
                }

                if (saved) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("✅ Profile updated!", color = MaterialTheme.colorScheme.primary)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ── PROFILE SUMMARY CARD ─────────────────────────────────────────
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {

                Text("Profile Summary", style = MaterialTheme.typography.titleMedium)

                Spacer(modifier = Modifier.height(8.dp))

                Text("👤 Username : ${state.username}")
                Spacer(modifier = Modifier.height(4.dp))
                Text("📧 Email    : ${if (state.email.isBlank()) "Not set" else state.email}")
                Spacer(modifier = Modifier.height(4.dp))
                Text("🔒 Password : ${"*".repeat(state.password.length)}")

                Spacer(modifier = Modifier.height(8.dp))

                Text("Keep tracking your hydration daily! 💧")
            }
        }
    }
}