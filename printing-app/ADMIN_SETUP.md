# Admin Setup and Usage Guide

## Overview
The printing application now supports user roles with admin functionality. Users can have either "user" (default) or "admin" roles.

## Features Added

### 1. User Role System
- **Default Role**: All new users get "user" role by default
- **Admin Role**: Special users with "admin" role can access admin dashboard
- **Role Field**: Added to User model with database column

### 2. Admin Dashboard
- **URL**: `/admin`
- **Access**: Only users with "admin" role
- **Features**:
  - View all orders in a comprehensive table
  - Statistics dashboard (total orders, active users, A4 orders, color orders)
  - Order details including customer info, contact details, and file information
  - Responsive design with modern UI

### 3. Navigation
- Admin users see an "Admin" link in the navbar
- Regular users see normal navigation
- Admin users are redirected to admin dashboard after login

## Setup Instructions

### 1. Create Admin User
To create an admin user for testing, visit:
```
http://localhost:8080/create-admin
```

This will create an admin user with:
- Email: `admin@printing.com`
- Password: `admin123`
- Role: `admin`

### 2. Database Migration
The application uses `spring.jpa.hibernate.ddl-auto=update`, so the new role field will be automatically added to the database when you restart the application.

### 3. Manual Admin Creation
You can also create an admin user manually by:
1. Register a normal user
2. Update the database directly:
```sql
UPDATE my_customer SET role = 'admin' WHERE email = 'your-email@example.com';
```

## Usage

### Admin Login
1. Go to login page
2. Use admin credentials (admin@printing.com / admin123)
3. You'll be automatically redirected to `/admin`

### Admin Dashboard Features
- **Statistics Cards**: Overview of total orders, users, and order types
- **Orders Table**: Complete list of all orders with details
- **Customer Information**: Name, email, phone, address
- **Order Details**: Paper size, quality, copies, color, layout
- **File Information**: Uploaded file names
- **Actions**: View, Edit, Delete buttons (placeholder for future functionality)

### Security
- Only users with "admin" role can access `/admin`
- Non-admin users trying to access admin page are redirected to login
- Session-based authentication maintained

## File Changes Made

### Backend Changes
1. **User.java**: Added role field with default "user"
2. **UserRepository.java**: Added findByRole method
3. **OrderRepository.java**: Added methods for better order querying
4. **AuthController.java**: Updated login to handle admin redirects
5. **OrderController.java**: Added admin page endpoint

### Frontend Changes
1. **admin.html**: Complete admin dashboard with modern UI
2. **navbar1.html**: Added admin link for admin users

## Future Enhancements
- Order status management (Pending, Processing, Completed)
- Order editing functionality
- User management for admins
- Order filtering and search
- Export functionality for orders
- Email notifications for order status changes 