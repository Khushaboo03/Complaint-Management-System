# Complaint Management System

A basic Complaint Management System developed using Java Servlets, JDBC, MySQL, HTML, CSS, and JavaScript. This project allows users to register complaints online and enables admins to view all complaints through a dashboard.

---

# Features

## User Module
- User Login
- Register Complaint
- Session Handling
- Logout

## Admin Module
- Admin Login
- View All Complaints
- Complaint Dashboard
- Logout

## Database
- Complaints stored in MySQL database
- JDBC connectivity

---

# Technologies Used

- HTML
- CSS
- JavaScript
- Java Servlets
- JDBC
- MySQL
- Apache Tomcat
- Eclipse IDE

---

# Project Structure

ComplaintSystem/
│
├── WebContent/
│   ├── index.html
│   ├── userLogin.html
│   ├── adminLogin.html
│   ├── css/
│   │    └── style.css
│   └── WEB-INF/
│        └── web.xml
│
├── src/
│   └── com.project/
│        ├── DBConnection.java
│        ├── UserLoginServlet.java
│        ├── AdminLoginServlet.java
│        ├── RegisterPageServlet.java
│        ├── AddComplaintServlet.java
│        ├── ViewComplaintServlet.java
│
└── lib/
     └── mysql-connector-j.jar

---

# Database Setup

## Create Database

```sql
CREATE DATABASE complaintdb;
USE complaintdb;