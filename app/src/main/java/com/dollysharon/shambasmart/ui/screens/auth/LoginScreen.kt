package com.dollysharon.shambasmart.ui.screens.auth

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.dollysharon.shambasmart.R
import com.dollysharon.shambasmart.navigation.ROUT_HOME
import com.dollysharon.shambasmart.navigation.ROUT_REGISTER
import com.dollysharon.shambasmart.navigation.ROUT_SETUP
import com.dollysharon.shambasmart.viewmodel.AuthViewModel

// NEW: Session + coroutine scope
import com.dollysharon.shambasmart.ui.session.SessionManager
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    authViewModel: AuthViewModel,
    navController: NavController,
    onLoginSuccess: () -> Unit = {}
) {
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    val context = LocalContext.current

    // NEW: session + scope
    val session = remember { SessionManager(context) }
    val scope = rememberCoroutineScope()

    // Observe login result (unchanged navigation behavior)
    LaunchedEffect(authViewModel) {
        authViewModel.loggedInUser = { user ->
            if (user == null) {
                Toast.makeText(context, "Invalid credentials", Toast.LENGTH_SHORT).show()
            } else {
                // NEW: persist session so Home/Profile can render correct role immediately
                scope.launch {
                    val normalizedRole = (user.role ?: "BUYER").uppercase() // "BUYER"/"SELLER"/"BOTH"
                    val userId        = user.id?.toString() ?: phone        // fallback to phone if no id
                    val name          = user.username ?: "Mkulima"
                    session.setSession(userId = userId, role = normalizedRole, name = name)
                }

                if (user.role.isNullOrBlank()) {
                    navController.navigate(ROUT_SETUP) { launchSingleTop = true }
                } else {
                    navController.navigate(ROUT_HOME) {
                        launchSingleTop = true
                        popUpTo(ROUT_SETUP) { inclusive = false }
                    }
                }
                onLoginSuccess()
            }
        }
    }

    // ——— SmartShamba theme header (kept) ———
    Box(modifier = Modifier.fillMaxSize()) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp),
            shape = RoundedCornerShape(bottomStart = 60.dp, bottomEnd = 60.dp),
            colors = CardDefaults.cardColors(Color(0xFF165F3A)) // deep brand green
        ) {}

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedVisibility(
                visible = true,
                enter = fadeIn(animationSpec = tween(900)),
                exit = fadeOut(animationSpec = tween(900))
            ) {
                Text(
                    text = "Karibu ShambaSmart",
                    fontSize = 32.sp,
                    fontFamily = FontFamily.Cursive,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(36.dp))

            // Phone
            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Phone number") },
                leadingIcon = { Icon(Icons.Filled.Phone, contentDescription = "Phone") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, shape = RoundedCornerShape(12.dp)),
                shape = RoundedCornerShape(12.dp),
                textStyle = MaterialTheme.typography.bodyLarge.copy(color = Color.Black),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.Gray,
                    focusedBorderColor = Color(0xFF166534),
                    unfocusedLeadingIconColor = Color.Gray,
                    focusedLeadingIconColor = Color(0xFF166534),
                    unfocusedLabelColor = Color.Gray,
                    focusedLabelColor = Color(0xFF166534)
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Password
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = "Password") },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, shape = RoundedCornerShape(12.dp)),
                shape = RoundedCornerShape(12.dp),
                textStyle = MaterialTheme.typography.bodyLarge.copy(color = Color.Black),
                trailingIcon = {
                    val icon = if (passwordVisible) R.drawable.passwordshow else R.drawable.passwordhide
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(painterResource(id = icon), contentDescription = if (passwordVisible) "Hide Password" else "Show Password")
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.Gray,
                    focusedBorderColor = Color(0xFF166534),
                    unfocusedLeadingIconColor = Color.Gray,
                    focusedLeadingIconColor = Color(0xFF166534),
                    unfocusedLabelColor = Color.Gray,
                    focusedLabelColor = Color(0xFF166534)
                )
            )

            // —— Forgot password? (toast for now) ——
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick = {
                        Toast.makeText(context, "Password reset coming soon", Toast.LENGTH_SHORT).show()
                    },
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)
                ) {
                    Text("Forgot password?", color = Color(0xFF166534), fontWeight = FontWeight.Medium)
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Login button (SmartShamba gradient)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            listOf(Color(0xFF16A34A), Color(0xFF166534))
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Button(
                    onClick = {
                        if (phone.isBlank() || password.isBlank()) {
                            Toast.makeText(context, "Enter phone and password", Toast.LENGTH_SHORT).show()
                        } else {
                            authViewModel.loginUser(phone, password)
                        }
                    },
                    modifier = Modifier.fillMaxSize(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        "Login",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Register link
            TextButton(onClick = { navController.navigate(ROUT_REGISTER) }) {
                Text("Don't have an account? Register", color = Color(0xFF0F5132))
            }
        }
    }
}
