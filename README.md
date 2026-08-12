# Student Record Management System (Java + MySQL)

A complete CRUD (Create, Read, Update, Delete) Student Record Management System built with **Core Java (JDBC)** and **MySQL database**.

## 🌟 Project Highlights & Features
- **Full CRUD Capabilities**: Add, view, update, search, and delete student records.
- **DAO Design Pattern**: Clean separation of database access logic from domain models and UI application.
- **SQL Performance Optimization**:
  - Utilizes `PreparedStatement` to cache query execution plans and protect against SQL injection.
  - Custom Database Indexes on `email` and `department` fields to optimize search times.
  - Explicit column selection (`SELECT id, name...`) reducing unnecessary data transfer over network/IO.
- **Interactive CLI UI**: Beautiful tabular console output with input validation.

---

## 📁 Directory Structure
```text
student-record-management/
├── schema.sql                         # Database schema creation & seed script
├── db.properties                      # MySQL connection properties
├── src/
│   └── com/
│       └── student/
│           ├── model/
│           │   └── Student.java        # Student domain entity
│           ├── util/
│           │   └── DatabaseConnection.java # JDBC Connection Utility
│           ├── dao/
│           │   ├── StudentDAO.java     # DAO Interface
│           │   └── StudentDAOImpl.java # Optimized MySQL JDBC DAO Implementation
│           └── app/
│               └── Main.java           # Interactive CLI Application
└── README.md                          # Setup & Execution Documentation
```

---

## 🚀 Setup & Execution Guide

### Step 1: Database Setup
1. Open MySQL Workbench or MySQL CLI:
   ```bash
   mysql -u root -p
   ```
2. Execute the `schema.sql` script to create the database, tables, indexes, and sample data:
   ```sql
   SOURCE path/to/student-record-management/schema.sql;
   ```

### Step 2: Configure Database Credentials
Edit `db.properties` in the project root to match your local MySQL installation:
```properties
db.url=jdbc:mysql://localhost:3306/student_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
db.user=root
db.password=YOUR_MYSQL_PASSWORD
db.driver=com.mysql.cj.jdbc.Driver
```

### Step 3: Compile the Application
Compile all Java source files:
```powershell
javac -d bin -sourcepath src -cp "lib/mysql-connector-j.jar" src/com/student/app/Main.java
```

### Step 4: Run the Application
Run the compiled application with the included MySQL JDBC driver in your classpath:
```powershell
java -cp "bin;lib/mysql-connector-j.jar" com.student.app.Main
```

> **Note**: The official MySQL Connector/J driver `.jar` is already bundled inside the `lib/` directory for ready-to-run execution.

---

## ⚡ Performance Optimization Summary
1. **Indexed Searching**: Queries targeting `department` and `email` leverage B-Tree indexes created in `schema.sql`.
2. **Pre-compiled Prepared Statements**: Decreases database parsing overhead by compiling statement execution plans once.
3. **Resource Leak Prevention**: Auto-closing resources via Java's `try-with-resources` statement ensures connection pool efficiency.
