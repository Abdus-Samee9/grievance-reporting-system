# Grievance Reporting System

A web-based **Grievance Reporting System** developed using Java, JSP, Servlets, JDBC, and MySQL.

The system allows citizens to submit public service complaints and track their status. Officers can view complaints from their assigned wards, filter complaints, update complaint status, and maintain complaint update history.

This project was developed as a practical Java web application to understand how a real-world web application works using **Servlets, JSP, JDBC, MySQL, sessions, and the DAO design pattern**.

---

## Features

### Citizen

* Register a new account
* Login and logout
* Secure password hashing
* Submit a complaint
* Select complaint category
* Add complaint description
* Enter complaint location
* Select ward
* View submitted complaints
* View complaint details
* Track complaint status
* View complaint update history

### Officer

* Officer login
* Officer-specific dashboard
* View complaints from assigned ward
* Filter complaints by status
* Filter complaints by category
* View complaint details
* View citizen information
* Update complaint status
* Add remarks while updating complaints
* View complaint update history
* Logout

---

## Complaint Status

When a citizen submits a complaint, its initial status is:

```text
PENDING
```

An officer can update the complaint status based on its progress.

Example statuses:

```text
PENDING
IN_PROGRESS
RESOLVED
REJECTED
```

Every status update is stored in the complaint history.

---

## Technologies Used

* **Java**
* **JSP**
* **Servlets**
* **JDBC**
* **MySQL**
* **HTML5**
* **CSS3**
* **JavaScript**
* **Apache Tomcat**
* **Eclipse IDE**
* **Git & GitHub**

---

## Project Architecture

The project follows a simple layered architecture using the DAO pattern.

```text
Browser
   ↓
JSP Pages
   ↓
Servlets
   ↓
DAO Interface
   ↓
DAO Implementation
   ↓
JDBC
   ↓
MySQL Database
```

### Main Components

```text
Model
   ↓
DAO
   ↓
DAO Implementation
   ↓
Database
```

Servlets handle requests from users, DAO classes handle database operations, model classes represent application data, and utility classes provide common functionality such as database connections and password handling.

---

## Project Structure

The project is created as an **Eclipse Dynamic Web Project**.

```text
GRS
│
├── Java Resources
│   └── src
│       └── com.grs
│           │
│           ├── dao
│           │   ├── UserDAO.java
│           │   ├── ComplaintDAO.java
│           │   └── ...
│           │
│           ├── daoimpl
│           │   ├── UserDAOImpl.java
│           │   ├── ComplaintDAOImpl.java
│           │   └── ...
│           │
│           ├── model
│           │   ├── User.java
│           │   ├── Complaint.java
│           │   └── ComplaintUpdate.java
│           │
│           ├── servlet
│           │   └── Servlet classes
│           │
│           └── utils
│               ├── DBConnectionUtils.java
│               └── PasswordUtils.java
│
├── WebContent
│   │
│   ├── login.jsp
│   ├── register.jsp
│   │
│   ├── citizen
│   │   └── ...
│   │
│   ├── officer
│   │   └── ...
│   │
│   └── WEB-INF
│       └── web.xml
│
└── README.md
```

> The exact folder and package names may vary depending on the Eclipse project configuration.

---

## Database

The application uses **MySQL** as the database.

### Database Name

```sql
CREATE DATABASE grievance_db;
```

### Main Tables

The application uses three main tables:

```text
users
complaints
complaint_updates
```

### Users Table

Stores citizen and officer information.

```text
users
├── id
├── name
├── email
├── password
├── role
└── ward
```

### Complaints Table

Stores complaints submitted by citizens.

```text
complaints
├── id
├── user_id
├── category
├── description
├── location
├── ward
├── status
└── created_at
```

### Complaint Updates Table

Stores the history of complaint status changes.

```text
complaint_updates
├── id
├── complaint_id
├── remark
├── updated_by
├── status_at_update
└── updated_at
```

The tables use relationships through foreign keys.

```text
users
  │
  │ user_id
  ↓
complaints
  │
  │ complaint_id
  ↓
complaint_updates
```

---

## Authentication and Authorization

The application uses **HTTP sessions** to maintain the logged-in user's information.

After successful login:

```text
Login
  ↓
Validate Email & Password
  ↓
Create Session
  ↓
Check User Role
  ↓
┌─────────────────┐
│                 │
Citizen         Officer
│                 │
↓                 ↓
Citizen        Officer
Dashboard      Dashboard
```

Different pages are protected according to the user's role.

For example:

```java
if (session == null || !"OFFICER".equals(session.getAttribute("userRole"))) {
    response.sendRedirect("../login.jsp");
    return;
}
```

This prevents unauthorized users from accessing officer-only pages.

---

## Password Security

Passwords are not stored directly as plain text.

During registration:

```text
User Password
      ↓
Password Hashing
      ↓
Hashed Password
      ↓
MySQL
```

During login:

```text
Entered Password
      ↓
Password Verification
      ↓
Stored Password Hash
      ↓
Login Result
```

The project uses a `PasswordUtils` class to handle password hashing and password verification.

---

## DAO Pattern

Database operations are separated from servlet logic using the DAO pattern.

For example:

```text
Servlet
   ↓
UserDAO
   ↓
UserDAOImpl
   ↓
JDBC
   ↓
MySQL
```

For complaints:

```text
Servlet
   ↓
ComplaintDAO
   ↓
ComplaintDAOImpl
   ↓
JDBC
   ↓
MySQL
```

This makes the application easier to maintain and keeps database-related code separate from request-handling code.

---

## Complaint Management Flow

```text
Citizen
   ↓
Login
   ↓
Citizen Dashboard
   ↓
File Complaint
   ↓
Complaint Stored
   ↓
Status = PENDING
   ↓
Officer
   ↓
View Complaint
   ↓
Update Status
   ↓
Add Remark
   ↓
Complaint History Updated
   ↓
Citizen Can Track Status
```

---

## Database Transaction

When an officer updates a complaint, two database operations are performed:

1. Update the complaint status.
2. Insert a record into `complaint_updates`.

These operations are handled inside a database transaction.

```text
Start Transaction
       ↓
Update Complaint Status
       ↓
Insert Complaint Update
       ↓
Both Successful?
    ↙        ↘
  YES         NO
   ↓           ↓
 COMMIT      ROLLBACK
```

This helps maintain database consistency.

---

## JDBC

The project uses JDBC for communicating with MySQL.

Database operations use `PreparedStatement`, for example:

```java
PreparedStatement ps = con.prepareStatement(sql);
ps.setString(1, email);
ResultSet rs = ps.executeQuery();
```

Using `PreparedStatement` also helps protect database operations against SQL injection.

---

## `web.xml`

This project uses the traditional Java web application configuration with:

```text
WEB-INF/web.xml
```

The `web.xml` file is used for web application configuration such as servlet mappings and other deployment settings.

---

## How to Run the Project

### Requirements

Install the following:

* JDK
* Eclipse IDE
* Apache Tomcat
* MySQL Server
* MySQL Connector/J

---

### 1. Import the Project into Eclipse

Open Eclipse and import the project as a Dynamic Web Project.

Make sure the project is configured with the correct JDK and Apache Tomcat server.

---

### 2. Configure MySQL

Create the database:

```sql
CREATE DATABASE grievance_db;
```

Then create the required tables using the SQL script included with the project.

---

### 3. Configure Database Connection

Open:

```text
DBConnectionUtils.java
```

Configure your MySQL connection details.

Example:

```java
String URL = "jdbc:mysql://localhost:3306/grievance_db";
String USERNAME = "root";
String PASSWORD = "your_password";
```

Use your own MySQL username and password.

**Do not upload your actual database password to GitHub.**

---

### 4. Configure MySQL Connector

Make sure the MySQL Connector/J `.jar` file is available in the project.

It may be placed inside:

```text
WebContent
└── WEB-INF
    └── lib
        └── mysql-connector-j.jar
```

The exact location can depend on your Eclipse project configuration.

---

### 5. Configure Apache Tomcat

Add Apache Tomcat to Eclipse:

```text
Window
→ Preferences
→ Server
→ Runtime Environments
```

Add your installed Tomcat version and associate it with the project.

---

### 6. Run the Application

Right-click the project:

```text
Run As
→ Run on Server
```

Select Apache Tomcat and start the application.

Then open the application in your browser.

Example:

```text
http://localhost:8080/GRS/
```

The exact URL depends on your project name and Tomcat configuration.

---

## Testing

The DAO classes can also be tested separately using Java test classes.

For example, user registration can be tested using:

```java
UserDAOImpl dao = new UserDAOImpl();

User user = new User();

user.setName("Test User");
user.setEmail("test@gmail.com");
user.setPassword("123456");
user.setRole("CITIZEN");
user.setWard("Ward-1");

boolean result = dao.register(user);

if (result) {
    System.out.println("Registration Successful");
} else {
    System.out.println("Registration Failed");
}
```

Complaint functionality can also be tested using `ComplaintDAOImpl`.

This helped verify database operations before integrating them with the JSP and Servlet pages.

---

## Key Concepts Used

This project provided practical experience with:

* Core Java
* Object-Oriented Programming
* JDBC
* MySQL
* SQL
* CRUD operations
* PreparedStatement
* ResultSet
* SQL JOIN
* DAO Design Pattern
* JSP
* Servlets
* Session Management
* Authentication
* Authorization
* Password Hashing
* Exception Handling
* Database Transactions
* Commit and Rollback
* Foreign Key Relationships
* MVC-style application structure
* Apache Tomcat
* Git and GitHub

---

## Future Improvements

The project can be extended with features such as:

* Admin dashboard
* Email notifications
* SMS notifications
* Complaint image upload
* Complaint priority
* Search and pagination
* Google Maps integration
* Password reset
* Better reporting and analytics
* REST API
* React.js frontend
* Spring Boot backend
* JWT authentication
* Cloud deployment

---

## Author

**Abdus Samee**

Java Backend Developer

Interested in building backend applications using Java, JDBC, Servlets, JSP, Spring Boot, REST APIs, and relational databases.

---

## License

This project was developed for educational and portfolio purposes.
