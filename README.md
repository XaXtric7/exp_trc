# Textile Hub - Modern Login System

A modern, minimalistic Android application built with Jetpack Compose for textile business management. This app features a secure login system with multiple authentication methods and role-based access control.

## Features

### 🔐 Authentication System

- **Mobile + OTP Login**: Primary authentication method using mobile number and OTP
- **Email + Password Login**: Alternative authentication method
- **Role-based Access**: Support for Admin, Staff, and Customer roles
- **Secure Session Management**: Automatic session timeout and secure token handling

### 🎨 Modern UI/UX

- **Minimalistic Design**: Clean, modern interface with lighter color scheme
- **Textile-themed Branding**: Custom color palette inspired by textile industry
- **Responsive Layout**: Optimized for mobile and tablet devices
- **Material Design 3**: Latest Material Design components and theming

### 🛡️ Security Features

- **Password Encryption**: SHA-256 hashing for secure password storage
- **OTP Expiry**: 3-minute OTP validity for enhanced security
- **Session Timeout**: Automatic logout after 30 minutes of inactivity
- **Input Validation**: Comprehensive validation for all user inputs
- **Secure Storage**: Encrypted credential storage for "Remember Me" functionality

### 📱 User Roles & Dashboards

#### Admin Dashboard

- User Management
- Inventory Control
- Order Management
- Analytics & Reports
- System Settings

#### Staff Dashboard

- Add Orders
- Inventory Updates
- Customer Details
- Order Status Tracking

#### Customer Dashboard

- Product Catalog
- Order History
- Order Tracking
- Profile Settings

## Technical Implementation

### Architecture

- **MVVM Pattern**: Clean separation of concerns
- **Jetpack Compose**: Modern declarative UI framework
- **Repository Pattern**: Centralized data management
- **Coroutines**: Asynchronous operations and network calls

### Key Components

- `LoginScreen`: Main authentication interface
- `DashboardScreen`: Role-based dashboard after login
- `AuthRepository`: Authentication logic and data management
- `ValidationUtils`: Input validation and sanitization
- `SecurityUtils`: Encryption, session management, and security features

### Test Coverage

The application includes comprehensive test cases covering:

- Valid/Invalid login scenarios
- Input validation
- Security measures (SQL injection prevention)
- Error handling
- Session management

## Demo Credentials

### Admin Access

- **Mobile**: 9876543210
- **Email**: admin@textile.com
- **Password**: admin123

### Staff Access

- **Mobile**: 9876543211
- **Email**: staff@textile.com
- **Password**: staff123

### Customer Access

- **Mobile**: 9876543212
- **Email**: customer@textile.com
- **Password**: customer123

## Getting Started

1. **Clone the repository**

   ```bash
   git clone <repository-url>
   cd textile-hub
   ```

2. **Open in Android Studio**

   - Open the project in Android Studio
   - Sync the project with Gradle files

3. **Build and Run**
   - Connect an Android device or start an emulator
   - Click the "Run" button or use `Ctrl+R`

## Requirements Met

### ✅ Login Page Requirements

- [x] Mobile Number + OTP authentication
- [x] Email + Password authentication
- [x] Clean, textile-themed UI design
- [x] Input validation (10-digit mobile, email format, 6+ char password)
- [x] Error handling with appropriate messages
- [x] Secure password encryption
- [x] OTP expiry (3 minutes)
- [x] Session timeout (30 minutes)
- [x] Role-based access control

### ✅ Test Cases Implemented

- [x] TC01: Valid Login
- [x] TC02: Invalid Username
- [x] TC03: Invalid Password
- [x] TC04: Empty Fields
- [x] TC05: Whitespace Input
- [x] TC06: Case Sensitivity
- [x] TC16: SQL Injection Prevention
- [x] TC18: Error Message Handling

## Future Enhancements

- [ ] Social Media Login (Google, Facebook)
- [ ] Biometric Authentication (Fingerprint/Face ID)
- [ ] CAPTCHA for brute force protection
- [ ] Password expiry and reset functionality
- [ ] Multi-device login management
- [ ] Real-time notifications
- [ ] Offline mode support

## Technologies Used

- **Kotlin**: Programming language
- **Jetpack Compose**: UI framework
- **Material Design 3**: Design system
- **Coroutines**: Asynchronous programming
- **SharedPreferences**: Local data storage
- **SHA-256**: Password hashing
- **AES Encryption**: Secure credential storage

## License

This project is developed for educational and demonstration purposes.

---

**Textile Hub** - Your Fashion Partner 🧵
