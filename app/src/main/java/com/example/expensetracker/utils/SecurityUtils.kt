package com.example.expensetracker.utils

import android.content.Context
import android.content.SharedPreferences
import java.security.MessageDigest
import java.util.*
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.SecretKeySpec

object SecurityUtils {
    
    private const val PREFS_NAME = "textile_app_prefs"
    private const val SESSION_TOKEN_KEY = "session_token"
    private const val SESSION_EXPIRY_KEY = "session_expiry"
    private const val REMEMBER_ME_KEY = "remember_me"
    private const val ENCRYPTED_CREDENTIALS_KEY = "encrypted_credentials"
    
    // Session timeout: 30 minutes
    private const val SESSION_TIMEOUT_MS = 30 * 60 * 1000L
    
    fun hashPassword(password: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hash = digest.digest(password.toByteArray())
        return hash.joinToString("") { "%02x".format(it) }
    }
    
    fun generateSecureToken(): String {
        return UUID.randomUUID().toString() + System.currentTimeMillis().toString()
    }
    
    fun saveSession(context: Context, token: String, rememberMe: Boolean = false) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val editor = prefs.edit()
        
        editor.putString(SESSION_TOKEN_KEY, token)
        editor.putLong(SESSION_EXPIRY_KEY, System.currentTimeMillis() + SESSION_TIMEOUT_MS)
        editor.putBoolean(REMEMBER_ME_KEY, rememberMe)
        
        editor.apply()
    }
    
    fun getSessionToken(context: Context): String? {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val token = prefs.getString(SESSION_TOKEN_KEY, null)
        val expiry = prefs.getLong(SESSION_EXPIRY_KEY, 0)
        
        return if (token != null && System.currentTimeMillis() < expiry) {
            token
        } else {
            clearSession(context)
            null
        }
    }
    
    fun isSessionValid(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val expiry = prefs.getLong(SESSION_EXPIRY_KEY, 0)
        return System.currentTimeMillis() < expiry
    }
    
    fun clearSession(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val editor = prefs.edit()
        
        editor.remove(SESSION_TOKEN_KEY)
        editor.remove(SESSION_EXPIRY_KEY)
        editor.remove(REMEMBER_ME_KEY)
        editor.remove(ENCRYPTED_CREDENTIALS_KEY)
        
        editor.apply()
    }
    
    fun saveCredentials(context: Context, email: String, password: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val editor = prefs.edit()
        
        try {
            val credentials = "$email:$password"
            val encrypted = encryptString(credentials)
            editor.putString(ENCRYPTED_CREDENTIALS_KEY, encrypted)
            editor.apply()
        } catch (e: Exception) {
            // If encryption fails, don't save credentials
            e.printStackTrace()
        }
    }
    
    fun getSavedCredentials(context: Context): Pair<String, String>? {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val encrypted = prefs.getString(ENCRYPTED_CREDENTIALS_KEY, null)
        
        return if (encrypted != null) {
            try {
                val decrypted = decryptString(encrypted)
                val parts = decrypted.split(":", limit = 2)
                if (parts.size == 2) {
                    Pair(parts[0], parts[1])
                } else {
                    null
                }
            } catch (e: Exception) {
                null
            }
        } else {
            null
        }
    }
    
    fun clearSavedCredentials(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val editor = prefs.edit()
        editor.remove(ENCRYPTED_CREDENTIALS_KEY)
        editor.apply()
    }
    
    private fun encryptString(input: String): String {
        val key = generateKey()
        val cipher = Cipher.getInstance("AES")
        cipher.init(Cipher.ENCRYPT_MODE, key)
        val encrypted = cipher.doFinal(input.toByteArray())
        return Base64.getEncoder().encodeToString(encrypted)
    }
    
    private fun decryptString(encrypted: String): String {
        val key = generateKey()
        val cipher = Cipher.getInstance("AES")
        cipher.init(Cipher.DECRYPT_MODE, key)
        val decoded = Base64.getDecoder().decode(encrypted)
        val decrypted = cipher.doFinal(decoded)
        return String(decrypted)
    }
    
    private fun generateKey(): SecretKey {
        // In a real app, you should use a more secure key generation method
        // This is a simplified version for demo purposes
        val key = "TextileAppSecretKey123456789012345678901234567890".toByteArray()
        return SecretKeySpec(key, "AES")
    }
    
    fun isPasswordSecure(password: String): Boolean {
        return password.length >= 8 && 
               password.any { it.isDigit() } && 
               password.any { it.isUpperCase() } && 
               password.any { it.isLowerCase() }
    }
    
    fun generateOtp(): String {
        return (100000..999999).random().toString()
    }
    
    fun isOtpExpired(otpTimestamp: Long, expiryMinutes: Int = 3): Boolean {
        val expiryTime = otpTimestamp + (expiryMinutes * 60 * 1000L)
        return System.currentTimeMillis() > expiryTime
    }
}
