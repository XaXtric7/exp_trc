package com.example.expensetracker.repository

import com.example.expensetracker.data.*
import kotlinx.coroutines.delay
import java.security.MessageDigest
import java.util.*

class AuthRepository {
    
    // Mock database - in real app, this would be a database or API
    private val users = mutableListOf(
        User("1", "9876543210", "admin@textile.com", "Admin User", UserRole.ADMIN),
        User("2", "9876543211", "staff@textile.com", "Staff User", UserRole.STAFF),
        User("3", "9876543212", "customer@textile.com", "Customer User", UserRole.CUSTOMER)
    )
    
    private val otpStorage = mutableMapOf<String, Pair<String, Long>>() // mobile/email -> (otp, expiry)
    private val passwordStorage = mutableMapOf<String, String>() // email -> hashed password
    
    init {
        // Initialize with some default passwords
        passwordStorage["admin@textile.com"] = hashPassword("admin123")
        passwordStorage["staff@textile.com"] = hashPassword("staff123")
        passwordStorage["customer@textile.com"] = hashPassword("customer123")
    }
    
    suspend fun sendOtp(request: OtpRequest): LoginResponse {
        delay(1000) // Simulate network delay
        
        val identifier = request.mobileNumber ?: request.email
        if (identifier.isNullOrBlank()) {
            return LoginResponse(false, message = "Mobile number or email is required")
        }
        
        // Check if user exists
        val user = users.find { 
            it.mobileNumber == request.mobileNumber || it.email == request.email 
        }
        
        if (user == null) {
            return LoginResponse(false, message = "User not found")
        }
        
        if (!user.isActive) {
            return LoginResponse(false, message = "Account is deactivated")
        }
        
        // Generate OTP
        val otp = generateOtp()
        val expiry = System.currentTimeMillis() + (3 * 60 * 1000) // 3 minutes
        
        otpStorage[identifier] = Pair(otp, expiry)
        
        return LoginResponse(
            success = true,
            message = "OTP sent successfully",
            otpSent = true
        )
    }
    
    suspend fun verifyOtp(request: LoginRequest): LoginResponse {
        delay(1000) // Simulate network delay
        
        val identifier = request.mobileNumber ?: request.email
        if (identifier.isNullOrBlank() || request.otp.isNullOrBlank()) {
            return LoginResponse(false, message = "Mobile number/email and OTP are required")
        }
        
        val storedOtp = otpStorage[identifier]
        if (storedOtp == null) {
            return LoginResponse(false, message = "OTP not found. Please request a new OTP")
        }
        
        if (System.currentTimeMillis() > storedOtp.second) {
            otpStorage.remove(identifier)
            return LoginResponse(false, message = "OTP expired. Please request a new OTP")
        }
        
        if (storedOtp.first != request.otp) {
            return LoginResponse(false, message = "Invalid OTP")
        }
        
        // OTP verified successfully
        val user = users.find { 
            it.mobileNumber == request.mobileNumber || it.email == request.email 
        }
        
        otpStorage.remove(identifier)
        
        return LoginResponse(
            success = true,
            user = user,
            token = when (user?.role) {
                UserRole.ADMIN -> "admin_token"
                UserRole.STAFF -> "staff_token"
                UserRole.CUSTOMER -> "customer_token"
                null -> generateToken()
            },
            message = "Login successful"
        )
    }
    
    suspend fun loginWithPassword(request: LoginRequest): LoginResponse {
        delay(1000) // Simulate network delay
        
        val email = request.email
        val password = request.password
        
        if (email.isNullOrBlank() || password.isNullOrBlank()) {
            return LoginResponse(false, message = "Email and password are required")
        }
        
        val user = users.find { it.email == email }
        if (user == null) {
            return LoginResponse(false, message = "Invalid login credentials")
        }
        
        if (!user.isActive) {
            return LoginResponse(false, message = "Account is deactivated")
        }
        
        val storedPassword = passwordStorage[email]
        if (storedPassword == null || !verifyPassword(password, storedPassword)) {
            return LoginResponse(false, message = "Invalid login credentials")
        }
        
        return LoginResponse(
            success = true,
            user = user,
            token = when (user.role) {
                UserRole.ADMIN -> "admin_token"
                UserRole.STAFF -> "staff_token"
                UserRole.CUSTOMER -> "customer_token"
            },
            message = "Login successful"
        )
    }
    
    private fun generateOtp(): String {
        return (100000..999999).random().toString()
    }
    
    private fun generateToken(): String {
        return UUID.randomUUID().toString()
    }
    
    private fun hashPassword(password: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hash = digest.digest(password.toByteArray())
        return hash.joinToString("") { "%02x".format(it) }
    }
    
    private fun verifyPassword(password: String, hashedPassword: String): Boolean {
        return hashPassword(password) == hashedPassword
    }
    
    fun clearOtp(identifier: String) {
        otpStorage.remove(identifier)
    }
}
