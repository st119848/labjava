// Lesson10.java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Lesson10 {
    public static void main(String[] args) {
        // List (ArrayList): เก็บข้อมูลที่มีลำดับและซ้ำกันได้
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Apple");
        System.out.println("Fruits list: " + fruits);

        // Set (HashSet): เก็บข้อมูลที่ไม่ซ้ำกัน
        Set<String> uniqueFruits = new HashSet<>(fruits);
        System.out.println("Unique fruits: " + uniqueFruits);

        // Map (HashMap): เก็บข้อมูลในรูปแบบ Key-Value
        Map<String, Integer> studentScores = new HashMap<>();
        studentScores.put("Somchai", 95);
        studentScores.put("Somsri", 88);
        System.out.println("Somchai's score: " + studentScores.get("Somchai"));

        List<String> names = new ArrayList<String>();
        names.add("A");
        names.add("b");
        names.add("c");
        names.add("d");
        System.out.println("Name list: " + names);

        Set<String> nameSet = new HashSet<String>();
        nameSet.add("A");
        nameSet.add("b");
        nameSet.add("A");
         System.out.println("Name Set: " + nameSet);
    }
}


