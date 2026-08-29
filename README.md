# Placement Management System

A simple **Java Swing + MySQL** desktop application for managing college placement activities.

The system provides separate screens to manage **students, companies, jobs, applications, and interviews**, with a login screen and dashboard for navigation.

---

## 1. Features

- Admin login
- Dashboard-based navigation
- Student management
  - Add student
  - Update student
  - Delete student
  - View students
- Company management
  - Add company
  - Update company
  - Delete company
  - View companies
- Job management
  - Add job
  - Update job
  - Delete job
  - View jobs
  - Assign jobs to companies
- Application management
  - Create applications
  - Update application status
  - Delete applications
  - View applications with student and job details
- Interview management
  - Schedule interviews
  - Update interview details
  - Delete interviews
  - Track result: `Pending`, `Selected`, `Rejected`
- MySQL database connectivity using JDBC
- NetBeans Ant project structure

---

## 2. Technology Stack

| Technology | Usage |
|---|---|
| Java | Application development |
| Java Swing | Desktop GUI |
| MySQL | Database |
| JDBC | Database connectivity |
| NetBeans | Development environment |
| Apache Ant | Build system |
| MySQL Connector/J | MySQL JDBC driver |
| Swing Layout | GUI layout support |
| AbsoluteLayout | NetBeans GUI layout support |

The project is configured for **Java 25** in NetBeans.

---

## 3. Project Structure

```text
PlacementManagementSystem-main/
│
├── src/
│   └── placementmanagement/
│       ├── LoginForm.java
│       ├── Dashboard.java
│       ├── StudentForm.java
│       ├── CompanyForm.java
│       ├── JobForm.java
│       ├── ApplicationForm.java
│       ├── InterviewForm.java
│       ├── DBConnection.java
│       ├── TestConnection.java
│       └── PlacementManagement.java
│
├── nbproject/
│   ├── build-impl.xml
│   ├── project.properties
│   └── project.xml
│
├── build.xml
├── manifest.mf
├── dist/
└── README.md
```

### Main classes

- `LoginForm.java` — Admin login
- `Dashboard.java` — Main navigation screen
- `StudentForm.java` — Student CRUD operations
- `CompanyForm.java` — Company CRUD operations
- `JobForm.java` — Job CRUD operations
- `ApplicationForm.java` — Placement application management
- `InterviewForm.java` — Interview scheduling and results
- `DBConnection.java` — MySQL connection
- `TestConnection.java` — Database connection test

---

## 4. Application Flow

```text
Login
  │
  ▼
Dashboard
  ├── Students
  ├── Companies
  ├── Jobs
  ├── Applications
  ├── Interviews
  └── Logout
```

### Data relationship

```text
Company
   │
   └── Job
         │
         └── Application
                │
                └── Interview

Student ─────────┘
```

In simple terms:

- A company can have multiple jobs.
- A student can apply for jobs.
- An application connects a student with a job.
- An interview belongs to an application.

---

## 5. Database Setup

Create a MySQL database named:

```sql
CREATE DATABASE placement_db;
USE placement_db;
```

Create the required tables:

```sql
CREATE TABLE admin (
    admin_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE student (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    department VARCHAR(100),
    cgpa DECIMAL(4,2)
);

CREATE TABLE company (
    company_id INT PRIMARY KEY AUTO_INCREMENT,
    company_name VARCHAR(100) NOT NULL,
    location VARCHAR(100),
    hr_email VARCHAR(100)
);

CREATE TABLE job (
    job_id INT PRIMARY KEY AUTO_INCREMENT,
    job_role VARCHAR(100) NOT NULL,
    salary DECIMAL(12,2),
    company_id INT NOT NULL,
    FOREIGN KEY (company_id)
        REFERENCES company(company_id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE TABLE application (
    application_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    job_id INT NOT NULL,
    status VARCHAR(30) NOT NULL,
    FOREIGN KEY (student_id)
        REFERENCES student(student_id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    FOREIGN KEY (job_id)
        REFERENCES job(job_id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE TABLE interview (
    interview_id INT PRIMARY KEY AUTO_INCREMENT,
    application_id INT NOT NULL,
    interview_date DATE NOT NULL,
    interview_time TIME NOT NULL,
    result VARCHAR(30) NOT NULL,
    FOREIGN KEY (application_id)
        REFERENCES application(application_id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);
```

Add an admin account:

```sql
INSERT INTO admin (username, password)
VALUES ('admin', 'admin123');
```

> Change the sample password before using the application in a real environment.

---

## 6. Configure Database Connection

Open:

```text
src/placementmanagement/DBConnection.java
```

Update the MySQL connection settings:

```java
Connection con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/placement_db?useSSL=false&allowPublicKeyRetrieval=true",
    "YOUR_MYSQL_USERNAME",
    "YOUR_MYSQL_PASSWORD"
);
```

Make sure:

- MySQL Server is running.
- Database name is `placement_db`.
- Username and password are correct.
- MySQL is running on port `3306`, unless you changed the port.

---

## 7. Open the Project in NetBeans

1. Extract the project ZIP.
2. Open **NetBeans**.
3. Select:

```text
File → Open Project
```

4. Select the folder containing:

```text
build.xml
nbproject/
src/
```

5. Open the project.
6. Clean and Build the project.
7. Run the project.

The configured main class is:

```text
placementmanagement.LoginForm
```

---

## 8. Required Libraries

The project uses these libraries:

```text
mysql-connector-j-9.6.0.jar
swing-layout-1.0.4.jar
AbsoluteLayout-RELEASE150.jar
```

The project already contains the required JAR files under:

```text
dist/lib/
```

If NetBeans reports a missing library, update the library paths in:

```text
nbproject/project.properties
```

Prefer using project-relative libraries instead of absolute paths on a different computer.

---

## 9. Testing the Database Connection

The project includes:

```text
TestConnection.java
```

Run it to check the database connection.

Successful connection:

```text
Connected Successfully!
```

If the connection fails, check:

- MySQL service
- Database name
- Username
- Password
- MySQL port
- MySQL JDBC driver

---

## 10. CRUD Operations

The project follows a basic CRUD pattern.

```text
Create  → Insert
Read    → View
Update  → Update
Delete  → Delete
```

This pattern is implemented for the main entities:

```text
Students
Companies
Jobs
Applications
Interviews
```

---

## 11. Important Input Formats

### Interview date

Use:

```text
YYYY-MM-DD
```

Example:

```text
2026-09-15
```

### Interview time

Use:

```text
HH:MM:SS
```

Example:

```text
10:30:00
```

### Interview result

Available values:

```text
Pending
Selected
Rejected
```

---

## 12. Current Architecture

The application currently uses a simple desktop architecture:

```text
Java Swing UI
      │
      ▼
Form Event Handlers
      │
      ▼
JDBC / PreparedStatement
      │
      ▼
MySQL Database
```

The forms directly communicate with the database through `DBConnection`.

This structure is easy to understand for a beginner project, but a larger production application would benefit from separating:

```text
UI
 ↓
Service / Business Logic
 ↓
DAO
 ↓
Database
```

---

## 13. Known Improvements

The current project is functional, but the following improvements are recommended:

### Security
- Do not hardcode database passwords in source code.
- Store database configuration outside the source code.
- Hash admin passwords instead of storing plain-text passwords.

### Code structure
- Create separate DAO classes such as:
  - `StudentDAO`
  - `CompanyDAO`
  - `JobDAO`
  - `ApplicationDAO`
  - `InterviewDAO`
- Move database operations out of Swing forms.
- Use reusable validation methods.

### User interface
- Replace fixed-size layouts with responsive layouts.
- Improve colors, spacing, typography, and button styles.
- Add consistent navigation.
- Add confirmation dialogs before deleting records.
- Improve table styling and empty-state messages.

### Validation
- Validate email addresses.
- Validate CGPA range.
- Validate salary values.
- Validate required fields.
- Validate date and time input before sending data to MySQL.

### Database
- Add appropriate indexes.
- Add unique constraints where required.
- Use meaningful status values.
- Maintain proper foreign-key relationships.

---

## 14. Build and Run

Using NetBeans:

```text
Clean and Build
        ↓
Run
        ↓
LoginForm
        ↓
Dashboard
```

The Ant build file is:

```text
build.xml
```

The generated JAR is placed in:

```text
dist/PlacementManagement.jar
```

---

## 15. Troubleshooting

### Project does not open in NetBeans

Make sure you select the **project root**, not only the `src` folder.

The root should contain:

```text
build.xml
nbproject/
src/
```

### Database connection error

Check `DBConnection.java` and verify the MySQL credentials.

### Classpath / library error

Check:

```text
nbproject/project.properties
```

and make sure the required JAR files are available.

### Login does not work

Make sure the `admin` table exists and contains a valid username and password.

### Jobs are not displayed

Make sure companies exist before creating jobs because jobs reference `company_id`.

### Applications are not displayed

Make sure both students and jobs exist before creating an application.

### Interviews are not displayed

Make sure an application exists before creating an interview.

---

## 16. Project Summary

**Placement Management System** is a Java Swing desktop application designed to simplify college placement management.

It manages the complete basic placement workflow:

```text
Admin Login
     ↓
Students
     ↓
Companies
     ↓
Jobs
     ↓
Applications
     ↓
Interviews
     ↓
Selection / Rejection
```

The project is suitable as a **college mini-project / academic project** and provides a good foundation for further UI, security, validation, and architecture improvements.

---

## 17. Future Scope

Possible future features include:

- Search and filter
- Placement statistics dashboard
- Student eligibility checking
- Company-wise placement reports
- Selected-student reports
- Export to PDF/Excel
- Email notifications
- Role-based login
- Better password security
- Responsive modern UI
- Centralized error handling
- MVC/DAO architecture
- Automatic placement analytics

---

## Author

**Placement Management System**

Built using:

```text
Java + Swing + MySQL + JDBC + NetBeans
```
