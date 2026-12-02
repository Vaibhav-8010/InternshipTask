import java.util.Scanner;

public class StudentManagementApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("==================================");
        System.out.println("  STUDENT MANAGEMENT APPLICATION");
        System.out.println("==================================");

        while (running) {
            System.out.println("\n------------- MAIN MENU ------------");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by Roll Number");
            System.out.println("4. Display Employee (OOP Demo)");
            System.out.println("5. Exit");

            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: addStudent(); break;
                case 2: manager.displayAllStudents(); break;
                case 3: searchStudent(); break;
                case 4: showEmployeeExample(); break;
                case 5:
                    System.out.println("Total students: " + manager.getStudentCount());
                    System.out.println("Thank you for using the application!");
                    running = false;
                    break;
                default: System.out.println("Invalid choice. Select 1 to 5.");
            }
        }
        scanner.close();
    }

    private static void addStudent() {
        System.out.println("\nEnter Student Information");
        int roll = readInt("Roll number: ");
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Course: ");
        String course = scanner.nextLine().trim();
        int age = readInt("Age: ");
        double marks = readDouble("Marks (0-100): ");

        if (roll <= 0 || name.isEmpty() || course.isEmpty() ||
                age < 0 || marks < 0 || marks > 100) {
            System.out.println("Invalid details. Please check the values.");
            return;
        }

        Student student = new Student(roll, name, course, age, marks);
        if (manager.addStudent(student))
            System.out.println("Student added successfully.");
        else
            System.out.println("A student with this roll number already exists.");
    }

    private static void searchStudent() {
        int roll = readInt("Enter roll number to search: ");
        Student student = manager.findStudent(roll);
        if (student != null) student.displayDetails();
        else System.out.println("Student not found.");
    }

    private static void showEmployeeExample() {
        Employee employee = new Employee(501, "Rahul Sharma", "IT", 28, 35000);
        // Parent reference holding a child object demonstrates runtime polymorphism.
        Person person = employee;
        person.displayDetails();
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid whole number."); }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try { return Double.parseDouble(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); }
        }
    }
}
