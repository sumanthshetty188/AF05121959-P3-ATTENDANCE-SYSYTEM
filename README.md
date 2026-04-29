# 📋 Attendance Management System

A simple console-based Attendance System built with **Java + JDBC + MySQL**.

---

## 🔧 Features
- Add a new student
- View all students
- Mark attendance as Present or Absent (for today's date)
- View full attendance report
- Calculate attendance percentage per student

---

## 🗂️ Project Structure
```
AttendanceSystem/
├── src/
│   ├── Main.java            ← Entry point (menu)
│   ├── DBConnection.java    ← MySQL connection setup
│   └── AttendanceDAO.java   ← All database operations
├── database.sql             ← Run this in MySQL first
└── README.md
```

---

## ⚙️ How to Set Up & Run

### Step 1 – Set up the Database
1. Open **MySQL Workbench** or **MySQL command line**
2. Run the file `database.sql`:
   ```sql
   source /path/to/database.sql;
   ```

### Step 2 – Download MySQL Connector
- Download `mysql-connector-j-x.x.x.jar` from:  
  https://dev.mysql.com/downloads/connector/j/
- Place the `.jar` in the `src/` folder.

### Step 3 – Compile
```bash
javac -cp .;mysql-connector-j-x.x.x.jar *.java
```
*(On Mac/Linux use `:` instead of `;`)*

### Step 4 – Run
```bash
java -cp .;mysql-connector-j-x.x.x.jar Main
```

---

## 🔑 Database Credentials
Open `DBConnection.java` and update if needed:
```java
private static final String URL      = "jdbc:mysql://localhost:3306/attendance_db";
private static final String USERNAME = "root";
private static final String PASSWORD = "root";
```

---

## 📋 Sample Menu
```
---------- MAIN MENU ----------
1. Add Student
2. View All Students
3. Mark Attendance
4. View Attendance Report
5. Calculate Attendance Percentage
6. Exit
```
