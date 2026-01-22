# Bank Management System

A desktop-based banking application developed using Java Core, Java Swing, JDBC, and MySQL.  
The project simulates essential banking operations with secure data handling and persistent
storage following core DBMS principles.

## Technologies Used
- Java Core
- Java Swing (GUI)
- JDBC
- MySQL
- DBMS Concepts

## Features
- Secure user login and signup
- Deposit and withdrawal operations
- Balance enquiry
- PIN management
- Transaction handling with database persistence
- Executable JAR for easy deployment

## How to Run (Executable JAR)

### Prerequisites
- Java JDK 8 or above
- MySQL Server

### Steps
1. Clone the repository
2. Create the database using the provided `database.sql` file
3. Update database credentials in the JDBC connection file (`Conn.java`)
4. Open a terminal in the project directory
5. Run the application using:

```bash
java -jar BankManagement.jar
