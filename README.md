# 🎓 Student Management System (Java + JDBC)

## 📌 Description
This is a Java-based Student Management System that uses JDBC to connect with MySQL database. It allows users to perform CRUD operations (Create, Read, Update, Delete) on student records.

---

## 🚀 Features
- ➕ Add Student Record
- 📄 View All Records
- ✏️ Update Student Details
- ❌ Delete Student Record
- 🔗 MySQL Database Integration

---

## 🛠️ Technologies Used
- Java
- JDBC
- MySQL
- VS Code

---

## 📂 Project Structure
```
project/
│
├── src/
│   └── StudentManagementSystemJDBC.java
│
├── lib/
│   └── mysql-connector-j-9.6.0.jar
```

---

## ⚙️ Setup Instructions
1. Install MySQL and create database:
```
CREATE DATABASE StudentDb;
```

2. Create table:
```
CREATE TABLE student (
    roll INT PRIMARY KEY,
    name VARCHAR(50),
    dob DATE,
    gender VARCHAR(10),
    course VARCHAR(50),
    fee FLOAT
);
```

3. Update your MySQL password in code.

4. Compile and run:
```
javac -cp ".;lib/*" src/StudentManagementSystemJDBC.java
java -cp ".;lib/*;src" StudentManagementSystemJDBC
```

---

## 🎯 Output
Menu-based system:
```
1. Add
2. Show
3. Update
4. Delete
5. Exit
```

---

## 👩‍💻 Author
Alka Kumari

---

## ⭐ Note
This project is created for learning purposes and demonstrates basic database connectivity using Java.
