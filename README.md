# 🎓 Student Course Enrollment System - JPA

A JavaFX desktop application for managing student course enrollment records using JPA and MySQL.

---

## 📌 Overview

Student Course Enrollment System is a desktop application designed to manage student enrollments in university courses through a simple and organized graphical user interface.

This version of the project uses **JPA with EclipseLink** instead of direct JDBC queries.  
The main goal is to work with database records as Java objects using Entity classes, EntityManager, JPQL queries, and transaction management.

---

## 🎯 Features

* Add new enrollment records
* Update existing enrollment details
* Delete enrollment records
* View all enrollments in a TableView
* Select Student ID using ComboBox
* Select Course ID using ComboBox
* Choose Enrollment Date using DatePicker
* Prevent duplicate enrollment for the same student in the same course
* Organized JavaFX graphical user interface
* Database operations using JPA and EclipseLink

---

## 🛠️ Technologies Used

* Java
* JavaFX
* FXML
* CSS
* JPA
* EclipseLink
* MySQL
* JPQL
* OOP Concepts
* MVC Architecture
* DAO Pattern
* Singleton Pattern
* NetBeans 8.2
* Git & GitHub

---

## 🧱 Project Structure

```text
src/
│
├── app/
│   └── Main.java
│
├── config/
│   └── JPAUtil.java
│
├── controllers/
│   └── EnrollmentController.java
│
├── dao/
│   ├── StudentDAO.java
│   ├── CourseDAO.java
│   └── EnrollmentDAO.java
│
├── models/
│   ├── Student.java
│   ├── Course.java
│   └── Enrollment.java
│
├── styles/
│   └── EnrollmentStyle.css
│
├── views/
│   └── Enrollment.fxml
│
└── META-INF/
    └── persistence.xml
```

---

## 💡 Concepts Applied

* Object-Oriented Programming
* MVC Architecture
* DAO Pattern
* Singleton Pattern
* JPA Entity Mapping
* JPQL Queries
* Transaction Management
* Event Handling
* GUI Design
* CRUD Operations
* Input Validation
* Duplicate Enrollment Prevention

---

## 🧩 JPA Concepts Used

* `@Entity`
* `@Table`
* `@Id`
* `@GeneratedValue`
* `@Column`
* `@ManyToOne`
* `@JoinColumn`
* `EntityManagerFactory`
* `EntityManager`
* `em.persist()`
* `em.merge()`
* `em.remove()`
* `em.find()`
* JPQL Queries
* Manual Transaction Management

---

## 🗄️ Database Structure

The project uses three main tables:

```text
students
courses
enrollment
```

### students

```text
student_id
name
```

### courses

```text
course_id
course_name
```

### enrollment

```text
enrollment_id
student_id
course_id
enrollment_date
```

The `enrollment` table connects students with courses.

A student can enroll in many courses, and a course can have many students.  
However, the same student cannot enroll in the same course more than once.

---

## 🔄 Difference Between JDBC Version and JPA Version

In the previous JDBC version, database operations were handled using direct SQL queries with:

* `Connection`
* `PreparedStatement`
* `ResultSet`

In this JPA version, database operations are handled using:

* `EntityManager`
* `EntityManagerFactory`
* Entity classes
* JPQL queries
* JPA annotations

Instead of writing raw SQL for every operation, JPA allows the application to work with Java objects that are mapped to database tables.

For example, adding a record is done using:

```java
em.persist(enrollment);
```

Updating a record is done using:

```java
em.merge(enrollment);
```

Deleting a record is done using:

```java
em.remove(enrollment);
```

This makes the project more object-oriented, organized, and closer to real software architecture.

---

## 🚀 How to Run

1. Clone the repository:

```bash
git clone https://github.com/ManarAbuArab/StudentCourseEnrollmentSystemJPA.git
```

2. Open the project using NetBeans 8.2.

3. Start MySQL server.

4. Create the database:

```sql
CREATE DATABASE `enrollment-system-jpa`;
```

5. Configure `persistence.xml` with your database username and password.

6. Add the required libraries:

* MySQL Connector/J
* EclipseLink JPA

7. Run the `Main` class.

---

## 👩‍💻 Author

Manar Abu Arab

---

## 🌟 Project Goal

The goal of this project is to practice building JavaFX desktop applications using JPA instead of direct JDBC, while applying clean software architecture concepts such as MVC, DAO Pattern, Singleton Pattern, Entity Mapping, and Object Relational Mapping.
