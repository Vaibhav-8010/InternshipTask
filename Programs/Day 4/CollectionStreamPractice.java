import java.util.*;
import java.util.stream.Collectors;

public class CollectionStreamPractice {
    public static void main(String[] args) {
        // ArrayList to maintain ordered list of marks
        ArrayList<Integer> marksList = new ArrayList<>(Arrays.asList(68, 92, 74, 85, 59, 96));

        // HashMap mapping Roll Number -> Student Name
        HashMap<Integer, String> studentMap = new HashMap<>();
        studentMap.put(101, "Ananya");
        studentMap.put(102, "Vikram");
        studentMap.put(103, "Sneha");

        System.out.println("Lookup Roll 102 in HashMap: " + studentMap.get(102));

        // Using Java Streams to filter distinction marks (>= 75) and sort descending
        List<Integer> distinctionMarks = marksList.stream()
                .filter(m -> m >= 75)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println("All Marks: " + marksList);
        System.out.println("Distinction Marks (>=75, Sorted): " + distinctionMarks);
    }
}
