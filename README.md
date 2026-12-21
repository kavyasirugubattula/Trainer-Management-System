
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

## 1. Project Overview

The Trainer Management System is a Java Full Stack Web Development project designed to manage trainer information efficiently. The application provides separate functionalities for Admin and Trainer users.

The Admin can manage trainer records, including adding, viewing, updating, and deleting trainer details. Trainers can register, log in, view their dashboard, and manage their professional information.

The project is developed using Java, JSP, Servlets, JDBC, and MySQL. It follows a layered architecture to maintain proper separation between the presentation, business logic, and database operations.

---

## 2. Problem Statement

Managing trainer information manually can be time-consuming and difficult. Maintaining records in physical files or spreadsheets may lead to data duplication, errors, and difficulties in updating information.

There is a need for a centralized web-based application that allows administrators to manage trainer records and trainers to maintain their professional details securely.

The Trainer Management System provides a centralized platform to simplify trainer information management.

---

## 3. Project Objectives

- To develop a centralized trainer management application.
- To provide separate login access for Admin and Trainers.
- To allow Admin to add, view, update, and delete trainer records.
- To allow Trainers to register and log in.
- To enable Trainers to manage their professional information.
- To maintain trainer details in a MySQL database.
- To implement session management and role-based authentication.
- To provide a user-friendly interface.

---

## 4. Admin Module

The Admin module is responsible for managing trainer information.

### Admin Functionalities

- Admin Login
- Admin Dashboard
- Add New Trainer
- View All Trainers
- Update Trainer Details
- Delete Trainer Records
- Manage Trainer Information
- Logout

### Admin Workflow

1. Admin logs in using admin credentials.
2. Admin is redirected to the Admin Dashboard.
3. Admin can manage trainer records.
4. Admin can add new trainers.
5. Admin can view, update, and delete trainer details.
6. Admin can log out securely.

---

## 5. Trainer Module

The Trainer module allows trainers to register and manage their professional information.

### Trainer Functionalities

- Trainer Registration
- Trainer Login
- Trainer Dashboard
- View Profile
- Edit Profile
- Update Technical Skills
- Update Experience
- Update Qualification
- Logout

### Trainer Workflow

1. A new trainer registers by providing personal and professional details.
2. The trainer logs in using registered credentials.
3. The trainer is redirected to the Trainer Dashboard.
4. The trainer can view their profile information.
5. The trainer can update professional details.
6. The trainer can log out securely.

---

## 6. Key Features

- Role-Based Login System
- Separate Admin and Trainer Modules
- Trainer Registration
- Secure Session Management
- Admin Dashboard
- Trainer Dashboard
- Add, View, Update, and Delete Trainer Records
- Trainer Profile Management
- MySQL Database Connectivity
- Authentication Filter
- Exception Handling
- Layered Architecture

---

## 7. Technologies Used

| Technology | Purpose |
|---|---|
| HTML | Structure of web pages |
| CSS | Styling and design |
| JSP | Presentation Layer |
| Java | Backend Programming |
| Servlets | Request Handling |
| JDBC | Database Connectivity |
| MySQL | Database Management |
| Apache Tomcat 9 | Server |
| Eclipse IDE | Development Environment |
| JDK 22 | Java Development Kit |

---

## 8. Project Architecture

The project follows a layered architecture to separate different responsibilities.

### Architecture Flow

Browser → JSP → Controller Servlets → Service Layer → DAO Layer → MySQL Database

### Package Structure

**1. Model Layer**

Contains Java classes that represent trainer information.

**2. Controller Layer**

Contains Servlets that handle incoming HTTP requests and responses.

**3. Service Layer**

Contains business logic and validation.

**4. DAO Layer**

Handles database operations using JDBC.

**5. Exception Layer**

Contains custom exception classes for handling application errors.

**6. Utility Layer**

Contains the DBConnection class to establish database connectivity.

**7. Filter Layer**

Contains AuthenticationFilter to restrict unauthorized access based on user roles.

**8. Bootstrap Layer**

Contains AdminBootstrap to initialize the Admin account in the database.

---

## 9. Database Design

### Database Name

`students_jfs58`

### Table Name

`trainer`

### Table Columns

| Column Name | Data Type | Description |
|---|---|---|
| trainerId | INT | Primary Key |
| trainerName | VARCHAR(100) | Trainer Name |
| email | VARCHAR(100) | Email Address |
| technicalSkills | VARCHAR(255) | Technical Skills |
| experience | INT | Years of Experience |
| password | VARCHAR(100) | Login Password |
| contactNumber | VARCHAR(15) | Contact Number |
| qualification | VARCHAR(100) | Educational Qualification |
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

## 10. Project Documentation

The complete project documentation explains the project overview, objectives, modules, technologies, architecture, and implementation details.

**Documentation Link:**

[Click Here to View Project Documentation](https://docs.google.com/document/d/1oF7OjStQmhjl5VepjylK-Ft1bBI1-Txk/edit)

---

## 11. Project Presentation and Video

### Project PPT

[Click Here to View Project Presentation](https://docs.google.com/presentation/d/1XtKntln2OEo7I99AipBxUhr5csfviqIy/edit?slide=id.p1#slide=id.p1)

### PPT Sharing Link

[Click Here to Open PPT Sharing Link](https://docs.google.com/presentation/d/1XtKntln2OEo7I99AipBxUhr5csfviqIy/edit?usp=sharing&ouid=107387481267746640923&rtpof=true&sd=true)

### Project Demonstration Video

[Click Here to Watch Project Demonstration Video](https://drive.google.com/file/d/1ZJo91E5hDW5Chz8RhUHuWojCIgJ3PNwe/view)

---

## 12. Installation and Setup

### Prerequisites

- Java JDK 22
- Eclipse IDE
- Apache Tomcat 9
- MySQL Server
- MySQL Workbench

### Steps to Run the Project

1. Install Java JDK and configure the environment variables.
2. Install Eclipse IDE.
3. Configure Apache Tomcat 9 in Eclipse.
4. Import the Trainer Management System project into Eclipse.
5. Create the MySQL database using the provided SQL query.
6. Configure database credentials in the DBConnection.java file.
7. Add the MySQL Connector/J library to the project.
8. Run the project on the Apache Tomcat server.
9. Open the application in the browser.

### Application URL

```text
http://localhost:8080/TrainerManagement/login.jsp
```

---

## 13. Future Enhancements

The following features can be added in future versions:

- Course Management
- Batch Management
- Student Management
- Attendance Management
- Assignment Management
- Class Scheduling
- Announcements

---

## 14. Conclusion

The Trainer Management System provides an efficient and centralized platform for managing trainer information.

The project demonstrates the implementation of Java Full Stack Web Development concepts such as JSP, Servlets, JDBC, MySQL, session management, authentication filters, exception handling, and layered architecture.

It simplifies trainer record management and provides separate functionalities for Admin and Trainers.

---

### Developed By

**Kavya Sirugubattula**

Java Full Stack Web Development Project
