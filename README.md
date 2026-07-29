# 📚 Digital Library Management System

## 📌 Project Overview

The **Digital Library Management System** is a Java Swing desktop application developed to simplify library management. It allows administrators to manage books and students to search, issue, and return books. The application uses **Java**, **Swing**, **JDBC**, and **MySQL** for efficient data management.

---

## 🎯 Objective

The objective of this project is to automate library operations such as maintaining book records, issuing books, returning books, and tracking issued books through a user-friendly desktop application.

---

## ✨ Features

### 👨‍💼 Admin Module

* Admin Login
* Add New Book
* View All Books
* Search Books
* Update Book Details
* Delete Books
* View Issued Books

### 👨‍🎓 Student Module

* Student Login
* Search Books
* Issue Books
* Return Books

---

## 🛠 Technologies Used

* Java
* Java Swing
* JDBC
* MySQL
* IntelliJ IDEA

---

## 🗄 Database

The project uses the following MySQL tables:

* users
* books
* issued_books

---

## 📂 Project Structure

```text
DigitalLibraryManagementSystem
│
├── database
│   └── DBConnection.java
│
├── model
│   ├── Book.java
│   ├── IssuedBook.java
│   └── User.java
│
├── service
│   ├── AdminLoginService.java
│   ├── BookService.java
│   ├── LoginService.java
│   └── StudentService.java
│
├── session
│   └── UserSession.java
│
├── ui
│   ├── Main.java
│   ├── LoginFrame.java
│   ├── AdminLoginFrame.java
│   ├── AdminDashboardFrame.java
│   ├── StudentDashboardFrame.java
│   ├── AddBookFrame.java
│   ├── ViewBooksFrame.java
│   ├── SearchBookFrame.java
│   ├── UpdateBookFrame.java
│   ├── DeleteBookFrame.java
│   ├── IssueBookFrame.java
│   ├── IssuedBooksFrame.java
│   └── ReturnBookFrame.java
```

---

## 🚀 How to Run

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Create a MySQL database named:

```
digital_library_db
```

4. Import the provided SQL file into MySQL.
5. Update the database username and password in `DBConnection.java` if necessary.
6. Add the MySQL JDBC Connector to the project.
7. Run `Main.java`.

---

## 📸 Application Modules

* Login Page
* Admin Dashboard
* Student Dashboard
* Add Book
* View Books
* Search Books
* Update Book
* Delete Book
* Issue Book
* Return Book
* Issued Books

---

## 📚 Learning Outcomes

* Java Programming
* Object-Oriented Programming (OOP)
* Java Swing GUI Development
* JDBC Database Connectivity
* MySQL Database Management
* CRUD Operations
* Event Handling
* Desktop Application Development

---

## 👨‍💻 Author

**M. Shivanandu**

* GitHub: https://github.com/Nandu0931
* LinkedIn: https://www.linkedin.com/in/m-shiva-nandu-51105829b

---

## 📄 Internship

This project was developed as part of the **Oasis Infobyte Java Development Internship**.
