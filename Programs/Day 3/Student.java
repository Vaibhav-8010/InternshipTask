public class Student extends Person {
    private int rollNumber;
    private String course;
    private double marks;

    public Student() {
        this(0, "Not provided", "Not provided", 0, 0);
    }

    public Student(int rollNumber, String name, String course, int age) {
        this(rollNumber, name, course, age, 0);
    }

    public Student(int rollNumber, String name, String course, int age, double marks) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.course = course;
        setMarks(marks);
    }

    public int getRollNumber() { return rollNumber; }
    public void setRollNumber(int rollNumber) {
        if (rollNumber > 0) this.rollNumber = rollNumber;
    }

    public String getCourse() { return course; }
    public void setCourse(String course) {
        if (course != null && !course.trim().isEmpty()) this.course = course.trim();
    }

    public double getMarks() { return marks; }
    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) this.marks = marks;
        else System.out.println("Marks must be between 0 and 100.");
    }

    // Method overloading
    public void updateAcademicDetails(String course) {
        setCourse(course);
    }

    public void updateAcademicDetails(String course, double marks) {
        setCourse(course);
        setMarks(marks);
    }

    public String calculateGrade() {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 40) return "D";
        return "F";
    }

    // Method overriding
    @Override
    public void displayDetails() {
        System.out.println("\n----- STUDENT DETAILS -----");
        System.out.println("Name        : " + getName());
        System.out.println("Age         : " + getAge());
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Course      : " + course);
        System.out.println("Marks       : " + marks);
        System.out.println("Grade       : " + calculateGrade());
    }
}
