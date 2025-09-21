
// Lesson12.java
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Lesson12 {
    public static void main(String[] args) {
        String filename = "hello.txt";

        // เขียนไฟล์
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("Hello, Java I/O!");
            System.out.println("Successfully wrote to file.");
        } catch (IOException e) {
            System.err.println("An error occurred while writing.");
            e.printStackTrace();
        }

        // อ่านไฟล์
        try (Scanner scanner = new Scanner(new File(filename))) {
            System.out.println("Reading from file:");
            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }
        } catch (IOException e) {
            System.err.println("An error occurred while reading.");
            e.printStackTrace();
        }

        String filename2 = "data.txt";
        try {
            FileWriter writer2 = new FileWriter(filename2);
            writer2.write("Hello World");
            writer2.close();
        } catch (IOException e) {
            System.err.println("An error occurred while writing.");

        }
    }
}