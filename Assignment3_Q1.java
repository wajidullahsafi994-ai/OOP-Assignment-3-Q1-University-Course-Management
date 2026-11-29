
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Assignment3_Q1 {

    // Student Class
    static abstract class Student {
        protected String studentId, name, email;
        protected List<Enrollment> enrollments = new ArrayList<>();

        public Student(String id, String name, String email) {
            studentId = id;
            this.name = name;
            this.email = email;
        }

        public abstract void calculate_grade(double coursework, double exam);

        public void addEnrollment(Enrollment e) {
            if (!enrollments.contains(e)) enrollments.add(e);
        }

        public void removeEnrollment(Enrollment e) {
            enrollments.remove(e);
        }

        public void displayStudent() {
            System.out.println("ID: " + studentId + "\nName: " + name + "\nEmail: " + email);
        }

        public void displayCourses() {
            System.out.println("\nCourses of " + name + ":");
            for (Enrollment e : enrollments)
                System.out.println(e.getCourse().getCourseName());
        }
    }

    // UndergraduateStudent Class
    static class UndergraduateStudent extends Student {
        public UndergraduateStudent(String id, String name, String email) {
            super(id, name, email);
        }

        @Override
        public void calculate_grade(double coursework, double exam) {
            System.out.println("Undergraduate Grade: " + (coursework * 0.40 + exam * 0.60));
        }
    }

    // GraduateStudent Class
    static class GraduateStudent extends Student {
        private double thesisDefenseScore;

        public GraduateStudent(String id, String name, String email, double score) {
            super(id, name, email);
            thesisDefenseScore = score;
        }

        @Override
        public void calculate_grade(double coursework, double exam) {
            double average = (coursework + exam) / 2;
            System.out.println("Graduate Grade: " +
                    (average * 0.70 + thesisDefenseScore * 0.30));
        }
    }

    // ExchangeStudent Class
    static class ExchangeStudent extends Student {
        public ExchangeStudent(String id, String name, String email) {
            super(id, name, email);
        }

        @Override
        public void calculate_grade(double coursework, double exam) {
            double average = (coursework + exam) / 2;
            System.out.println("Exchange Result: " + (average >= 50 ? "PASS" : "FAIL"));
        }
    }

    // Material Class
    static abstract class Material {
        protected String title;

        public Material(String title) {
            this.title = title;
        }

        public abstract void display_content();
    }

    // Textbook Class
    static class Textbook extends Material {
        private String author;

        public Textbook(String title, String author) {
            super(title);
            this.author = author;
        }

        public void display_content() {
            System.out.println("Textbook: " + title + "\nAuthor: " + author);
        }
    }

    // VideoLecture Class
    static class VideoLecture extends Material {
        private String videoURL;
        private int duration;

        public VideoLecture(String title, String url, int duration) {
            super(title);
            videoURL = url;
            this.duration = duration;
        }

        public void display_content() {
            System.out.println("Video: " + title + "\nURL: " + videoURL);
            System.out.println("Duration: " + duration + " minutes");
            System.out.println("Streaming video lecture...");
        }
    }

    // Assignment Class
    static class Assignment extends Material {
        private LocalDate deadline;

        public Assignment(String title, LocalDate deadline) {
            super(title);
            this.deadline = deadline;
        }

        public void display_content() {
            System.out.println("Assignment: " + title + "\nDeadline: " + deadline);
        }
    }

    // Module Class
    static class Module {
        private String moduleName;
        private List<Material> materials = new ArrayList<>();

        public Module(String name) {
            moduleName = name;
        }

        public void addMaterial(Material m) {
            materials.add(m);
        }

        public void displayMaterials() {
            System.out.println("\nModule: " + moduleName);
            for (Material m : materials) {
                m.display_content();
                System.out.println("--------------------");
            }
        }
    }

    // Course Class
    static class Course {
        private String courseCode, courseName;
        private List<Module> modules = new ArrayList<>();
        private List<Enrollment> enrollments = new ArrayList<>();

        public Course(String code, String name) {
            courseCode = code;
            courseName = name;
        }

        public void addModule(Module m) {
            if (modules.size() < 5) modules.add(m);
            else System.out.println("Maximum 5 modules allowed.");
        }

        public void validateModules() {
            if (modules.size() < 3 || modules.size() > 5)
                throw new IllegalStateException("Course needs 3 to 5 modules.");
        }

        public void addEnrollment(Enrollment e) {
            if (!enrollments.contains(e)) enrollments.add(e);
        }

        public void removeEnrollment(Enrollment e) {
            enrollments.remove(e);
        }

        public String getCourseName() {
            return courseName;
        }

        public void displayStudents() {
            System.out.println("\nStudents in " + courseName + ":");
            for (Enrollment e : enrollments)
                System.out.println(e.getStudent().name);
        }

        public void displayCourseMaterials() {
            for (Module m : modules) m.displayMaterials();
        }

        public void deleteCourse() {
            System.out.println("\nDeleting " + courseName);
            for (Enrollment e : new ArrayList<>(enrollments))
                e.getStudent().removeEnrollment(e);
            enrollments.clear();
            modules.clear();
            System.out.println("Course modules and enrollments removed.");
        }
    }

    // Enrollment Class
    static class Enrollment {
        private Student student;
        private Course course;
        private LocalDate enrollmentDate;
        private double grade, participation;

        public Enrollment(Student student, Course course, double participation) {
            this.student = student;
            this.course = course;
            this.participation = participation;
            enrollmentDate = LocalDate.now();
            student.addEnrollment(this);
            course.addEnrollment(this);
        }

        public Student getStudent() { return student; }
        public Course getCourse() { return course; }
        public void setGrade(double grade) { this.grade = grade; }

        public void displayEnrollment() {
            System.out.println("\nStudent: " + student.name);
            System.out.println("Course: " + course.getCourseName());
            System.out.println("Date: " + enrollmentDate);
            System.out.println("Grade: " + grade);
            System.out.println("Participation: " + participation + "%");
        }
    }

    // Main Method
    public static void main(String[] args) {
        System.out.println("University Course Management System");

        Textbook book = new Textbook("Object Oriented Programming", "James Gosling");
        VideoLecture video = new VideoLecture("Java Inheritance", "www.example.com/java-inheritance", 45);
        Assignment assignment = new Assignment("OOP Assignment 3", LocalDate.of(2026, 12, 10));

        Module m1 = new Module("Introduction to OOP");
        Module m2 = new Module("Inheritance and Polymorphism");
        Module m3 = new Module("Composition and Aggregation");

        m1.addMaterial(book);
        m2.addMaterial(video);
        m3.addMaterial(assignment);

        Course course = new Course("CS301", "Object Oriented Programming");
        course.addModule(m1);
        course.addModule(m2);
        course.addModule(m3);
        course.validateModules();

        GraduateStudent graduate = new GraduateStudent("FA25-BCS-120", "Wajidullah Safi", "wajidullah@gmail.com", 85);
        ExchangeStudent exchange = new ExchangeStudent("E101", "John", "john@gmail.com");
        UndergraduateStudent undergraduate = new UndergraduateStudent("U101", "Ali", "ali@gmail.com");

        Enrollment e1 = new Enrollment(graduate, course, 90);
        Enrollment e2 = new Enrollment(exchange, course, 80);
        Enrollment e3 = new Enrollment(undergraduate, course, 95);

        e1.displayEnrollment();
        e2.displayEnrollment();
        e3.displayEnrollment();

        course.displayStudents();
        graduate.displayCourses();
        exchange.displayCourses();

        System.out.println("\nStudent Grades");
        Student[] students = {graduate, exchange, undergraduate};

        for (Student s : students) {
            s.displayStudent();
            s.calculate_grade(80, 90);
        }

        System.out.println("\nCourse Materials");
        course.displayCourseMaterials();

        System.out.println("\nComposition Test");
        course.deleteCourse();

        System.out.println("\nProgram Finished");
    }
}