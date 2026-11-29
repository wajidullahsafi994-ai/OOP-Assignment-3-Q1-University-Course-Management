# 🎓 University Course Management System

### Object-Oriented Programming — Assignment 3 | Question 1

A Java-based University Course Management System designed to demonstrate the practical implementation of core Object-Oriented Programming concepts, including **Inheritance, Abstraction, Polymorphism, Composition, and Aggregation**.

---

## 👨‍💻 Student Information

| Detail | Information |
|---|---|
| **Name** | Wajidullah Safi |
| **Registration No.** | FA25-BCS-120 |
| **Course** | Object-Oriented Programming |
| **Assignment** | Assignment 3 — Question 1 |
| **Language** | Java |

---

## 🚀 Project Overview

The University Course Management System represents a simplified academic environment where students can enroll in courses, access learning materials, and receive grades based on their student categories.

The system uses Java classes and object relationships to represent real-world university operations while demonstrating important OOP principles.

### ✨ Key Features

- **Student Management:** Supports Undergraduate, Graduate, and Exchange Students.
- **Course Management:** Creates courses and organizes them into modules.
- **Learning Materials:** Supports textbooks, video lectures, and assignments.
- **Enrollment System:** Connects students with courses through an Enrollment class.
- **Grade Calculation:** Uses different grading methods for different student types.
- **Course Deletion:** Demonstrates the removal of course modules and enrollment relationships.

---

## 🧠 OOP Concepts Implemented

| Concept | Implementation |
|---|---|
| **Inheritance** | Student subclasses inherit from the Student class. |
| **Abstraction** | Student and Material are abstract classes. |
| **Polymorphism** | Different student types implement their own `calculate_grade()` methods. |
| **Composition** | A Course contains Module objects. |
| **Aggregation** | Modules contain collections of Material objects. |
| **Association** | Students and Courses are connected through Enrollment. |
| **Method Overriding** | Subclasses provide their own implementations of inherited methods. |

---

## 🏗️ Project Structure

```text
University-Course-Management/
│
├── Assignment3_Q1.java
└── README.md
```

---

## 📚 Main Classes

### 1. Student
The abstract base class containing common student information and enrollment relationships.

### 2. Student Types
- UndergraduateStudent
- GraduateStudent
- ExchangeStudent

Each student type calculates grades differently.

### 3. Material
An abstract class representing educational materials.

Its implementations include:
- Textbook
- VideoLecture
- Assignment

### 4. Module
Organizes multiple learning materials into separate course modules.

### 5. Course
Manages course information, modules, and enrolled students.

### 6. Enrollment
Connects students and courses while tracking enrollment dates, grades, and participation.

---

## ⚙️ Technologies Used

- **Java**
- Java Collections Framework (`ArrayList`, `List`)
- Java Time API (`LocalDate`)
- Object-Oriented Programming

---

## ▶️ How to Run

Make sure Java JDK is installed on your computer.

**1. Clone the repository**

```bash
git clone https://github.com/wajidullahsafi994-ai/OOP-Assignment-3-Q1-University-Course-Management.git
```

**2. Open the project folder**

```bash
cd OOP-Assignment-3-Q1-University-Course-Management
```

**3. Compile the Java file**

```bash
javac Assignment3_Q1.java
```

**4. Run the program**

```bash
java Assignment3_Q1
```

---

## 🧪 Demonstration

The main method demonstrates:

- Creating different types of students.
- Creating a course with three modules.
- Adding textbooks, video lectures, and assignments.
- Enrolling multiple students in one course.
- Displaying student and course relationships.
- Calculating grades using runtime polymorphism.
- Deleting a course and removing its module and enrollment relationships.

---

## 🎯 Learning Objectives

This project provides practical experience in:

- Designing classes and objects.
- Understanding inheritance and abstraction.
- Implementing runtime polymorphism.
- Modeling real-world relationships between objects.
- Working with Java collections.
- Managing object relationships through composition and aggregation.

---

## 👨‍💻 Author

**Wajidullah Safi**

Computer Science Student  
COMSATS University Islamabad

---

### ⭐ Academic Project

Developed as part of the Object-Oriented Programming coursework.

**Learn by building. Understand by implementing.**
