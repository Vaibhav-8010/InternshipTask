import java.util.Arrays;
import java.util.Scanner;

public class ArrayStringExceptionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] courses = {"Java", "Spring Boot", "React.js", "SQL", "HTML & CSS"};
        Arrays.sort(courses); // Sorting String array alphabetically

        System.out.println("Available Modules (Sorted): " + Arrays.toString(courses));

        try {
            System.out.print("Enter module index (0 to " + (courses.length - 1) + "): ");
            int index = Integer.parseInt(sc.nextLine());
            String selected = courses[index];
            System.out.println("Selected Module: " + selected.toUpperCase() +
                               " (Length: " + selected.length() + ")");
        } catch (NumberFormatException e) {
            System.out.println("Invalid Input Error: Please enter a valid integer number.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Range Error: Index must be between 0 and " + (courses.length - 1));
        } finally {
            sc.close();
        }
    }
}
