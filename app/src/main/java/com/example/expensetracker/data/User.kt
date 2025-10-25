package com.example.expensetracker.data

data class User(
    val id: String,
    val mobileNumber: String,
    val email: String,
    val name: String,
    val role: UserRole,
    val isActive: Boolean = true
)

enum class UserRole {
    ADMIN,
    STAFF,
    CUSTOMER
}

data class LoginRequest(
    val mobileNumber: String? = null,
    val email: String? = null,
    val password: String? = null,
    val otp: String? = null
)

data class LoginResponse(
    val success: Boolean,
    val user: User? = null,
    val token: String? = null,
    val message: String? = null,
    val otpSent: Boolean = false
)

data class OtpRequest(
    val mobileNumber: String? = null,
    val email: String? = null
)
