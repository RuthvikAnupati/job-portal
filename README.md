# Job Portal – Backend Application

A Spring Boot-based backend application for a Job Portal, developed using a modular Maven project structure. This project currently implements the User Service with authentication, authorization, profile management, and administrative user management.

## Project Overview

The User Service manages user registration, login, authentication, profiles, and administrative operations.

The application uses JWT-based authentication and role-based access control to protect secured endpoints.

## Technologies Used

- **Java:** 25
- **Spring Boot:** 4.2.0
- **Spring Web MVC:** REST API development
- **Spring Data JPA:** Database operations
- **Spring Security:** Authentication and authorization
- **JWT (JSON Web Token):** Token-based authentication
- **BCrypt:** Password hashing
- **PostgreSQL:** Relational database
- **Maven:** Build and dependency management
- **Lombok:** Boilerplate code reduction
- **Postman:** API testing
- **Eclipse IDE:** Development environment

## Project Structure

```text
job-portal/
│
├── pom.xml
│
├── common-lib/
│   ├── pom.xml
│   └── src/
│       └── main/
│           └── java/
│               └── com/jobportal/common/
│                   ├── exception/
│                   ├── handler/
│                   └── response/
│
└── services/
    └── user-service/
        ├── pom.xml
        └── src/
            └── main/
                ├── java/
                │   └── com/jobportal/user/
                │       ├── config/
                │       ├── controller/
                │       ├── dto/
                │       ├── entity/
                │       ├── repository/
                │       ├── security/
                │       ├── service/
                │       └── UserServiceApplication.java
                │
                └── resources/
                    └── application.properties
```

## Implemented Features

### 1. User Registration

- Register new users.
- Validate user input.
- Prevent duplicate email registration.
- Hash passwords using BCrypt.
- Support JOB_SEEKER and EMPLOYER registration.
- Prevent public ADMIN registration.

### 2. User Login and JWT Authentication

- Authenticate users using email and password.
- Generate JWT tokens after successful login.
- Include user ID, email, and role in the JWT.
- Configure token expiration to 24 hours.
- Validate JWT tokens for protected endpoints.

### 3. Role-Based Authorization

Three user roles are supported:

- JOB_SEEKER
- EMPLOYER
- ADMIN

Admin endpoints are restricted


## API Testing Screenshots

### 1. User Signup
![User Signup Success](docs/USER%20SIGNUP-1.png)

### 2. User Login
![User Login Success](docs/USER%20LOGIN-1.png)

### 3. Get User Profile
![Get User Profile](docs/GET%20USER%20PROFILE-1.png)

### 4. Admin - Get All Users
![Admin Get All Users](docs/ADMIN%20GET%20ALL%20USER-1.png)

## Database ER Diagram

![Users Table ERD](docs/ERD-1.png)

## Postman Collection

The complete API collection is available here:

[Download Postman Collection](docs/J30C_TEST.postman_collection.json)
