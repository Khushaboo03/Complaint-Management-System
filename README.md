# 🚀 Complaint Management System

A **web-based Complaint Management System** developed using **Java Servlets, JDBC, MySQL, HTML, CSS, and JavaScript**.  
This project allows users to register complaints online and enables administrators to manage and view complaints through an attractive dashboard.

---

# 📌 Features

## 👤 User Module
- 🔐 User Login
- 📝 Register Complaint
- 📂 Complaint Submission
- 🚪 Logout Functionality
- 🔒 Session Handling

---

## 🛠️ Admin Module
- 🔐 Admin Login
- 📊 View All Complaints
- 📋 Complaint Dashboard
- 🚪 Logout Functionality

---

## 💾 Database Features
- 🗄️ MySQL Database Integration
- 🔗 JDBC Connectivity
- 📌 Permanent Complaint Storage

---

# 🧰 Technologies Used

| Technology | Purpose |
|---|---|
| 🌐 HTML | Frontend Structure |
| 🎨 CSS | Styling & UI |
| ⚡ JavaScript | Frontend Interaction |
| ☕ Java Servlets | Backend Logic |
| 🔗 JDBC | Database Connectivity |
| 🗄️ MySQL | Data Storage |
| 🖥️ Apache Tomcat | Server |
| 💻 Eclipse IDE | Development Environment |

---

# 📂 Project Structure

```text
Complaint-Management-System-Servlet/
│
├── WebContent/
│   │
│   ├── index.html
│   ├── userLogin.html
│   ├── adminLogin.html
│   │
│   ├── css/
│   │     └── style.css
│   │
│   └── WEB-INF/
│         ├── web.xml
│         └── lib/
│              └── mysql-connector-j.jar
│
├── src/
│   └── com.project/
│         ├── DBConnection.java
│         ├── UserLoginServlet.java
│         ├── AdminLoginServlet.java
│         ├── RegisterPageServlet.java
│         ├── AddComplaintServlet.java
│         ├── ViewComplaintServlet.java
│
└── README.md
```

---

# ⚙️ Database Setup

## ✅ Step 1: Create Database

```sql
CREATE DATABASE complaintdb;
USE complaintdb;
```

---

## ✅ Step 2: Create Complaints Table

```sql
CREATE TABLE complaints (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    issue TEXT
);
```

---

# 🔗 MySQL Configuration

Update database credentials inside:

```java
DBConnection.java
```

Example:

```java
con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/complaintdb",
    "root",
    "your_password"
);
```

---

# 📦 Add MySQL Connector

Download MySQL Connector:

🔗 https://dev.mysql.com/downloads/connector/j/

Place:

```text
mysql-connector-j.jar
```

inside:

```text
WebContent/WEB-INF/lib/
```

---

# ▶️ How to Run Project

## ✅ Step 1
Import project into **Eclipse IDE**

---

## ✅ Step 2
Configure **Apache Tomcat Server**

---

## ✅ Step 3
Add **MySQL Connector JAR**

---

## ✅ Step 4
Create Database and Table in MySQL

---

## ✅ Step 5
Run project on server

---

# 🌐 Open in Browser

```text
http://localhost:8080/ComplaintSystem/
```

---

# 🔑 Admin Credentials

| Username | Password |
|---|---|
| `admin` | `1234` |

---

# 🔄 Project Flow

```text
User Login
    ↓
Register Complaint
    ↓
Servlet Processing
    ↓
JDBC Connectivity
    ↓
MySQL Database
    ↓
Admin Dashboard
```

---

# 📡 Data Flow Architecture

```text
Frontend (HTML/CSS)
        ↓
Java Servlets
        ↓
JDBC
        ↓
MySQL Database
```

---

# 🧠 Concepts Used

- ✅ Java Servlets
- ✅ JDBC Connectivity
- ✅ Session Management
- ✅ Servlet Mapping
- ✅ PreparedStatement
- ✅ Dynamic HTML Generation
- ✅ CRUD Operations
- ✅ MVC-Based Flow

---

# 🔒 Security Features

- 🔐 Session-based Authentication
- 🛡️ PreparedStatement to prevent SQL Injection
- 🚪 Secure Logout Handling

---

# 📸 Output Screens

- 🏠 Home Page
- 👤 User Login Page
- 📝 Complaint Registration Form
- 👨‍💼 Admin Dashboard
- 📊 Complaint Table View

---

# 🚀 Future Enhancements

- 📧 Email Notifications
- 📱 Responsive Mobile UI
- 📌 Complaint Status Tracking
- 👥 User Registration Module
- 📎 File Upload Support

---

# 👨‍💻 Author

Developed as a **real-world problem-solving mini project** using **Java Servlet Technology and MySQL Database**.

---

# ⭐ If You Like This Project

Give this repository a ⭐ on GitHub.
