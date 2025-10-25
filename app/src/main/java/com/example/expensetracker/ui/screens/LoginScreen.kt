package com.example.expensetracker.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expensetracker.data.LoginRequest
import com.example.expensetracker.data.OtpRequest
import com.example.expensetracker.repository.AuthRepository
import com.example.expensetracker.ui.theme.TextileAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onLoginSuccess: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var loginMode by remember { mutableStateOf(LoginMode.MOBILE_OTP) }
    var mobileNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var otp by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    var successMessage by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var otpSent by remember { mutableStateOf(false) }
    
    val authRepository = remember { AuthRepository() }
    
    TextileAppTheme {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.background,
                            MaterialTheme.colorScheme.surface
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(60.dp))
                
                // App Logo/Title
                Text(
                    text = "🧵",
                    fontSize = 64.sp,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                
                Text(
                    text = "Textile Hub",
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Light,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                
                Text(
                    text = "Your Fashion Partner",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 48.dp)
                )
                
                // Login Mode Selector
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp)
                    ) {
                        LoginMode.values().forEach { mode ->
                            val isSelected = loginMode == mode
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(2.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected) 
                                        MaterialTheme.colorScheme.primary 
                                    else 
                                        Color.Transparent
                                ),
                                shape = RoundedCornerShape(12.dp),
                                onClick = { 
                                    loginMode = mode
                                    errorMessage = ""
                                    successMessage = ""
                                    otpSent = false
                                }
                            ) {
                                Text(
                                    text = mode.displayName,
                                    modifier = Modifier.padding(12.dp),
                                    textAlign = TextAlign.Center,
                                    color = if (isSelected) 
                                        MaterialTheme.colorScheme.onPrimary 
                                    else 
                                        MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.labelMedium
                                )
                            }
                        }
                    }
                }
                
                // Login Form
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp)
                    ) {
                        when (loginMode) {
                            LoginMode.MOBILE_OTP -> {
                                MobileOtpForm(
                                    mobileNumber = mobileNumber,
                                    onMobileNumberChange = { mobileNumber = it },
                                    otp = otp,
                                    onOtpChange = { otp = it },
                                    otpSent = otpSent,
                                    onSendOtp = {
                                        isLoading = true
                                        errorMessage = ""
                                        successMessage = ""
                                    },
                                    onVerifyOtp = {
                                        isLoading = true
                                        errorMessage = ""
                                    }
                                )
                            }
                            LoginMode.EMAIL_PASSWORD -> {
                                EmailPasswordForm(
                                    email = email,
                                    onEmailChange = { email = it },
                                    password = password,
                                    onPasswordChange = { password = it },
                                    showPassword = showPassword,
                                    onShowPasswordToggle = { showPassword = !showPassword },
                                    onLogin = {
                                        isLoading = true
                                        errorMessage = ""
                                    }
                                )
                            }
                        }
                        
                        // Error/Success Messages
                        if (errorMessage.isNotEmpty()) {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.errorContainer
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = errorMessage,
                                    modifier = Modifier.padding(16.dp),
                                    color = MaterialTheme.colorScheme.onErrorContainer,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                        
                        if (successMessage.isNotEmpty()) {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = successMessage,
                                    modifier = Modifier.padding(16.dp),
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                        
                        // Loading Indicator
                        if (isLoading) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // Additional Options
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    TextButton(
                        onClick = { /* TODO: Implement forgot password */ }
                    ) {
                        Text(
                            text = "Forgot Password?",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    
                    TextButton(
                        onClick = { /* TODO: Implement registration */ }
                    ) {
                        Text(
                            text = "Create Account",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
    
    // Handle login logic
    LaunchedEffect(isLoading) {
        if (isLoading) {
            try {
                val response = when (loginMode) {
                    LoginMode.MOBILE_OTP -> {
                        if (!otpSent) {
                            authRepository.sendOtp(OtpRequest(mobileNumber = mobileNumber))
                        } else {
                            authRepository.verifyOtp(LoginRequest(mobileNumber = mobileNumber, otp = otp))
                        }
                    }
                    LoginMode.EMAIL_PASSWORD -> {
                        authRepository.loginWithPassword(LoginRequest(email = email, password = password))
                    }
                }
                
                if (response.success) {
                    if (response.otpSent == true) {
                        otpSent = true
                        successMessage = "OTP sent to your mobile number"
                    } else {
                        onLoginSuccess(response.token ?: "")
                    }
                } else {
                    errorMessage = response.message ?: "Login failed"
                }
            } catch (e: Exception) {
                errorMessage = "Network error. Please try again."
            } finally {
                isLoading = false
            }
        }
    }
}

@Composable
fun MobileOtpForm(
    mobileNumber: String,
    onMobileNumberChange: (String) -> Unit,
    otp: String,
    onOtpChange: (String) -> Unit,
    otpSent: Boolean,
    onSendOtp: () -> Unit,
    onVerifyOtp: () -> Unit
) {
    Column {
        // Mobile Number Field
        OutlinedTextField(
            value = mobileNumber,
            onValueChange = { value ->
                // Only allow digits and limit to 10
                val filtered = value.filter { it.isDigit() }.take(10)
                onMobileNumberChange(filtered)
            },
            label = { Text("Mobile Number") },
            leadingIcon = {
                Icon(Icons.Default.Phone, contentDescription = null)
            },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            singleLine = true,
            enabled = !otpSent
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        if (otpSent) {
            // OTP Field
            OutlinedTextField(
                value = otp,
                onValueChange = { value ->
                    val filtered = value.filter { it.isDigit() }.take(6)
                    onOtpChange(filtered)
                },
                label = { Text("Enter OTP") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = onVerifyOtp,
                modifier = Modifier.fillMaxWidth(),
                enabled = otp.length == 6
            ) {
                Text("Verify OTP")
            }
        } else {
            Button(
                onClick = onSendOtp,
                modifier = Modifier.fillMaxWidth(),
                enabled = mobileNumber.length == 10
            ) {
                Text("Send OTP")
            }
        }
    }
}

@Composable
fun EmailPasswordForm(
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    showPassword: Boolean,
    onShowPasswordToggle: () -> Unit,
    onLogin: () -> Unit
) {
    Column {
        // Email Field
        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            label = { Text("Email") },
            leadingIcon = {
                Icon(Icons.Default.Email, contentDescription = null)
            },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Password Field
        OutlinedTextField(
            value = password,
            onValueChange = onPasswordChange,
            label = { Text("Password") },
            leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = null)
            },
            trailingIcon = {
                IconButton(onClick = onShowPasswordToggle) {
                    Icon(
                        imageVector = if (showPassword) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = if (showPassword) "Hide password" else "Show password"
                    )
                }
            },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Button(
            onClick = onLogin,
            modifier = Modifier.fillMaxWidth(),
            enabled = email.isNotBlank() && password.length >= 6
        ) {
            Text("Login")
        }
    }
}

enum class LoginMode(val displayName: String) {
    MOBILE_OTP("Mobile + OTP"),
    EMAIL_PASSWORD("Email + Password")
}
