import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

public class StudentDataApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Student> students = new ArrayList<>();
    private static final HashMap<Integer, Student> studentMap = new HashMap<>();
    private static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        loadFromFile();

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchById();
                    break;
                case 4:
                    searchByName();
                    break;
                case 5:
                    sortByName();
                    break;
                case 6:
                    sortByMarks();
                    break;
                case 7:
                    saveToFile();
                    break;
                case 8:
                    saveToFile();
                    System.out.println("Application closed.");
                    running = false;
                    break;
                default:
                    System.out.println("Please select a number from 1 to 8.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\\n====== STUDENT DATA PROCESSING ======");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Search Student by Name");
        System.out.println("5. Sort Students by Name");
        System.out.println("6. Sort Students by Marks");
        System.out.println("7. Save Records to File");
        System.out.println("8. Save and Exit");
    }

    private static void addStudent() {
        int id = readInt("Enter student ID: ");

        if (id <= 0) {
            System.out.println("ID must be greater than zero.");
            return;
        }
        if (studentMap.containsKey(id)) {
            System.out.println("This ID already exists.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        double marks = readDouble("Enter marks (0-100): ");
        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100.");
            return;
        }

        Student student = new Student(id, name, marks);
        students.add(student);
        studentMap.put(id, student);
        System.out.println("Student added successfully.");
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\\n----- STUDENT RECORDS -----");
        // Java Stream: forEach processes each student in the collection.
        students.stream().forEach(Student::display);
    }

    private static void searchById() {
        int id = readInt("Enter ID to search: ");
        Student student = studentMap.get(id);

        if (student != null) {
            student.display();
        } else {
            System.out.println("Student not found.");
        }
    }

    private static void searchByName() {
        System.out.print("Enter name to search: ");
        String searchName = scanner.nextLine().trim();

        // Stream filter searches names without case sensitivity.
        boolean found = students.stream()
                .filter(s -> s.getName().equalsIgnoreCase(searchName))
                .peek(Student::display)
                .findAny()
                .isPresent();

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    private static void sortByName() {
        students.sort(Comparator.comparing(
                s -> s.getName().toLowerCase()
        ));

        System.out.println("Students sorted by name:");
        viewStudents();
    }

    private static void sortByMarks() {
        students.sort(Comparator.comparingDouble(Student::getMarks).reversed());

        System.out.println("Students sorted by marks (highest first):");
        viewStudents();
    }

    private static void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student student : students) {
                writer.write(student.toFileLine());
                writer.newLine();
            }
            System.out.println("Records saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Unable to save records: " + e.getMessage());
        }
    }

    private static void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");

                if (values.length == 3) {
                    try {
                        int id = Integer.parseInt(values[0]);
                        String name = values[1];
                        double marks = Double.parseDouble(values[2]);

                        if (id > 0 && marks >= 0 && marks <= 100
                                && !studentMap.containsKey(id)) {
                            Student student = new Student(id, name, marks);
                            students.add(student);
                            studentMap.put(id, student);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Skipped an invalid record in the file.");
                    }
                }
            }

            if (!students.isEmpty()) {
                System.out.println("Existing student records loaded from file.");
            }
        } catch (IOException e) {
            // The file may not exist on the first run.
            System.out.println("No previous data file found. Starting with an empty list.");
        }
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a numeric value.");
            }
        }
    }
}
