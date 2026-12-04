import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}

class StudentData {
    private int id;
    private String name;
    private double marks;

    public StudentData(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getMarks() { return marks; }

    @Override
    public String toString() {
        return String.format("ID: %-5d | Name: %-16s | Marks: %.2f", id, name, marks);
    }
}

public class StudentDataProcessorApp {
    private static ArrayList<StudentData> studentList = new ArrayList<>();
    private static HashMap<Integer, StudentData> studentMap = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Pre-populating sample records
        addRecordInternal(new StudentData(101, "Karan Mehta", 84.5));
        addRecordInternal(new StudentData(102, "Aditi Joshi", 93.0));
        addRecordInternal(new StudentData(103, "Nikhil Patil", 76.0));

        while (true) {
            System.out.println("\n=== STUDENT DATA PROCESSING SYSTEM ===");
            System.out.println("1. Add Student Record");
            System.out.println("2. Search by ID (HashMap Lookup)");
            System.out.println("3. Search by Name (Java Stream)");
            System.out.println("4. Sort Records by Name");
            System.out.println("5. Sort Records by Marks (High to Low)");
            System.out.println("6. Save Records to File (File Handling)");
            System.out.println("7. Exit");
            System.out.print("Select option: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1: addStudentWithValidation(); break;
                    case 2: searchById(); break;
                    case 3: searchByName(); break;
                    case 4: sortByName(); break;
                    case 5: sortByMarks(); break;
                    case 6: exportToFile(); break;
                    case 7:
                        System.out.println("Program closed.");
                        sc.close();
                        return;
                    default:
                        System.out.println("Please enter a valid choice (1-7).");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input Error: Menu option must be numeric.");
            }
        }
    }

    private static void addRecordInternal(StudentData s) {
        studentList.add(s);
        studentMap.put(s.getId(), s);
    }

    private static void addStudentWithValidation() {
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());
            if (studentMap.containsKey(id)) {
                throw new InvalidInputException("Student ID " + id + " already exists!");
            }

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) {
                throw new InvalidInputException("Name cannot be empty.");
            }

            System.out.print("Enter Marks (0 - 100): ");
            double marks = Double.parseDouble(sc.nextLine());
            if (marks < 0 || marks > 100) {
                throw new InvalidInputException("Marks must be between 0 and 100.");
            }

            addRecordInternal(new StudentData(id, name, marks));
            System.out.println("Record stored successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Validation Error: ID and Marks must be valid numbers.");
        } catch (InvalidInputException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }
    }

    private static void searchById() {
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());
            StudentData found = studentMap.get(id);
            if (found != null) {
                System.out.println("Record Found -> " + found);
            } else {
                System.out.println("No student found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a numeric ID.");
        }
    }

    private static void searchByName() {
        System.out.print("Enter name or keyword to search: ");
        String query = sc.nextLine().trim().toLowerCase();

        List<StudentData> matches = studentList.stream()
                .filter(s -> s.getName().toLowerCase().contains(query))
                .collect(Collectors.toList());

        if (matches.isEmpty()) {
            System.out.println("No matching student records found.");
        } else {
            System.out.println("--- Matching Records ---");
            matches.forEach(System.out::println);
        }
    }

    private static void sortByName() {
        System.out.println("--- Students Sorted by Name ---");
        studentList.stream()
                .sorted(Comparator.comparing(StudentData::getName, String.CASE_INSENSITIVE_ORDER))
                .forEach(System.out::println);
    }

    private static void sortByMarks() {
        System.out.println("--- Students Sorted by Marks (Descending) ---");
        studentList.stream()
                .sorted(Comparator.comparingDouble(StudentData::getMarks).reversed())
                .forEach(System.out::println);
    }

    private static void exportToFile() {
        try (FileWriter writer = new FileWriter("students_report.txt")) {
            for (StudentData s : studentList) {
                writer.write(s.toString() + System.lineSeparator());
            }
            System.out.println("Records saved to 'students_report.txt' successfully.");
        } catch (IOException e) {
            System.out.println("File Error: Unable to write file - " + e.getMessage());
        }
    }
}
