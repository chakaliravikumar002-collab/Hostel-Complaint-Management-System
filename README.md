# Hostel Complaint and Maintenance Management System

## Project Overview

A console-based Java application for managing hostel complaints and maintenance. Students, administrators and maintenance staff use a centralized MySQL database.

## Technologies Used

- Core Java (Java 21)
- Object-Oriented Programming (OOP)
- Collections Framework
- JDBC and MySQL 8.0
- Eclipse IDE

## Features

### Student

- Register, log in and view a profile
- Submit complaints and track their status
- View own complaints
- Submit ratings and feedback for resolved complaints
- View own feedback

### Admin

- Log in and view a profile
- Register and view maintenance staff
- View, search and filter complaints
- Assign pending complaints to staff

### Staff

- Log in and view a profile
- View assigned complaints and their details
- Start maintenance work and resolve complaints with remarks

Complaint workflow: PENDING → ASSIGNED → IN_PROGRESS → RESOLVED.

## Project Structure

```text
src/
    model/       Data objects
    dao/         JDBC database operations
    service/     Business rules and validation
    util/        Connections, hashing, input and error handling
    main/        Console menus and application entry point
hostel_schema.sql
README.md
.gitignore
```

## Database Details

Database: `hostel_management`

Tables: `students`, `admins`, `staff`, `complaints`, `feedback`.

## How to Run in Eclipse

1. Install JDK 21, MySQL Server 8.0, MySQL Workbench and Eclipse IDE.
2. For a fresh setup, open `hostel_schema.sql` in MySQL Workbench and execute it on your local MySQL server. It creates the database and five empty tables; it does not include user records. This is an initial schema, not a database migration. Back up any existing database before making changes.
3. Create a Java project in Eclipse using Java 21. Use a non-modular project (no `module-info.java`) and copy the five packages from `src/` into the project's source folder. A MySQL Connector/J JAR is not included in this repository; download it separately and add it under Properties → Java Build Path → Libraries → Classpath.
4. Open `main.HostelApplication`. In Run → Run Configurations, select or create its Java Application configuration. On the Environment tab, add:
   - `DB_USER`: your local MySQL username.
   - `DB_PASSWORD`: your local MySQL password.
   Use a dedicated database account with only the permissions needed by the application where practical. Do not put these values into source code or commit shared launch configurations. The default URL in DBConnection.java is `jdbc:mysql://localhost:3306/hostel_management`.
5. Create the first administrator using the instructions below.
6. Run `main.HostelApplication` with the configured environment. Register a student, log in as admin to register staff, and use the menus to test the complaint workflow.

## Create the First Administrator

The initial database contains no accounts. To create your own local administrator:

1. Run `main.GenerateAdminPassword` as a Java Application in Eclipse. Enter a new, strong, unique password. Eclipse may display input while typing; keep the password and hash private.
2. Copy the generated hash. In MySQL Workbench, select your local `hostel_management` database and run the following template **after replacing the example values with your own name, email and generated hash**:

```sql
USE hostel_management;

INSERT INTO admins (name, email, password_hash)
VALUES ('Local Admin', 'admin@example.com', 'REPLACE_WITH_GENERATED_HASH');
```

3. Log in with the email and the original password you entered, not the hash. Do not commit the populated SQL statement, actual password or hash.

## Security and Scope

- Password hashing using PBKDF2WithHmacSHA256 and random salts.
- Parameterized JDBC queries using PreparedStatement.
- Menu-based role access and complaint ownership/status checks.
- Database credentials provided through environment variables.

This is a learning and portfolio project designed for a trusted local environment, not a production-ready service. Direct access to the database must remain restricted. Password input in the Eclipse console is visible while typing; do not share console screenshots containing secrets.

## Future Enhancements

- Graphical or web-based user interface
- Stronger role enforcement and login attempt limits
- Masked password input
- Email notifications
- Complaint analytics and reports

## Author

Ravi Kumar Chakali
