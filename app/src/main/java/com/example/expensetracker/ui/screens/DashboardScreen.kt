package com.example.expensetracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.filled.Update
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.expensetracker.data.UserRole

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    userRole: UserRole,
    userName: String,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showLogoutDialog by remember { mutableStateOf(false) }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Welcome back!",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = userName,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            
            IconButton(
                onClick = { showLogoutDialog = true }
            ) {
                Icon(
                    Icons.Default.Logout,
                    contentDescription = "Logout",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
        
        // Role-based content
        when (userRole) {
            UserRole.ADMIN -> AdminDashboard()
            UserRole.STAFF -> StaffDashboard()
            UserRole.CUSTOMER -> CustomerDashboard()
        }
    }
    
    // Logout confirmation dialog
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Logout") },
            text = { Text("Are you sure you want to logout?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        onLogout()
                    }
                ) {
                    Text("Logout")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showLogoutDialog = false }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun AdminDashboard() {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Admin Dashboard",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        items(getAdminFeatures()) { feature ->
            FeatureCard(
                title = feature.title,
                description = feature.description,
                icon = feature.icon,
                onClick = { /* TODO: Implement feature */ }
            )
        }
    }
}

@Composable
fun StaffDashboard() {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Staff Dashboard",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        items(getStaffFeatures()) { feature ->
            FeatureCard(
                title = feature.title,
                description = feature.description,
                icon = feature.icon,
                onClick = { /* TODO: Implement feature */ }
            )
        }
    }
}

@Composable
fun CustomerDashboard() {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Customer Dashboard",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        items(getCustomerFeatures()) { feature ->
            FeatureCard(
                title = feature.title,
                description = feature.description,
                icon = feature.icon,
                onClick = { /* TODO: Implement feature */ }
            )
        }
    }
}

@Composable
fun FeatureCard(
    title: String,
    description: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Icon(
                Icons.Default.ArrowForward,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

data class DashboardFeature(
    val title: String,
    val description: String,
    val icon: ImageVector
)

fun getAdminFeatures(): List<DashboardFeature> {
    return listOf(
        DashboardFeature(
            "User Management",
            "Manage staff and customer accounts",
            Icons.Default.Group
        ),
        DashboardFeature(
            "Inventory Control",
            "Monitor and control textile inventory",
            Icons.Default.Inventory2
        ),
        DashboardFeature(
            "Order Management",
            "View and manage all orders",
            Icons.Default.ShoppingCart
        ),
        DashboardFeature(
            "Analytics & Reports",
            "View business analytics and reports",
            Icons.Default.Timeline
        ),
        DashboardFeature(
            "System Settings",
            "Configure system settings and preferences",
            Icons.Default.Settings
        )
    )
}

fun getStaffFeatures(): List<DashboardFeature> {
    return listOf(
        DashboardFeature(
            "Add Orders",
            "Create new customer orders",
            Icons.Default.Add
        ),
        DashboardFeature(
            "Inventory Updates",
            "Update textile inventory levels",
            Icons.Default.Update
        ),
        DashboardFeature(
            "Customer Details",
            "Manage customer information",
            Icons.Default.Person
        ),
        DashboardFeature(
            "Order Status",
            "Track and update order status",
            Icons.Default.Timeline
        )
    )
}

fun getCustomerFeatures(): List<DashboardFeature> {
    return listOf(
        DashboardFeature(
            "Product Catalog",
            "Browse available textile products",
            Icons.Default.Store
        ),
        DashboardFeature(
            "My Orders",
            "View your order history and status",
            Icons.Default.Timeline
        ),
        DashboardFeature(
            "Order Tracking",
            "Track your current orders",
            Icons.Default.Timeline
        ),
        DashboardFeature(
            "Profile Settings",
            "Manage your account settings",
            Icons.Default.Person
        )
    )
}
