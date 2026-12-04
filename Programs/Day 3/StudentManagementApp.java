import java.util.ArrayList;
import java.util.Scanner;

class StudentRecord {
    private int id;
    private String name;
    private String branch;
    private double percentage;

    public StudentRecord(int id, String name, String branch, double percentage) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.percentage = percentage;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
    public double getPercentage() { return percentage; }
    public void setPercentage(double percentage) { this.percentage = percentage; }

    public void printDetails() {
        System.out.printf("ID: %-5d | Name: %-16s | Branch: %-12s | Score: %.2f%%%n",
                          id, name, branch, percentage);
    }
}

public class StudentManagementApp {
    private static ArrayList<StudentRecord> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 6: System.out.println("Exiting application..."); break;
                default: System.out.println("Invalid option. Try again.");
            }
        } while (choice != 6);
    }

    private static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Branch: ");
        String branch = sc.nextLine();
        System.out.print("Enter Percentage: ");
        double pct = sc.nextDouble();

        students.add(new StudentRecord(id, name, branch, pct));
        System.out.println("Student added successfully!");
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (StudentRecord s : students) {
            s.printDetails();
        }
    }

    private static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        int id = sc.nextInt();
        for (StudentRecord s : students) {
            if (s.getId() == id) {
                s.printDetails();
                return;
            }
        }
        System.out.println("Student with ID " + id + " not found.");
    }

    private static void updateStudent() {
        System.out.print("Enter Student ID to update percentage: ");
        int id = sc.nextInt();
        for (StudentRecord s : students) {
            if (s.getId() == id) {
                System.out.print("Enter new percentage: ");
                s.setPercentage(sc.nextDouble());
                System.out.println("Record updated successfully!");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    private static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }
}
