# Student Management System

## 📌 Project Overview

The **Student Management System** is a web-based application developed using Java Servlets, JSP, and MySQL. It is designed to simplify student record management and fee payment tracking.

The application provides two types of user access: Admin and Student.

The Admin can log in using admin credentials and perform CRUD (Create, Read, Update, Delete) operations on student details. Students can log in using their individual credentials to view their fee receipts and complete payment history.

All student information, login credentials, fee details, and payment records are stored in a MySQL database.

## ✨ Features

### 1. Admin Module
- Admin login using valid credentials.
- Admin dashboard.
- Add new student details.
- View all registered students.
- Update existing student information.
- Delete student records.
- Manage student fee details.

### 2. Student Module
- Student login using individual credentials.
- Student dashboard.
- View personal profile details.
- View fee receipts.
- View previous fee payment history.
- Check payment status.

### 3. Fee Management
- Maintain student fee records.
- Store fee payment details.
- Generate and display fee receipts.
- Track previous payment transactions.
- Retrieve fee history from the database.

### 4. Database Management
- Store admin and student login credentials.
- Maintain student information.
- Store fee payment records.
- Maintain payment history.
- Perform database operations using JDBC.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Java Servlets | Request handling and business logic |
| JSP | Frontend and dynamic web pages |
| HTML | Web page structure |
| CSS | Styling and design |
| JavaScript | Client-side validation |
| JDBC | Database connectivity |
| MySQL | Database management |
| Apache Tomcat | Web application server |
| Eclipse IDE | Development environment |

## 🏗️ Application Architecture

The application follows a **Three-Tier Architecture**:

1. **Presentation Layer:** JSP, HTML, CSS, and JavaScript.
2. **Business Logic Layer:** Java Servlets.
3. **Data Access Layer:** JDBC and MySQL database.

**Application Flow:**

Browser → JSP Pages → Java Servlets → JDBC → MySQL Database

## 🗄️ Database Details

**Database Name:** `student_management`

The database contains the following tables:

1. **Admin:** Stores administrator login credentials.
2. **Students:** Stores student details and login credentials.
3. **Fees:** Stores student fee information.
4. **Fee Payments:** Maintains individual payment transactions and receipt details.

## ⚙️ Installation and Setup

### Prerequisites
- JDK 8 or above
- Eclipse IDE
- Apache Tomcat Server
- MySQL Server
- MySQL Connector/J

### Steps to Run the Project

1. Clone or download the project from GitHub.
2. Import the project into Eclipse IDE.
3. Configure Apache Tomcat Server.
4. Start MySQL Server.
5. Create the database named `student_management`.
6. Execute the SQL file to create the required tables.
7. Add MySQL Connector/J to the project dependencies.
8. Configure database connection details.
9. Deploy the application on Apache Tomcat Server.
10. Open the application in your web browser.

## 🔐 Security Features

- Separate login authentication for Admin and Students.
- Session management using HttpSession.
- Role-based access control.
- Secure password storage using password hashing.
- PreparedStatement to prevent SQL injection.
- Students can access only their own fee records.

## 🔄 Application Workflow

1. Admin logs in using valid admin credentials.
2. Admin accesses the dashboard.
3. Admin can add, view, update, and delete student details.
4. Student information is stored in the MySQL database.
5. Students log in using their respective credentials.
6. Students access their personal dashboard.
7. Students can view their fee receipts and payment history.
8. All records are retrieved from the MySQL database using JDBC.

## 🎯 Project Objective

The main objective of this project is to develop a centralized Student Management System that simplifies student information management and fee tracking. It provides administrators with an efficient way to manage student records while allowing students to conveniently access their fee receipts and payment history.

## 👨‍💻 Project Information

- **Project Name:** Student Management System
- **Architecture:** Three-Tier Architecture
- **Backend:** Java Servlets
- **Frontend:** JSP, HTML, CSS, JavaScript
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **Server:** Apache Tomcat
- **IDE:** Eclipse
