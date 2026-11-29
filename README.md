<div align="center">
  <img src="assets/campus/campus.svg" alt="Illustrated university campus with three computer science students" width="100%" />
  <h1>UNIVERSITY MANAGEMENT SYSTEM</h1>
  <h3>Where Students, Technology &amp; Education Meet.</h3>
  <p>A Java OOP demonstration of student types, course structure, learning materials and enrollment relationships.</p>
  <p>
    <img src="https://img.shields.io/badge/Java-Object--Oriented-6B5BCE?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
    <img src="https://img.shields.io/badge/Assignment-3-2686C8?style=for-the-badge" alt="Assignment 3" />
    <img src="https://img.shields.io/badge/Build-Javac-159D91?style=for-the-badge" alt="Javac" />
  </p>
  <p><a href="#welcome-to-campus">Explore Campus</a> &nbsp;·&nbsp; <a href="#system-architecture">Architecture</a> &nbsp;·&nbsp; <a href="#run-the-project">Run the Project</a></p>
</div>
---
🏛️ Welcome to Campus
Welcome to a small digital university built to demonstrate how object-oriented programming can model an academic environment. Follow three illustrated example students as they explore a course, its modules, learning resources and enrollment relationships. This is a console-based Java assignment, not a live student portal or production university platform.
<table>
  <tr>
    <td align="center" width="33%"><img src="assets/characters/wajidullah.svg" width="180" alt="Illustration of Wajidullah"/><br/><strong>Wajidullah Safi</strong><br/>Developer · Example student object<br/><code>FA25-BCS-120</code></td>
    <td align="center" width="33%"><img src="assets/characters/faria.svg" width="180" alt="Illustration of Faria Khan"/><br/><strong>Faria Khan</strong><br/>Example student character</td>
    <td align="center" width="33%"><img src="assets/characters/aania.svg" width="180" alt="Illustration of Aania Khan"/><br/><strong>Aania Khan</strong><br/>Example student character</td>
  </tr>
</table>
> **Illustration note:** Faria and Aania are fictional README characters only; they are not instantiated in the Java demonstration. The actual sample program creates Wajidullah as a `GraduateStudent`, plus John as an `ExchangeStudent` and Ali as an `UndergraduateStudent`. No personal biographies or achievements are implied.
📊 University Dashboard
The following snapshot describes the objects created in `main()`—not real university records, live statistics or a functioning dashboard.
<table>
  <tr>
    <td align="center"><h2>3</h2><strong>Student objects</strong><br/><sub>One per student subtype</sub></td>
    <td align="center"><h2>1</h2><strong>Course</strong><br/><sub>CS301</sub></td>
    <td align="center"><h2>3</h2><strong>Modules</strong><br/><sub>Owned by the course</sub></td>
    <td align="center"><h2>3</h2><strong>Material objects</strong><br/><sub>Three concrete types</sub></td>
    <td align="center"><h2>3</h2><strong>Enrollments</strong><br/><sub>Student–course links</sub></td>
  </tr>
</table>
Sample object	Java type	Role in the demonstration
Wajidullah Safi (`FA25-BCS-120`)	`GraduateStudent`	Graduate grading example; thesis defense score is 85
John (`E101`)	`ExchangeStudent`	Pass/fail grading example
Ali (`U101`)	`UndergraduateStudent`	Weighted grading example
🎓 Student Management
`Student` is an abstract base class. Each student subtype implements `calculate_grade(coursework, exam)` with its own grading rule.
<table>
  <tr><th>Student category</th><th>Implementation</th><th>Grading behaviour</th></tr>
  <tr><td><strong>Undergraduate</strong></td><td><code>UndergraduateStudent</code></td><td>40% coursework + 60% exam.</td></tr>
  <tr><td><strong>Graduate</strong></td><td><code>GraduateStudent</code></td><td>First averages coursework and exam; then uses 70% of that average + 30% thesis defense.</td></tr>
  <tr><td><strong>Exchange</strong></td><td><code>ExchangeStudent</code></td><td>Averages coursework and exam; returns PASS at 50 or above, otherwise FAIL.</td></tr>
</table>
🧭 Explore the Campus
<table>
  <tr>
    <td align="center" width="50%"><h3>💻 Computer Science Department</h3><p>Home of the course and its academic domain objects.</p></td>
    <td align="center" width="50%"><h3>🧪 Computer Laboratory</h3><p>The setting for compiling and running the Java demonstration.</p></td>
  </tr>
  <tr>
    <td align="center"><h3>📚 University Library</h3><p>A visual stop for textbook-based independent learning.</p></td>
    <td align="center"><h3>🏫 Lecture Room</h3><p>Where the concepts behind the object model are explored.</p></td>
  </tr>
</table>
📘 Course Management
CS301 — Object Oriented Programming
The sample `Course` contains three `Module` objects. `addModule()` allows at most five modules, while `validateModules()` requires between three and five.
<table>
  <tr>
    <td width="33%"><h3>01 · Foundations</h3><strong>Introduction to OOP</strong><p>Introduces classes, objects, constructors and encapsulation as the foundation of the model.</p></td>
    <td width="33%"><h3>02 · Reuse</h3><strong>Inheritance and Polymorphism</strong><p>Shows specialized student and learning-material classes extending abstract parent classes.</p></td>
    <td width="33%"><h3>03 · Relationships</h3><strong>Composition and Aggregation</strong><p>Demonstrates course ownership of modules and modules holding material references.</p></td>
  </tr>
</table>
🖥️ Digital Learning Center
`Material` is an abstract class. Each concrete material type provides its own `display_content()` implementation.
Learning material	Java class	What the sample stores/displays
📖 Textbook	`Textbook`	Title and author. Sample: Object Oriented Programming by James Gosling.
▶️ Video lecture	`VideoLecture`	Title, URL and duration. Sample duration: 45 minutes.
📝 Assignment	`Assignment`	Title and `LocalDate` deadline. Sample deadline: `2026-12-10`.
🧩 System Architecture
```mermaid
flowchart TD
    U[University System]
    U --> SM[Student Management]
    SM --> UG[UndergraduateStudent]
    SM --> GR[GraduateStudent]
    SM --> EX[ExchangeStudent]
    U --> CM[Course Management]
    CM --> C[Course: CS301]
    C --> M[Modules]
    M --> T[Textbook]
    M --> V[VideoLecture]
    M --> A[Assignment]
    S[Student] --> E[Enrollment]
    C --> E
    E --> G[Student-specific grade calculation]
```
🧠 Object-Oriented Concepts in the Code
<table>
  <tr><th>Concept</th><th>Where it appears</th><th>How the implementation demonstrates it</th></tr>
  <tr><td><strong>Inheritance</strong></td><td><code>Student</code> → three student subclasses; <code>Material</code> → three material subclasses</td><td>Concrete classes extend shared abstract parent classes.</td></tr>
  <tr><td><strong>Abstraction</strong></td><td><code>Student</code>, <code>Material</code></td><td>Both are abstract classes that declare abstract behaviour: <code>calculate_grade()</code> and <code>display_content()</code>.</td></tr>
  <tr><td><strong>Polymorphism</strong></td><td><code>Student[]</code> in <code>main()</code>; <code>List&lt;Material&gt;</code> in <code>Module</code></td><td>Calls to overridden methods dispatch to the concrete object's implementation at runtime.</td></tr>
  <tr><td><strong>Composition</strong></td><td><code>Course</code> → <code>Module</code></td><td>The course maintains its module list; <code>deleteCourse()</code> clears that list as part of the composition demonstration.</td></tr>
  <tr><td><strong>Aggregation</strong></td><td><code>Module</code> → <code>Material</code></td><td>A module stores references to material objects through a <code>List&lt;Material&gt;</code>.</td></tr>
  <tr><td><strong>Association</strong></td><td><code>Enrollment</code> ↔ <code>Student</code> and <code>Course</code></td><td>An enrollment references one student and one course; its constructor registers the enrollment with both objects.</td></tr>
</table>
🛠️ Technologies
Technology	Purpose in this repository
☕ Java	Classes, abstract methods, inheritance, collections and `LocalDate`
Visual Studio Code	Code editor and development workspace
Git	Version control
GitHub	Source-code hosting and project presentation
▶️ Run the Project
Prerequisite: Install a JDK and ensure `java` and `javac` are available in your terminal.
```bash
git clone https://github.com/wajidullahsafi994-ai/OOP-Assignment-3-Q1-University-Course-Management.git
cd OOP-Assignment-3-Q1-University-Course-Management
javac Assignment3_Q1.java
java Assignment3_Q1
```
The program creates the sample course, modules, materials, three student objects and three enrollment relationships. It prints enrollment and course details, invokes each student grading implementation, displays course materials, and finally runs the course deletion/composition demonstration.
🎓 The Story Continues
<div align="center">
  <h2>Wajidullah Safi</h2>
  <p><strong>FA25-BCS-120</strong><br/>Computer Science Student<br/>COMSATS University Islamabad</p>
  <p><em>“Learn Together. Build Together. Grow Together.”</em></p>
  <p><sub>Object-Oriented Programming · Assignment 3 · Question 1</sub></p>
</div>
---
<div align="center"><sub>Designed as a visual README for a Java learning project. The illustrations are decorative; the executable functionality is defined by <code>Assignment3_Q1.java</code>.</sub></div>
