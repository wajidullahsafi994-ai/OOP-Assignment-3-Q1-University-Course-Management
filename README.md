<div align="center"> <img src="assets/university-hero.gif" alt="Animated university campus with three computer science students" width="100%" />

UNIVERSITY MANAGEMENT SYSTEM

Where Students, Technology & Education Meet.

<p>
<img src="https://img.shields.io/badge/Java-OOP-2563EB?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java OOP" />
  <img src="https://img.shields.io/badge/CS301-Object%20Oriented%20Programming-7C3AED?style=for-the-badge" alt="CS301" />
  <img src="https://img.shields.io/badge/Assignment-3%20%E2%80%A2%20Question%201-0891B2?style=for-the-badge" alt="Assignment 3 Question 1" />
  <img src="https://img.shields.io/badge/Campus-COMSATS%20Islamabad-1E3A8A?style=for-the-badge" alt="COMSATS University Islamabad" />
</p> </div>


A compact Java demonstration of student hierarchies, course composition, learning materials, enrollment associations, and polymorphic grade calculation.




Welcome to Campus

This repository turns an Object-Oriented Programming assignment into a small digital campus. Assignment3_Q1.java models the people, courses, modules, materials, and enrollment links that make a university system feel connected—without pretending to be a live university portal.

<div align="center">
<img src="assets/characters/student-trio.png" alt="Wajidullah Safi, Faria Khan, and Aania Khan, illustrated example students" width="82%" />
</div> <table>
  <tr>
    <td align="center" width="33%"><img src="assets/characters/wajidullah.png" alt="Illustrated Wajidullah Safi" width="190" />  
<strong>Wajidullah Safi</strong>  
<code>FA25-BCS-120</code>  
<sub>Developer &amp; sample student object</sub></td>
    <td align="center" width="33%"><img src="assets/characters/faria.png" alt="Illustrated Faria Khan" width="190" />  
<strong>Faria Khan</strong>  
<em>Example Student</em>  
<sub>Fictional README character</sub></td>
    <td align="center" width="33%"><img src="assets/characters/aania.png" alt="Illustrated Aania Khan" width="190" />  
<strong>Aania Khan</strong>  
<em>Example Student</em>  
<sub>Fictional README character</sub></td>
  </tr>
</table>


Illustration note: The three students are fictional visual examples for the README. They are not additional real university records and no biography or achievement is implied.




University Dashboard


Sample data notice: These counts describe the objects instantiated by the Java demonstration. They are not live university statistics or real student records.

<table>
<tr>
    <td align="center" width="20%"><h2>3</h2><strong>Student objects</strong>  
<sub>Graduate, exchange, undergraduate</sub></td>
    <td align="center" width="20%"><h2>1</h2><strong>Course</strong>  
<sub><code>CS301</code></sub></td>
    <td align="center" width="20%"><h2>3</h2><strong>Modules</strong>  
<sub>Course-owned units</sub></td>
    <td align="center" width="20%"><h2>3</h2><strong>Material types</strong>  
<sub>Textbook, video, assignment</sub></td>
    <td align="center" width="20%"><h2>3</h2><strong>Enrollments</strong>  
<sub>Student–course links</sub></td>
  </tr>
</table>




Student Management

<img src="assets/sections/student-portal.png" alt="Students collaborating in a computer laboratory" width="100%" />

Student is an abstract base class. Each concrete subtype overrides calculate_grade(double coursework, double exam) with a different rule:

<table>
<tr>
    <td valign="top" width="33%"><strong>Undergraduate Student</strong>  
<code>UndergraduateStudent</code>  
  
Uses <strong>40% coursework + 60% exam</strong> and prints the weighted grade.</td>
    <td valign="top" width="33%"><strong>Graduate Student</strong>  
<code>GraduateStudent</code>  
  
Averages coursework and exam, then combines <strong>70% average + 30% thesis defense</strong>. The sample Wajidullah object uses thesis score <code>85</code>.</td>
    <td valign="top" width="33%"><strong>Exchange Student</strong>  
<code>ExchangeStudent</code>  
  
Averages coursework and exam and returns <strong>PASS</strong> when the average is at least <code>50</code>, otherwise <strong>FAIL</strong>.</td>
  </tr>
</table>




Explore the Campus

<table>
<tr>
    <td width="50%" valign="top"><img src="assets/campus/campus.png" alt="University campus" width="100%" />  
<strong>01 · Computer Science Department</strong>  
<sub>The setting for the course and its student domain objects.</sub></td>
    <td width="50%" valign="top"><img src="assets/campus/computer-lab.png" alt="Computer laboratory" width="100%" />  
<strong>02 · Computer Laboratory</strong>  
<sub>Where Java classes are compiled and the OOP demonstration runs.</sub></td>
  </tr>
  <tr>
    <td width="50%" valign="top"><img src="assets/campus/library.png" alt="University library" width="100%" />  
<strong>03 · University Library</strong>  
<sub>A visual home for textbooks and independent study.</sub></td>
    <td width="50%" valign="top"><img src="assets/campus/classroom.png" alt="Lecture room" width="100%" />  
<strong>04 · Lecture Room</strong>  
<sub>Where inheritance, polymorphism, composition, and aggregation are discussed.</sub></td>
  </tr>
</table>




Course Management

<img src="assets/sections/course-management.png" alt="Course management visual" width="100%" />

CS301 — Object Oriented Programming

The Course object owns a list of modules and validates that the course contains 3 to 5 modules. This demonstration creates three:

<table>
<tr>
    <td valign="top" width="33%"><strong>Module 01</strong>  
<code>Introduction to OOP</code>  
  
Introduces the domain model through classes, objects, constructors, and encapsulation.</td>
    <td valign="top" width="33%"><strong>Module 02</strong>  
<code>Inheritance and Polymorphism</code>  
  
Connects abstract base types to specialized student and material subclasses.</td>
    <td valign="top" width="33%"><strong>Module 03</strong>  
<code>Composition and Aggregation</code>  
  
Shows how courses own modules while modules reference material objects.</td>
  </tr>
</table>




Digital Learning Center

<img src="assets/sections/learning-center.png" alt="Digital learning center visual" width="100%" />

Material is an abstract class with three concrete content types. Each implements display_content() differently:

<table>
<tr>
    <td valign="top" width="33%"><strong>Textbooks</strong>  
<code>Textbook</code>  
  
Stores a title and author. The sample title is <em>Object Oriented Programming</em> by James Gosling.</td>
    <td valign="top" width="33%"><strong>Video Lectures</strong>  
<code>VideoLecture</code>  
  
Stores a title, URL, and duration. The demonstration uses a 45-minute Java inheritance lecture.</td>
    <td valign="top" width="33%"><strong>Assignments</strong>  
<code>Assignment</code>  
  
Stores a title and deadline. The sample deadline is <code>2026-12-10</code>.</td>
  </tr>
</table>




System Architecture

mermaid

Source






OOP Concepts in the Code

<table>
<tr>
    <td valign="top" width="50%"><strong>Inheritance</strong>  
<code>UndergraduateStudent</code>, <code>GraduateStudent</code>, and <code>ExchangeStudent</code> extend <code>Student</code>. <code>Textbook</code>, <code>VideoLecture</code>, and <code>Assignment</code> extend <code>Material</code>.</td>
    <td valign="top" width="50%"><strong>Abstraction</strong>  
<code>Student</code> and <code>Material</code> declare shared state and abstract behavior without choosing every subtype's implementation.</td>
  </tr>
  <tr>
    <td valign="top"><strong>Polymorphism</strong>  
The <code>Student[]</code> in <code>main</code> holds different subclasses; calling <code>calculate_grade</code> dispatches to the correct override at runtime. Material display works the same way.</td>
    <td valign="top"><strong>Composition</strong>  
<code>Course</code> owns its <code>Module</code> list and clears modules when <code>deleteCourse()</code> is called.</td>
  </tr>
  <tr>
    <td valign="top"><strong>Aggregation</strong>  
<code>Module</code> stores <code>Material</code> references, allowing a module to work with multiple concrete resource types.</td>
    <td valign="top"><strong>Association</strong>  
<code>Enrollment</code> connects a <code>Student</code> and a <code>Course</code>, and its constructor registers the relationship with both sides.</td>
  </tr>
</table>




Technologies

<table>
<tr>
    <td align="center"><strong>Java</strong>  
<sub>Classes, inheritance, abstract methods, collections, and <code>LocalDate</code></sub></td>
    <td align="center"><strong>VS Code</strong>  
<sub>Editing and project workspace</sub></td>
    <td align="center"><strong>Git</strong>  
<sub>Version control</sub></td>
    <td align="center"><strong>GitHub</strong>  
<sub>Repository and README presentation</sub></td>
  </tr>
</table>




Run the Project

Bash


git clone https://github.com/wajidullahsafi994-ai/OOP-Assignment-3-Q1-University-Course-Management.git
cd OOP-Assignment-3-Q1-University-Course-Management
javac Assignment3_Q1.java
java Assignment3_Q1



The program prints enrollment details, lists the students in CS301, calculates grades through the three student subclasses, displays the three material types, and then runs the course deletion/composition test.




<div align="center"> <img src="assets/graduation.gif" alt="Graduation celebration outside the university" width="100%" />

Wajidullah Safi

FA25-BCS-120 · Computer Science Student
COMSATS University Islamabad

“Learn Together. Build Together. Grow Together.”

</div>

