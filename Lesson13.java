
// Lesson13.java
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Lesson13 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
        
        // ใช้ Streams และ Lambda เพื่อกรองข้อมูล
        List<String> filteredNames = names.stream()
            .filter(name -> name.startsWith("A")) // Lambda Expression // "Alice"
            .collect(Collectors.toList());
        System.out.println("Names starting with 'A': " + filteredNames);
        
        // ใช้ Streams และ Lambda เพื่อแปลงข้อมูล
        List<Integer> nameLengths = names.stream()
            .map(name -> name.length()) // Lambda Expression 
            .collect(Collectors.toList());
        System.out.println("Lengths of names: " + nameLengths);

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5,6, 7,8,9,10);
        List<Integer> evenNumbers = numbers.stream().filter(number -> number % 2 == 0).collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);
        List<Integer> oddNumbers = numbers.stream().filter(number -> number % 2 == 1).collect(Collectors.toList());
        System.out.println("Odd numbers: " + oddNumbers);
        List<Integer> doubleNumber = numbers.stream().map(number -> number * 2).collect(Collectors.toList());
        System.out.println("Doubled numbers: " + doubleNumber);
    }
    
}