# Hotel Management System (Java)

This is a desktop-based Hotel Management System application built with Java and Swing, designed to manage basic hotel operations including room management, reservations, and billing. 

## Features

- **User Authentication**: Secure Login and Sign Up functionality for hotel staff/administrators.
- **Manage Rooms**: Add, update, and monitor the availability and details of hotel rooms.
- **Check-In**: Register new guests, assign rooms, and record their details.
- **Check-Out**: Process guest check-outs.
- **Billing**: Generate bills for guests upon check-out.

## Technology Stack

- **Language**: Java
- **GUI Framework**: Java Swing (`.form` and `.java` files built with NetBeans UI builder)
- **Database**: Microsoft Access (`.accdb`) 
- **Database Connectivity**: JDBC with `UCanAccess` driver
- **IDE / Build**: NetBeans IDE (Apache Ant build system)

## Prerequisites

To run and build this project, you will need:
- **Java Development Kit (JDK)** 8 or higher
- **NetBeans IDE** (Recommended for GUI editing)
- **Microsoft Access** (or a compatible database viewer) to manage the underlying database structure.
- **UCanAccess Library**: Required to connect Java with MS Access databases.

## Setup Instructions

1. **Clone or Download the Repository**: Download the project files to your local machine.
2. **Database Setup**: 
   - Ensure the database file `hotel_management.accdb` is placed in the correct path as referenced in the application.
   - You might need to update the database path in `src/project/ConnectionProvider.java`:
     ```java
     String path = "C:\\Users\\Administrator\\Documents\\hotel_management.accdb"; // Update this path to match your local file location
     ```
3. **Open Project**: 
   - Open NetBeans IDE.
   - Go to `File` > `Open Project` and select the `Hotel reservation` folder.
4. **Add Dependencies**: 
   - Ensure the `UCanAccess` JDBC drivers and their dependencies are added to the project's libraries (`lib/` folder or via project properties).
5. **Run the Application**: 
   - Right-click the project in NetBeans and select `Run`, or execute the main class (likely `HotelReservation.java` or `Login.java`).

## Project Structure

- `src/` - Contains all Java source code and Swing form files.
  - `Billing.java` - Handles billing generation.
  - `CheckingIn.java` / `CheckingOut.java` - Guest arrival and departure logic.
  - `manageroom.java` - Room administration module.
  - `Login.java` / `sign_up.java` - User access control.
  - `project/ConnectionProvider.java` - Database connection utility.
- `nbproject/` - NetBeans project configuration files.
- `build.xml` - Ant build script.

## Author

*Fahad*
