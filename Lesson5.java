public class Lesson5 {
    public static void main(String[] args) {
        Student student1 = new Student("Alice", 20);
        System.out.println("Student Name: " + student1.name );
    }
}


class Student{
    String name;
    int age; 
    
    public Student(String name, int age){
        this.name = name;
        this.age = age;
    }
}