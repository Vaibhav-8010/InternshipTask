class Student {
    // Private fields (Encapsulation)
    private int studentId;
    private String name;
    private String course;
    private double marks;

    // Default Constructor
    public Student() {
        this.studentId = 0;
        this.name = "Not Assigned";
        this.course = "General";
        this.marks = 0.0;
    }

    // Parameterized Constructor
    public Student(int studentId, String name, String course, double marks) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    // Getters and Setters
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        }
    }

    // Method Overloading: displayInfo()
    public void displayInfo() {
        System.out.println("ID: " + studentId + " | Name: " + name +
                           " | Course: " + course + " | Marks: " + marks);
    }

    public void displayInfo(boolean showGrade) {
        displayInfo();
        if (showGrade) {
            String grade = (marks >= 75) ? "A" : (marks >= 60) ? "B" : "C";
            System.out.println("Assigned Grade: " + grade);
        }
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Aarav Sharma", "Java Full Stack", 86.5);
        s1.displayInfo(true);
    }
}
