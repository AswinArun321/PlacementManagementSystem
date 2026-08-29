# Placement Management System

A Java Swing desktop application for managing college placement activities such as students, companies, jobs, applications, and interviews.

## Features

- Admin login
- Student management
- Company management
- Job management
- Application management
- Interview management
- MySQL database connectivity

## Technologies

- Java
- Java Swing
- MySQL
- JDBC
- NetBeans
- Apache Ant

## Project Structure

```text
PlacementManagementSystem/
├── src/
│   └── placementmanagement/
│       ├── LoginForm.java
│       ├── Dashboard.java
│       ├── StudentForm.java
│       ├── CompanyForm.java
│       ├── JobForm.java
│       ├── ApplicationForm.java
│       ├── InterviewForm.java
│       └── DBConnection.java
├── nbproject/
├── build.xml
└── dist/
```

## Database Setup

Create the MySQL database:

```sql
CREATE DATABASE placement_db;
```

Select it:

```sql
USE placement_db;
```

Create the required tables according to the SQL/database structure used by the project.

Add an admin account if required:

```sql
INSERT INTO admin (username, password)
VALUES ('admin', 'admin123');
```

## Database Configuration

Open:

```text
src/placementmanagement/DBConnection.java
```

Update the MySQL username, password, and database details to match your system.

Make sure MySQL is running before starting the application.

## How to Run

1. Install Java, MySQL, and NetBeans.
2. Start MySQL.
3. Create and configure the `placement_db` database.
4. Open the project folder in NetBeans.
5. Clean and Build the project.
6. Run `LoginForm.java`.

## Main Modules

```text
Login
  ↓
Dashboard
  ├── Students
  ├── Companies
  ├── Jobs
  ├── Applications
  └── Interviews
```

## Login

Use the admin credentials stored in the `admin` table.

## Notes

- Ensure the MySQL JDBC driver is available in the project libraries.
- Update database credentials before running the project.
- The project is designed as a simple academic placement management system.
