public class Lesson1 {
    public static void main(String[] args) {
        // ชนิดข้อมูลพื้นฐาน
        int age = 30;
        double salary = 50000.50;
        boolean isEmployed = true;
        char initial = 'A';

        // ชนิดข้อมูล Object (String)
        String name = "Somchai";

        // การแสดงผล
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Is Employed: " + isEmployed);
        System.out.println("Initial: " + initial);
        
        // ฉันอายุ 41 ปี
        int myAge = 41;
        System.out.println("My Age: " + myAge);
        String myCity = "Bangkok";
        System.out.println("My City: " + myCity);

        String name2 = "Krissada Chalermsook";
        int dateOfBirth = 17;
        double height = 175.5;
        char abbr = 'K';
        System.out.println("Name: " + name2 + ", Date of Birth: " + dateOfBirth + ", Height: " + height + ", Abbreviation: " + abbr);
        final double PI = 3.14159;
        System.out.println("Value of PI: " + PI);
    }
}
