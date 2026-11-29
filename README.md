<div align="center">

<img src="assets/university-hero.svg" width="100%" alt="Animated illustration of a university campus with three students walking toward the main building and the Computer Science department"/>

<br/>

# UNIVERSITY MANAGEMENT SYSTEM

### Where Students, Technology & Education Meet.

<img src="assets/tech-chips.svg" height="40" alt="Java · Object-Oriented Programming · Console Application"/>

<br/><br/>

<sub>
<a href="#welcome-to-campus">Welcome</a> &nbsp;·&nbsp;
<a href="#university-dashboard">Dashboard</a> &nbsp;·&nbsp;
<a href="#student-management">Students</a> &nbsp;·&nbsp;
<a href="#explore-the-campus">Campus</a> &nbsp;·&nbsp;
<a href="#course-management">Course</a> &nbsp;·&nbsp;
<a href="#digital-learning-center">Learning</a> &nbsp;·&nbsp;
<a href="#system-architecture">Architecture</a> &nbsp;·&nbsp;
<a href="#oop-concepts">OOP</a> &nbsp;·&nbsp;
<a href="#run-the-project">Run</a>
</sub>

</div>

<br/>

<img src="assets/divider.svg" width="100%" alt=""/>

## Welcome to Campus

Imagine a university where every student belongs to a category, every course is built from modules, and every module is filled with learning material. That is the world this project models in **Java**, using **Object-Oriented Programming**.

*University Course Management System* is a console application written for **Object-Oriented Programming — Assignment 3, Question 1** at COMSATS University Islamabad. One run of the program builds a small university in memory: it creates a course, fills it with modules and materials, enrolls three students, calculates their results in three different ways, and finally deletes the course to demonstrate object lifecycles.

Meet three students who will guide you around the campus:

<div align="center">

<table>
<tr>
<td align="center" width="33%">
<img src="assets/characters/wajidullah.svg" width="100%" alt="Illustration of Wajidullah Safi, a student with a laptop backpack and ID lanyard"/>
<h3>Wajidullah Safi</h3>
<code>FA25-BCS-120</code><br/>
<sub>Computer Science Student</sub>
</td>
<td align="center" width="33%">
<img src="assets/characters/faria.svg" width="100%" alt="Illustration of Faria Khan, a student with long brown hair holding a tablet"/>
<h3>Faria Khan</h3>
<code>Example Student</code><br/>
<sub>Computer Science Student</sub>
</td>
<td align="center" width="33%">
<img src="assets/characters/aania.svg" width="100%" alt="Illustration of Aania Khan, a student with glasses and a ponytail carrying books"/>
<h3>Aania Khan</h3>
<code>Example Student</code><br/>
<sub>Computer Science Student</sub>
</td>
</tr>
</table>

<sub><b>A note on the cast:</b> Faria and Aania are illustrative characters for this README and do not appear in the Java code. In the program itself the three enrolled students are <b>Wajidullah Safi</b>, <b>John</b> and <b>Ali</b> (see the dashboard below).</sub>

</div>

<br/>

<img src="assets/divider.svg" width="100%" alt=""/>

## University Dashboard

<img src="assets/sections/student-portal.svg" width="100%" alt="Illustrated banner of a student portal"/>

Everything below comes straight from the `main` method of `Assignment3_Q1.java`.

<div align="center">

<table>
<tr>
<td align="center" width="20%"><h1>3</h1><b>Students</b><br/><sub>Student objects</sub></td>
<td align="center" width="20%"><h1>1</h1><b>Course</b><br/><sub>CS301</sub></td>
<td align="center" width="20%"><h1>3</h1><b>Modules</b><br/><sub>Course modules</sub></td>
<td align="center" width="20%"><h1>3</h1><b>Material Types</b><br/><sub>Book · Video · Assignment</sub></td>
<td align="center" width="20%"><h1>3</h1><b>Enrollments</b><br/><sub>Student ↔ Course</sub></td>
</tr>
</table>

<sub><b>Sample data from the Java demonstration — not real university records.</b></sub>

</div>

<br/>

<table>
<tr>
<th align="left">Student</th>
<th align="left">ID</th>
<th align="left">Category (class)</th>
<th align="left">Participation</th>
<th align="left">Result for <code>calculate_grade(80, 90)</code></th>
</tr>
<tr>
<td>Wajidullah Safi</td>
<td><code>FA25-BCS-120</code></td>
<td><code>GraduateStudent</code> (thesis defense score 85)</td>
<td>90%</td>
<td><b>85.0</b></td>
</tr>
<tr>
<td>John</td>
<td><code>E101</code></td>
<td><code>ExchangeStudent</code></td>
<td>80%</td>
<td><b>PASS</b></td>
</tr>
<tr>
<td>Ali</td>
<td><code>U101</code></td>
<td><code>UndergraduateStudent</code></td>
<td>95%</td>
<td><b>86.0</b></td>
</tr>
</table>

<br/>

<img src="assets/divider.svg" width="100%" alt=""/>

## Student Management

Every student extends the abstract `Student` class, which stores an ID, name, e-mail and a list of enrollments. The only thing that changes between categories is **how a result is calculated** — each subclass overrides `calculate_grade(double coursework, double exam)`.

<table>
<tr>
<td align="center" width="33%" valign="top">
<img src="assets/icons/undergraduate.svg" width="110" alt="Undergraduate icon"/>
<h3>Undergraduate Student</h3>
<p><code>UndergraduateStudent</code></p>
<p><b>40% coursework + 60% exam</b></p>
<sub>With 80 and 90 → <code>80×0.40 + 90×0.60 = 86.0</code></sub>
</td>
<td align="center" width="33%" valign="top">
<img src="assets/icons/graduate.svg" width="110" alt="Graduate icon"/>
<h3>Graduate Student</h3>
<p><code>GraduateStudent</code></p>
<p><b>70% average of coursework and exam + 30% thesis defense score</b></p>
<sub>With 80, 90 and a thesis score of 85 → <code>85×0.70 + 85×0.30 = 85.0</code></sub>
</td>
<td align="center" width="33%" valign="top">
<img src="assets/icons/exchange.svg" width="110" alt="Exchange icon"/>
<h3>Exchange Student</h3>
<p><code>ExchangeStudent</code></p>
<p><b>Pass / Fail</b><br/>average of coursework and exam must be at least 50</p>
<sub>With 80 and 90 → average 85 → <code>PASS</code></sub>
</td>
</tr>
</table>

<br/>

<img src="assets/divider.svg" width="100%" alt=""/>

## Explore the Campus

A short tour of the places where this project's story takes place. *(These scenes are illustrations that give the project a narrative; the Java program itself is a console application.)*

<table>
<tr>
<td width="50%" align="center">
<img src="assets/campus/computer-science-department.svg" width="100%" alt="Illustration of the Computer Science Department building"/>
<h3>Computer Science Department</h3>
<sub>Where the journey begins — the three students arrive at the glass-fronted department building.</sub>
</td>
<td width="50%" align="center">
<img src="assets/campus/computer-lab.svg" width="100%" alt="Illustration of the computer laboratory with three students at their desks"/>
<h3>Computer Laboratory</h3>
<sub>Where Java code is written, compiled and run.</sub>
</td>
</tr>
<tr>
<td width="50%" align="center">
<img src="assets/campus/library.svg" width="100%" alt="Illustration of the university library"/>
<h3>University Library</h3>
<sub>Textbooks and reading — the inspiration for the <code>Textbook</code> class.</sub>
</td>
<td width="50%" align="center">
<img src="assets/campus/lecture-room.svg" width="100%" alt="Illustration of a lecture room with the Student class hierarchy on the board"/>
<h3>Lecture Room</h3>
<sub>The board shows the real hierarchy: <code>Student</code> → Undergraduate, Graduate, Exchange.</sub>
</td>
</tr>
</table>

<br/>

<img src="assets/divider.svg" width="100%" alt=""/>

## Course Management

<img src="assets/sections/course-management.svg" width="100%" alt="Illustrated banner for course management"/>

<div align="center">

### CS301 — Object Oriented Programming

</div>

The `Course` class stores a course code and name, its modules and its enrollments. It **allows at most 5 modules** (`addModule` prints a message when a sixth is added), and `validateModules()` throws an `IllegalStateException` unless the course has **between 3 and 5 modules**. The demo builds exactly three:

<table>
<tr>
<td align="center" width="33%" valign="top">
<img src="assets/icons/module-oop.svg" width="96" alt="Book icon"/>
<h4>Module 1</h4>
<b>Introduction to OOP</b>
<p><sub>Holds a <code>Textbook</code>.</sub></p>
</td>
<td align="center" width="33%" valign="top">
<img src="assets/icons/module-inheritance.svg" width="96" alt="Hierarchy icon"/>
<h4>Module 2</h4>
<b>Inheritance and Polymorphism</b>
<p><sub>Holds a <code>VideoLecture</code>.</sub></p>
</td>
<td align="center" width="33%" valign="top">
<img src="assets/icons/module-composition.svg" width="96" alt="Composition icon"/>
<h4>Module 3</h4>
<b>Composition and Aggregation</b>
<p><sub>Holds an <code>Assignment</code>.</sub></p>
</td>
</tr>
</table>

<br/>

<img src="assets/divider.svg" width="100%" alt=""/>

## Digital Learning Center

<img src="assets/sections/learning-center.svg" width="100%" alt="Illustrated banner for the digital learning center"/>

Every learning item extends the abstract `Material` class and implements `display_content()` in its own way.

<table>
<tr>
<td align="center" width="33%" valign="top">
<img src="assets/icons/textbooks.svg" width="110" alt="Books icon"/>
<h3>Textbooks</h3>
<p><code>Textbook</code></p>
<p>Stores a <b>title</b> and an <b>author</b> and prints both.</p>
<sub>Demo: <i>Object Oriented Programming</i> by James Gosling</sub>
</td>
<td align="center" width="33%" valign="top">
<img src="assets/icons/video-lectures.svg" width="110" alt="Video icon"/>
<h3>Video Lectures</h3>
<p><code>VideoLecture</code></p>
<p>Stores a <b>title</b>, a <b>URL</b> and a <b>duration in minutes</b>, and prints a "streaming" message (no real video is played).</p>
<sub>Demo: <i>Java Inheritance</i>, 45 minutes, placeholder URL</sub>
</td>
<td align="center" width="33%" valign="top">
<img src="assets/icons/assignments.svg" width="110" alt="Clipboard icon"/>
<h3>Assignments</h3>
<p><code>Assignment</code></p>
<p>Stores a <b>title</b> and a <b>deadline</b> (<code>LocalDate</code>) and prints both.</p>
<sub>Demo: <i>OOP Assignment 3</i>, due 2026-12-10</sub>
</td>
</tr>
</table>

<br/>

<img src="assets/divider.svg" width="100%" alt=""/>

## System Architecture

A conceptual map of how the pieces fit together. *("University System" is the idea that ties everything together — in the code, the classes are nested inside `Assignment3_Q1` and wired up by `main`.)*

```mermaid
flowchart TD
    US["University System<br/>conceptual overview"]

    US --> SM["Student Management"]
    US --> CM["Course Management"]

    SM --> UG["UndergraduateStudent"]
    SM --> GR["GraduateStudent"]
    SM --> EX["ExchangeStudent"]

    CM --> MO["Modules<br/>3 to 5 per course"]
    MO --> TB["Textbook"]
    MO --> VL["VideoLecture"]
    MO --> AS["Assignment"]

    SM --> EN["Enrollment<br/>Student + Course"]
    CM --> EN
    EN --> GC["Grade Calculation<br/>calculate_grade"]

    classDef root fill:#4338CA,stroke:#312E81,color:#ffffff,stroke-width:2px
    classDef students fill:#DBEAFE,stroke:#2563EB,color:#1E3A8A
    classDef courses fill:#EDE9FE,stroke:#7C3AED,color:#4C1D95
    classDef link fill:#CFFAFE,stroke:#0891B2,color:#164E63

    class US root
    class SM,UG,GR,EX students
    class CM,MO,TB,VL,AS courses
    class EN,GC link
```

> **How grading works in the code:** `calculate_grade(...)` is a method on each `Student` subclass, and `main` calls it for every student. `Enrollment` also has a `grade` field and a `setGrade(...)` method, but the demo never calls `setGrade`, so the enrollment grade prints as `0.0`.

<br/>

<img src="assets/divider.svg" width="100%" alt=""/>

## OOP Concepts

Six concepts, each one demonstrated in `Assignment3_Q1.java`.

<table>
<tr>
<td width="33%" valign="top" align="center">
<img src="assets/icons/inheritance.svg" width="84" alt="Inheritance icon"/>
<h3>Inheritance</h3>
<p><code>UndergraduateStudent</code>, <code>GraduateStudent</code> and <code>ExchangeStudent</code> all <code>extend Student</code>. <code>Textbook</code>, <code>VideoLecture</code> and <code>Assignment</code> all <code>extend Material</code>.</p>
</td>
<td width="33%" valign="top" align="center">
<img src="assets/icons/abstraction.svg" width="84" alt="Abstraction icon"/>
<h3>Abstraction</h3>
<p><code>Student</code> and <code>Material</code> are <code>abstract</code> classes. They declare <code>calculate_grade()</code> and <code>display_content()</code> without implementing them, forcing every subclass to provide its own version.</p>
</td>
<td width="33%" valign="top" align="center">
<img src="assets/icons/polymorphism.svg" width="84" alt="Polymorphism icon"/>
<h3>Polymorphism</h3>
<p><code>main</code> stores all students in a <code>Student[]</code> and calls <code>s.calculate_grade(80, 90)</code>; each object runs its own override. <code>Module.displayMaterials()</code> does the same with <code>m.display_content()</code>.</p>
</td>
</tr>
<tr>
<td width="33%" valign="top" align="center">
<img src="assets/icons/composition.svg" width="84" alt="Composition icon"/>
<h3>Composition</h3>
<p><code>Course</code> owns its list of <code>Module</code> objects. The "Composition Test" in <code>main</code> calls <code>course.deleteCourse()</code>, which clears the modules and enrollments together with the course.</p>
</td>
<td width="33%" valign="top" align="center">
<img src="assets/icons/aggregation.svg" width="84" alt="Aggregation icon"/>
<h3>Aggregation</h3>
<p><code>Module</code> holds a list of <code>Material</code> objects added through <code>addMaterial()</code>. The materials are created independently and handed to the module.</p>
</td>
<td width="33%" valign="top" align="center">
<img src="assets/icons/association.svg" width="84" alt="Association icon"/>
<h3>Association</h3>
<p><code>Enrollment</code> links a <code>Student</code> with a <code>Course</code>. Its constructor registers the enrollment on both sides, so each can list the other (<code>displayCourses()</code>, <code>displayStudents()</code>).</p>
</td>
</tr>
</table>

<br/>

<img src="assets/divider.svg" width="100%" alt=""/>

## Technologies

<div align="center">

<img src="assets/technologies.svg" width="100%" alt="Java, VS Code, Git and GitHub"/>

</div>

The code uses the Java Collections Framework (`List` / `ArrayList`) and the `java.time.LocalDate` API, and no external libraries.

<br/>

<img src="assets/divider.svg" width="100%" alt=""/>

## Run the Project

You need a **JDK** (Java Development Kit) installed. The code only uses features available since Java 8.

**1. Clone the repository**

```bash
git clone https://github.com/wajidullahsafi994-ai/OOP-Assignment-3-Q1-University-Course-Management.git
```

**2. Open the project folder**

```bash
cd OOP-Assignment-3-Q1-University-Course-Management
```

**3. Compile**

```bash
javac Assignment3_Q1.java
```

**4. Run**

```bash
java Assignment3_Q1
```

<details>
<summary><b>See the program's output</b></summary>

<br/>

The enrollment date is the day you run the program.

```text
University Course Management System

Student: Wajidullah Safi
Course: Object Oriented Programming
Date: 2026-11-29
Grade: 0.0
Participation: 90.0%

Student: John
Course: Object Oriented Programming
Date: 2026-11-29
Grade: 0.0
Participation: 80.0%

Student: Ali
Course: Object Oriented Programming
Date: 2026-11-29
Grade: 0.0
Participation: 95.0%

Students in Object Oriented Programming:
Wajidullah Safi
John
Ali

Courses of Wajidullah Safi:
Object Oriented Programming

Courses of John:
Object Oriented Programming

Student Grades
ID: FA25-BCS-120
Name: Wajidullah Safi
Email: wajidullah@gmail.com
Graduate Grade: 85.0
ID: E101
Name: John
Email: john@gmail.com
Exchange Result: PASS
ID: U101
Name: Ali
Email: ali@gmail.com
Undergraduate Grade: 86.0

Course Materials

Module: Introduction to OOP
Textbook: Object Oriented Programming
Author: James Gosling
--------------------

Module: Inheritance and Polymorphism
Video: Java Inheritance
URL: www.example.com/java-inheritance
Duration: 45 minutes
Streaming video lecture...
--------------------

Module: Composition and Aggregation
Assignment: OOP Assignment 3
Deadline: 2026-12-10
--------------------

Composition Test

Deleting Object Oriented Programming
Course modules and enrollments removed.

Program Finished
```

</details>

### Project structure

```text
OOP-Assignment-3-Q1-University-Course-Management
├── Assignment3_Q1.java        # the complete Java program
├── README.md
└── assets                     # README illustrations (animated SVG)
    ├── university-hero.svg
    ├── graduation.svg
    ├── divider.svg
    ├── tech-chips.svg
    ├── technologies.svg
    ├── characters             # wajidullah · faria · aania
    ├── campus                 # computer-science-department · computer-lab · library · lecture-room
    ├── sections               # student-portal · course-management · learning-center
    └── icons                  # category, module, OOP-concept and learning-material icons
```

<br/>

<div align="center">

<img src="assets/graduation.svg" width="100%" alt="Three students in graduation gowns and caps celebrating"/>

<br/>

## Wajidullah Safi

**FA25-BCS-120**<br/>
Computer Science Student<br/>
COMSATS University Islamabad

<sub>Object-Oriented Programming — Assignment 3, Question 1</sub>

<br/>

### *Learn Together. Build Together. Grow Together.*

</div>
