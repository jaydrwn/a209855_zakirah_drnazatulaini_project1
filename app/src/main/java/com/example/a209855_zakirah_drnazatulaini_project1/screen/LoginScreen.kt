package com.example.a209855_zakirah_drnazatulaini_project1.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a209855_zakirah_drnazatulaini_project1.HydrateViewModel
import com.example.a209855_zakirah_drnazatulaini_project1.MainScreen

@Composable
fun AppEntry(viewModel: HydrateViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {

    var isLoggedIn   by rememberSaveable { mutableStateOf(false) }
    var showRegister by rememberSaveable { mutableStateOf(false) }

    // registered credentials — start with default guest account
    var registeredUsername by rememberSaveable { mutableStateOf("guest") }
    var registeredPassword by rememberSaveable { mutableStateOf("1234") }

    when {
        isLoggedIn   -> MainScreen(
            viewModel = viewModel,
            onLogout  = { isLoggedIn = false }
        )
        showRegister -> RegisterScreen(
            onRegisterSuccess = { newUsername, newPassword ->
                registeredUsername = newUsername
                registeredPassword = newPassword
                showRegister       = false   // go back to login after registering
            },
            onBackToLogin = { showRegister = false }
        )
        else         -> LoginScreen(
            registeredUsername = registeredUsername,
            registeredPassword = registeredPassword,
            onLoginSuccess     = { isLoggedIn = true },
            onGoToRegister     = { showRegister = true }
        )
    }
}

// ── LOGIN SCREEN ─────────────────────────────────────────────────────────────
@Composable
fun LoginScreen(
    registeredUsername: String,
    registeredPassword: String,
    onLoginSuccess : () -> Unit,
    onGoToRegister : () -> Unit
) {

    var username by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var error    by remember        { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement   = Arrangement.Center,
        horizontalAlignment   = Alignment.CenterHorizontally
    ) {

        Text("HydrateMe Login 💧", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(20.dp))

        //store automatically in username
        TextField(
            value         = username,
            onValueChange = { username = it; error = "" },
            label         = { Text("Username") },
            modifier      = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value                = password,
            onValueChange        = { password = it; error = "" },
            label                = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier             = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        if (error.isNotEmpty()) {
            Text(error, color = Color.Red)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (username == registeredUsername && password == registeredPassword) {
                    onLoginSuccess()
                } else {
                    error = "Invalid login ❌"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(10.dp))

        // ── Register button ──────────────────────────────────────────────
        OutlinedButton(
            onClick  = { onGoToRegister() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Don't have an account? Register")
        }
    }
}

// ── REGISTER SCREEN ──────────────────────────────────────────────────────────
@Composable
fun RegisterScreen(
    onRegisterSuccess : (String, String) -> Unit,
    onBackToLogin     : () -> Unit
) {

    var username        by rememberSaveable { mutableStateOf("") }
    var password        by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }
    var error           by remember        { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Create Account 📝", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value         = username,
            onValueChange = { username = it; error = "" },
            label         = { Text("Username") },
            modifier      = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value                = password,
            onValueChange        = { password = it; error = "" },
            label                = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier             = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value                = confirmPassword,
            onValueChange        = { confirmPassword = it; error = "" },
            label                = { Text("Confirm Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier             = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        if (error.isNotEmpty()) {
            Text(error, color = Color.Red)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                when {
                    username.isBlank()            -> error = "Username cannot be empty ❌"
                    password.isBlank()            -> error = "Password cannot be empty ❌"
                    password != confirmPassword   -> error = "Passwords do not match ❌"
                    password.length < 4           -> error = "Password must be at least 4 characters ❌"
                    else                          -> onRegisterSuccess(username.trim(), password)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Register")
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick  = { onBackToLogin() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Already have an account? Login")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    MaterialTheme {
        LoginScreen(
            registeredUsername = "guest",
            registeredPassword = "1234",
            onLoginSuccess     = {},
            onGoToRegister     = {}
        )
    }
}