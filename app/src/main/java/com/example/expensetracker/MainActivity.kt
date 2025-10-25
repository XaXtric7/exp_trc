package com.example.expensetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.expensetracker.data.User
import com.example.expensetracker.data.UserRole
import com.example.expensetracker.repository.AuthRepository
import com.example.expensetracker.ui.screens.DashboardScreen
import com.example.expensetracker.ui.screens.LoginScreen
import com.example.expensetracker.ui.theme.TextileAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TextileApp()
        }
    }
}

@Composable
fun TextileApp() {
    var isLoggedIn by remember { mutableStateOf(false) }
    var currentUser by remember { mutableStateOf<User?>(null) }
    var authToken by remember { mutableStateOf("") }
    
    TextileAppTheme {
        if (isLoggedIn && currentUser != null) {
            DashboardScreen(
                userRole = currentUser!!.role,
                userName = currentUser!!.name,
                onLogout = {
                    isLoggedIn = false
                    currentUser = null
                    authToken = ""
                }
            )
        } else {
            LoginScreen(
                onLoginSuccess = { token ->
                    // In a real app, you would decode the token to get user info
                    // For demo purposes, we'll simulate getting user info
                    val mockUser = when (token) {
                        "admin_token" -> User("1", "9876543210", "admin@textile.com", "Admin User", UserRole.ADMIN)
                        "staff_token" -> User("2", "9876543211", "staff@textile.com", "Staff User", UserRole.STAFF)
                        "customer_token" -> User("3", "9876543212", "customer@textile.com", "Customer User", UserRole.CUSTOMER)
                        else -> User("1", "9876543210", "admin@textile.com", "Admin User", UserRole.ADMIN)
                    }
                    currentUser = mockUser
                    authToken = token
                    isLoggedIn = true
                }
            )
        }
    }
}
