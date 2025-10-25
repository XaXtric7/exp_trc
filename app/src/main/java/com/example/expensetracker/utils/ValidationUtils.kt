package com.example.expensetracker.utils

import java.util.regex.Pattern

object ValidationUtils {
    
    private val EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@([A-Za-z0-9.-]+\\.[A-Za-z]{2,})$"
    )
    
    private val MOBILE_PATTERN = Pattern.compile("^[0-9]{10}$")
    
    fun isValidEmail(email: String): Boolean {
        return email.isNotBlank() && EMAIL_PATTERN.matcher(email).matches()
    }
    
    fun isValidMobileNumber(mobileNumber: String): Boolean {
        return mobileNumber.isNotBlank() && MOBILE_PATTERN.matcher(mobileNumber).matches()
    }
    
    fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }
    
    fun isValidOtp(otp: String): Boolean {
        return otp.length == 6 && otp.all { it.isDigit() }
    }
    
    fun validateLoginInput(
        mobileNumber: String? = null,
        email: String? = null,
        password: String? = null,
        otp: String? = null
    ): ValidationResult {
        return when {
            mobileNumber != null && !isValidMobileNumber(mobileNumber) -> {
                ValidationResult(false, "Please enter a valid 10-digit mobile number")
            }
            email != null && !isValidEmail(email) -> {
                ValidationResult(false, "Please enter a valid email address")
            }
            password != null && !isValidPassword(password) -> {
                ValidationResult(false, "Password must be at least 6 characters long")
            }
            otp != null && !isValidOtp(otp) -> {
                ValidationResult(false, "Please enter a valid 6-digit OTP")
            }
            else -> ValidationResult(true, "")
        }
    }
    
    fun sanitizeInput(input: String): String {
        return input.trim().replace(Regex("\\s+"), " ")
    }
    
    fun isInputEmpty(input: String): Boolean {
        return input.isBlank() || input.all { it.isWhitespace() }
    }
}

data class ValidationResult(
    val isValid: Boolean,
    val errorMessage: String
)
