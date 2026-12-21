
# Trainer Management System

### Java Full Stack Web Development Project

**Developed By:** Kavya Sirugubattula

---

## Table of Contents

1. [Project Overview](#project-overview)
2. [Problem Statement](#problem-statement)
3. [Project Objectives](#project-objectives)
4. [Admin Module](#admin-module)
5. [Trainer Module](#trainer-module)
6. [Key Features](#key-features)
7. [Technologies Used](#technologies-used)
8. [Project Architecture](#project-architecture)
9. [Database Design](#database-design)
10. [Project Documentation](#project-documentation)
11. [Project Presentation and Video](#project-presentation-and-video)
12. [Installation and Setup](#installation-and-setup)
13. [Future Enhancements](#future-enhancements)
14. [Conclusion](#conclusion)

---

## Project Overview

The Trainer Management System is a Java Full Stack web application developed to manage trainer information efficiently.

The application provides two types of users: Admin and Trainer. Admin can manage trainer records, while trainers can register, log in, view their profiles, and update their professional details.

The project is developed using Java, JSP, Servlets, JDBC, and MySQL.

---

## Problem Statement

Managing trainer information manually can create difficulties such as:

- Maintaining scattered trainer records.
- Difficulty updating trainer information.
- Unauthorized access to trainer details.
- Lack of a centralized management system.
- Time-consuming manual record management.

This project provides a centralized platform to overcome these problems.

---

## Project Objectives

- To maintain trainer information in a centralized database.
- To provide secure login for Admin and Trainers.
- To allow Admin to add, view, update, and delete trainer records.
- To allow trainers to manage their professional information.
- To improve data management and accessibility.

---

## Admin Module

The Admin module provides complete control over trainer management.

### Admin Functionalities

- Admin Login
- Admin Dashboard
- Add New Trainer
- View All Trainers
- Update Trainer Details
- Delete Trainer Details
- Manage Trainer Information
- Admin Logout

### Admin Workflow

1. Admin enters login credentials.
2. The system validates the credentials.
3. Admin is redirected to the dashboard.
4. Admin can add new trainers.
5. Admin can view all trainer records.
6. Admin can update or delete trainer details.
7. Admin can log out securely.

### Admin Access

Admin login provides access to the administrative functionalities of the application.

---

## Trainer Module

The Trainer module allows trainers to access and manage their own information.

### Trainer Functionalities

- Trainer Registration
- Trainer Login
- Trainer Dashboard
- View Profile
- Update Professional Details
- View Technical Skills
- View Experience
- View Qualification
- Trainer Logout

### Trainer Workflow

1. Trainer registers with the required information.
2. Trainer logs in using registered credentials.
3. The system validates the login details.
4. Trainer accesses the dashboard.
5. Trainer can view their profile.
6. Trainer can update professional information.
7. Trainer can log out.

---

## Key Features

- Role-Based Login
- Admin and Trainer Modules
- Trainer Registration
- CRUD Operations
- Session Management
- Authentication Filters
- Database Connectivity
- Exception Handling
- Layered Architecture
- Profile Management

---

## Technologies Used

| Category | Technologies |
|---|---|
| Frontend | HTML, CSS, JSP |
| Backend | Java, Servlets |
| Database Connectivity | JDBC |
| Database | MySQL |
| Server | Apache Tomcat 9 |
| IDE | Eclipse IDE |
| JDK | Java JDK 22 |

---

## Project Architecture

The project follows a layered architecture.

### Application Flow

**Browser → JSP Pages → Controller (Servlets) → Service Layer → DAO Layer → MySQL Database**

### Layers Description

**1. JSP Layer**

Displays the user interface and dynamic web pages.

**2. Controller Layer**

Servlets handle incoming HTTP requests and control application flow.

**3. Service Layer**

Contains the application business logic.

**4. DAO Layer**

Performs database operations using JDBC.

**5. Model Layer**

Contains Java classes representing application data.

**6. Exception Layer**

Handles application errors and exceptions.

**7. Filter**

Supports authentication and access control.

---

## Database Design

**Database Name:** `students_jfs58`

**Table Name:** `trainer`

### Trainer Table Structure

| Column | Data Type | Description |
|---|---|---|
| trainerId | INT | Primary Key, Auto Increment |
| trainerName | VARCHAR(100) | Trainer Name |
| email | VARCHAR(100) | Unique Email |
| technicalSkills | VARCHAR(255) | Technical Skills |
| experience | INT | Experience |
| password | VARCHAR(100) | Password |
| contactNumber | VARCHAR(15) | Contact Number |
| qualification | VARCHAR(100) | Qualification |
| role | VARCHAR(20) | User Role |

### SQL Query

```sql
CREATE DATABASE students_jfs58;

USE students_jfs58;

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

---

## Project Documentation

Click the link below to open the detailed project documentation.

### [📄 Click Here – Trainer Management System Documentation](https://docs.google.com/document/d/1oF7OjStQmhjl5VepjylK-Ft1bBI1-Txk/edit)

The documentation link contains the detailed project document provided separately.

---

## Project Presentation and Video

### PowerPoint Presentation

[📊 Click Here – View Trainer Management System PPT](https://docs.google.com/presentation/d/1XtKntln2OEo7I99AipBxUhr5csfviqIy/edit?slide=id.p1#slide=id.p1)

[📥 Click Here – Open PPT Sharing Link](https://docs.google.com/presentation/d/1XtKntln2OEo7I99AipBxUhr5csfviqIy/edit?usp=sharing&ouid=107387481267746640923&rtpof=true&sd=true)

### Project Demonstration Video

[🎥 Click Here – Project Demonstration Video](https://docs.google.com/presentation/d/1XtKntln2OEo7I99AipBxUhr5csfviqIy/edit?usp=sharing&ouid=107387481267746640923&rtpof=true&sd=true)

---

## Installation and Setup

### Prerequisites

Install the following software before running the project:

- Java JDK 22
- Eclipse IDE
- Apache Tomcat 9
- MySQL Server
- MySQL Workbench

### Steps to Run the Project

1. Install Java JDK 22.
2. Install Eclipse IDE.
3. Configure Apache Tomcat 9 in Eclipse.
4. Install MySQL Server and MySQL Workbench.
5. Import the Trainer Management System project into Eclipse.
6. Create the database `students_jfs58`.
7. Execute the required SQL queries.
8. Configure database credentials in `DBConnection.java`.
9. Run the project using the Tomcat server.

### Application URL

```text
http://localhost:8080/TrainerManagement/login.jsp
```

---

## Future Enhancements

The following features can be added in future versions:

- Course Management
- Batch Management
- Student Management
- Attendance Tracking
- Assignment Management
- Class Scheduling
- Announcements

---

## Conclusion

The Trainer Management System provides a centralized platform for managing trainer information. It simplifies trainer management through Admin and Trainer modules and uses Java Full Stack technologies with MySQL database connectivity.

The project improves the process of maintaining trainer records and provides separate functionalities for Admin and Trainers.

---

## Developed By

**Kavya Sirugubattula**

Java Full Stack Web Development Project
