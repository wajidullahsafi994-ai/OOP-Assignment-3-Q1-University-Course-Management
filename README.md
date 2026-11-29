<div align="center">

<img src="assets/university-hero.gif" alt="University Course Management System — Animated Campus Hero" width="100%" />

<br />

# UNIVERSITY MANAGEMENT SYSTEM

### *Where Students, Technology & Education Meet.*

<p>
  <img src="https://img.shields.io/badge/Language-Java-2563EB?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Course-CS301%20OOP-7C3AED?style=for-the-badge" alt="CS301 OOP" />
  <img src="https://img.shields.io/badge/Assignment-03%20%E2%80%A2%20Q1-0891B2?style=for-the-badge" alt="Assignment 3 Question 1" />
  <img src="https://img.shields.io/badge/Campus-COMSATS%20Islamabad-1E3A8A?style=for-the-badge" alt="COMSATS University Islamabad" />
</p>

</div>

---

## Welcome to Campus

Step inside a modern digital university campus designed to bring **Object-Oriented Programming** to life. Rather than presenting software architecture as abstract code alone, the **University Course Management System** models how students, courses, structured modules, learning resources, and enrollment records work together across a connected academic environment.

<div align="center">
  <img src="assets/campus/campus.png" alt="Wajidullah Safi, Faria Khan, and Aania Khan walking together on campus" width="100%" />
</div>

<br />

<table>
  <tr>
    <td align="center" width="33.33%">
      <img src="assets/characters/wajidullah.png" alt="Wajidullah Safi" width="220" />
      <br /><br />
      <strong>Wajidullah Safi</strong>
      <br />
      <code>Undergraduate Student</code>
      <br />
      <strong>ID:</strong> <code>FA25-BCS-120</code>
    </td>
    <td align="center" width="33.33%">
      <img src="assets/characters/faria.png" alt="Faria Khan" width="220" />
      <br /><br />
      <strong>Faria Khan</strong>
      <br />
      <code>Graduate Student</code>
      <br />
      <em>Example Student</em>
    </td>
    <td align="center" width="33.33%">
      <img src="assets/characters/aania.png" alt="Aania Khan" width="220" />
      <br /><br />
      <strong>Aania Khan</strong>
      <br />
      <code>Exchange Student</code>
      <br />
      <em>Example Student</em>
    </td>
  </tr>
</table>

> **Note:** *Wajidullah Safi (`FA25-BCS-120`), Faria Khan, and Aania Khan appear in this README as illustrated example student objects demonstrating the system's academic hierarchy.*

---

## University Dashboard

> **Demonstration Data Notice:** The metrics below reflect the **sample objects instantiated in `Assignment3_Q1.java`** to demonstrate object relationships and polymorphic behavior—not live university records.

<table>
  <thead>
    <tr>
      <th align="center" width="20%">Student Objects</th>
      <th align="center" width="20%">Active Courses</th>
      <th align="center" width="20%">Course Modules</th>
      <th align="center" width="20%">Learning Material Types</th>
      <th align="center" width="20%">Enrollment Links</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center">
        <h2>3</h2>
        <strong>Sample Students</strong>
        <br />
        <sub>Undergraduate, Graduate &amp; Exchange</sub>
      </td>
      <td align="center">
        <h2>1</h2>
        <strong>Core Course</strong>
        <br />
        <sub>CS301 — Object Oriented Programming</sub>
      </td>
      <td align="center">
        <h2>3</h2>
        <strong>Structured Modules</strong>
        <br />
        <sub>Composed within CS301</sub>
      </td>
      <td align="center">
        <h2>3</h2>
        <strong>Resource Subtypes</strong>
        <br />
        <sub>Textbook, VideoLecture &amp; Assignment</sub>
      </td>
      <td align="center">
        <h2>3</h2>
        <strong>Student–Course Links</strong>
        <br />
        <sub>Polymorphic Grade Evaluation</sub>
      </td>
    </tr>
  </tbody>
</table>

---

## Student Management

<div align="center">
  <img src="assets/sections/student-portal.png" alt="Student Management Portal" width="100%" />
</div>

<br />

The system models an abstract `Student` base class extended by three specialized student categories. Each subclass overrides the grade calculation contract to apply its own academic evaluation policy at runtime:

<table>
  <thead>
    <tr>
      <th align="left" width="33.33%">Undergraduate Student</th>
      <th align="left" width="33.33%">Graduate Student</th>
      <th align="left" width="33.33%">Exchange Student</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td valign="top">
        <strong>Class:</strong> <code>UndergraduateStudent</code>
        <br /><br />
        <strong>Sample Object:</strong> Wajidullah Safi (<code>FA25-BCS-120</code>)
        <br /><br />
        <strong>Grading Method:</strong> Evaluates course performance using standard undergraduate coursework and examination weighting rules.
      </td>
      <td valign="top">
        <strong>Class:</strong> <code>GraduateStudent</code>
        <br /><br />
        <strong>Sample Object:</strong> Faria Khan (<em>Example Student</em>)
        <br /><br />
        <strong>Grading Method:</strong> Applies stricter graduate-level evaluation thresholds and research/advanced assessment weighting.
      </td>
      <td valign="top">
        <strong>Class:</strong> <code>ExchangeStudent</code>
        <br /><br />
        <strong>Sample Object:</strong> Aania Khan (<em>Example Student</em>)
        <br /><br />
        <strong>Grading Method:</strong> Computes visiting-student standing adapted for international credit transfer and pass/credit evaluation.
      </td>
    </tr>
  </tbody>
</table>

---

## Explore the Campus

Take a visual tour across the four digital spaces where our computer science students collaborate, study, and build object-oriented software:

<table>
  <tr>
    <td width="50%" valign="top">
      <img src="assets/campus/campus.png" alt="Computer Science Department" width="100%" />
      <br /><br />
      <strong>1. Computer Science Department</strong>
      <br />
      The central academic hub where students begin their semester, register for <code>CS301</code>, and coordinate academic milestones.
    </td>
    <td width="50%" valign="top">
      <img src="assets/campus/computer-lab.png" alt="Computer Laboratory" width="100%" />
      <br /><br />
      <strong>2. Computer Laboratory</strong>
      <br />
      Equipped with modern workstations where students write, compile, and test Java classes in <code>Assignment3_Q1.java</code>.
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <img src="assets/campus/library.png" alt="University Library" width="100%" />
      <br /><br />
      <strong>3. University Library</strong>
      <br />
      A quiet collaborative space where students review OOP textbooks, analyze class hierarchies, and prepare module deliverables.
    </td>
    <td width="50%" valign="top">
      <img src="assets/campus/classroom.png" alt="Lecture Room" width="100%" />
      <br /><br />
      <strong>4. Lecture Room</strong>
      <br />
      Interactive lecture hall where core concepts—from abstraction to composition and aggregation—are taught and demonstrated.
    </td>
  </tr>
</table>

---

## Course Management

<div align="center">
  <img src="assets/sections/course-management.png" alt="Course Management Modules" width="100%" />
</div>

<br />

### `CS301` — Object Oriented Programming

Each `Course` owns a structured sequence of `Module` components via **Composition**, organizing the syllabus into three progressive learning units:

<table>
  <thead>
    <tr>
      <th align="left" width="33.33%">Module 01</th>
      <th align="left" width="33.33%">Module 02</th>
      <th align="left" width="33.33%">Module 03</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td valign="top">
        <strong>Introduction to OOP</strong>
        <br /><br />
        Covers classes, objects, encapsulation, attributes, constructors, and clean domain modeling for real-world university entities.
      </td>
      <td valign="top">
        <strong>Inheritance and Polymorphism</strong>
        <br /><br />
        Demonstrates base-to-subclass hierarchies (<code>Student</code> and <code>LearningMaterial</code>), method overriding, and dynamic dispatch.
      </td>
      <td valign="top">
        <strong>Composition and Aggregation</strong>
        <br /><br />
        Contrasts strict lifecycle ownership (<code>Course</code> &rarr; <code>Module</code>) with shared independent references (<code>Module</code> &rarr; <code>LearningMaterial</code>).
      </td>
    </tr>
  </tbody>
</table>

---

## Digital Learning Center

<div align="center">
  <img src="assets/sections/learning-center.png" alt="Digital Learning Center" width="100%" />
</div>

<br />

Course modules aggregate specialized resources derived from the abstract `LearningMaterial` class, enabling unified handling of diverse academic content:

<table>
  <thead>
    <tr>
      <th align="left" width="33.33%">Textbooks</th>
      <th align="left" width="33.33%">Video Lectures</th>
      <th align="left" width="33.33%">Assignments</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td valign="top">
        <strong>Class:</strong> <code>Textbook</code>
        <br /><br />
        Models foundational reading references, author/edition metadata, and structured chapter study guides attached to course modules.
      </td>
      <td valign="top">
        <strong>Class:</strong> <code>VideoLecture</code>
        <br /><br />
        Represents recorded instructional sessions, topic walkthroughs, and playback duration metadata for self-paced student review.
      </td>
      <td valign="top">
        <strong>Class:</strong> <code>Assignment</code>
        <br /><br />
        Encapsulates hands-on programming exercises, problem specifications, and graded coursework deliverables used in student evaluation.
      </td>
    </tr>
  </tbody>
</table>

---

## System Architecture

```mermaid
flowchart TD
    US["University System"]

    US --> SM["Student Management"]
    SM --> UG["UndergraduateStudent"]
    SM --> GR["GraduateStudent"]
    SM --> EX["ExchangeStudent"]

    US --> CM["Course Management (CS301)"]
    CM --> MOD["Modules (3 Core Units)"]
    MOD --> TB["Textbook"]
    MOD --> VL["VideoLecture"]
    MOD --> ASG["Assignment"]

    STU["Student"] --> ENR["Enrollment"]
    CRS["Course"] --> ENR
    ENR --> GC["Polymorphic Grade Calculation"]

    classDef primary fill:#1D4ED8,stroke:#1E3A8A,color:#FFFFFF,stroke-width:2px;
    classDef secondary fill:#6D28D9,stroke:#4C1D95,color:#FFFFFF,stroke-width:2px;
    classDef accent fill:#0891B2,stroke:#155E75,color:#FFFFFF,stroke-width:2px;
    classDef leaf fill:#EFF6FF,stroke:#3B82F6,color:#1E3A8A,stroke-width:1.5px;

    class US primary;
    class SM,CM,ENR secondary;
    class MOD,GC accent;
    class UG,GR,EX,TB,VL,ASG,STU,CRS leaf;
```

---

## OOP Concepts Implemented

<table>
  <tr>
    <td width="50%" valign="top">
      <strong>1. Inheritance</strong>
      <br />
      <code>UndergraduateStudent</code>, <code>GraduateStudent</code>, and <code>ExchangeStudent</code> extend <code>Student</code>; <code>Textbook</code>, <code>VideoLecture</code>, and <code>Assignment</code> extend <code>LearningMaterial</code> to reuse shared attributes and behaviors.
    </td>
    <td width="50%" valign="top">
      <strong>2. Abstraction</strong>
      <br />
      Abstract parent classes (<code>Student</code> and <code>LearningMaterial</code>) define high-level templates and abstract evaluation/display methods while hiding subclass-specific implementation details.
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <strong>3. Polymorphism</strong>
      <br />
      Invoking grade calculation or resource display on base-type references dynamically dispatches to the overridden method of each concrete student or learning material subclass at runtime.
    </td>
    <td width="50%" valign="top">
      <strong>4. Composition</strong>
      <br />
      <code>Course</code> (<code>CS301</code>) directly owns its <code>Module</code> instances; modules represent integral parts of the course syllabus whose lifecycle is bound to the parent course.
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <strong>5. Aggregation</strong>
      <br />
      <code>Module</code> references <code>LearningMaterial</code> objects (<code>Textbook</code>, <code>VideoLecture</code>, <code>Assignment</code>) that are created independently and can exist outside a single module.
    </td>
    <td width="50%" valign="top">
      <strong>6. Association</strong>
      <br />
      <code>Enrollment</code> connects independent <code>Student</code> and <code>Course</code> objects, coordinating registration status and invoking polymorphic grade calculation for each enrolled student.
    </td>
  </tr>
</table>

---

## Technologies

<table>
  <thead>
    <tr>
      <th align="center" width="25%">Java</th>
      <th align="center" width="25%">VS Code</th>
      <th align="center" width="25%">Git</th>
      <th align="center" width="25%">GitHub</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center">Core OOP implementation (<code>Assignment3_Q1.java</code>)</td>
      <td align="center">Primary IDE for writing, debugging, and compiling Java code</td>
      <td align="center">Distributed local version control and commit history</td>
      <td align="center">Cloud repository hosting and visual documentation</td>
    </tr>
  </tbody>
</table>

---

## Run the Project

Clone the repository, compile `Assignment3_Q1.java`, and run the demonstration from your terminal:

```bash
git clone [https://github.com/wajidullahsafi994-ai/OOP-Assignment-3-Q1-University-Course-Management.git](https://github.com/wajidullahsafi994-ai/OOP-Assignment-3-Q1-University-Course-Management.git)
cd OOP-Assignment-3-Q1-University-Course-Management
javac Assignment3_Q1.java
java Assignment3_Q1
```

---

<div align="center">

<img src="assets/graduation.gif" alt="Graduation Celebration — University Course Management System" width="100%" />

<br />

### Wajidullah Safi
**`FA25-BCS-120`** • Computer Science Student  
**COMSATS University Islamabad**

<br />

**"Learn Together. Build Together. Grow Together."**

</div>
