# Smart Student Management System

A Maven-based Java Swing desktop application for student management, featuring user authentication (`LoginForm`) backed by an MS Access database via JDBC and transitioning into the main workspace (`MainFrame`).

## Overview

* **Authentication & Entry (`LoginForm`)**: Handles user registration, login validation, masked password input (`JPasswordField`), form reset, and navigation into `MainFrame`.
* **Main Application (`MainFrame`)**: Post-login dashboard launched upon successful authentication.
* **Database Layer (`DBConnection`, `TestConnection`)**: Manages JDBC connectivity to `LoginDB.accdb` using UCanAccess and includes a standalone connection test.
* **Build & Packaging (`pom.xml`)**: Maven configuration managing the UCanAccess dependency, Java compiler release target, and entry-point execution.

## Tech Stack

* **Language**: Java (Maven compiler release 26)
* **GUI**: Java Swing (`LoginForm`, `MainFrame`)
* **Database**: Microsoft Access (`LoginDB.accdb`, `Users` table with `Username` and `Password` fields)
* **Connectivity**: JDBC with UCanAccess `5.0.1`
* **Build Tool**: Apache Maven
* **IDE**: NetBeans

## Getting Started

### Prerequisites

* JDK 26 (or update `<maven.compiler.release>` in `pom.xml` to match your installed JDK)
* Apache Maven
* Microsoft Access (only required if viewing or editing `LoginDB.accdb` directly)

### Setup & Run

1. **Close MS Access**: Ensure `LoginDB.accdb` is closed so no temporary `.laccdb` lock file interferes with JDBC access.
2. **Verify the Database Path**: Open `src/main/java/DBConnection.java` and confirm the JDBC URL points to your local `LoginDB.accdb` location:

   ```java
   String url = "jdbc:ucanaccess://JavaDatabase/LoginDB.accdb";
   ```

   *(If using an absolute Windows path, ensure it matches your local folder path.)*
3. **Build & Run**:
   * **In NetBeans**: Right-click the **SmartStudentSystem** project → **Clean and Build**, then click **Run** (`LoginForm` is configured as the main class).
   * **Via Terminal**:

     ```bash
     mvn clean package
     mvn exec:java -Dexec.mainClass="LoginForm"
     ```

## Notes

* Built as a coursework/academic desktop application.
* Sample credentials in `LoginDB.accdb` are fictional and stored in plain text without hashing or encryption..
