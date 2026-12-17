
# Trainer Management System

## Project Overview

The Trainer Management System is a web-based application developed using Java, JSP, Servlets, JDBC, and MySQL.

It provides a centralized platform to manage trainer information with separate Admin and Trainer modules.

## Key Features

### Admin Module
- Admin Login
- Admin Dashboard
- Add Trainers
- View Trainer Records
- Update Trainer Details
- Delete Trainers
- Manage Trainer Information

### Trainer Module
- Trainer Registration
- Trainer Login
- Trainer Dashboard
- View Personal Profile
- Update Professional Details
- View Technical Skills
- View Experience and Qualification
- Logout

### Additional Features
- Role-Based Authentication
- Session Management
- Authentication Filters
- DAO and Service Layer Architecture
- Exception Handling
- Database Connectivity

## Technologies Used

- Java (JDK 22)
- JSP
- Servlets
- JDBC
- MySQL
- HTML5
- CSS3
- Apache Tomcat 9
- Eclipse IDE

## Project Architecture

The project follows a layered architecture.

1. Controller Layer
2. Service Layer
3. DAO Layer
4. Model Layer
5. Exception Handling Layer
6. Filter Layer
7. Bootstrap Layer

## Database Configuration

Database Name: `students_jfs58`

### Trainer Table

```sql
CREATE TABLE trainer (
    trainerId INT PRIMARY KEY AUTO_INCREMENT,
    trainerName VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    technicalSkills VARCHAR(255) NOT NULL,
    experience INT NOT NULL,
    password VARCHAR(100) NOT NULL,
    contactNumber VARCHAR(15) NOT NULL,
    qualification VARCHAR(100) NOT NULL,
    role VARCHAR(20) DEFAULT 'TRAINER'
);
```

## How to Run the Project

1. Install JDK 22.
2. Install Eclipse IDE.
3. Install Apache Tomcat 9.
4. Install MySQL Server and MySQL Workbench.
5. Import the project into Eclipse.
6. Configure Tomcat 9 in Eclipse.
7. Create the MySQL database.
8. Configure database credentials in `DBConnection.java`.
9. Run the project on the Tomcat server.

### Application URL

```text
http://localhost:8080/TrainerManagement/login.jsp
```

## User Roles

### Admin
- Access the Admin Dashboard.
- Manage trainer records.
- Add, update, view and delete trainers.

### Trainer
- Register and log in.
- Access the Trainer Dashboard.
- View and update profile information.

## Future Enhancements

- Course Management
- Batch Management
- Student Management
- Attendance Tracking
- Assignment Management
- Class Scheduling
- Announcements

## Project Information

**Project Name:** Trainer Management System

**Project Type:** Java Web Application

**Backend:** Java, JSP, Servlets, JDBC

**Frontend:** HTML, CSS

**Database:** MySQL

**Server:** Apache Tomcat 9

---

⭐ Developed as a Java Full Stack Web Development Project.
