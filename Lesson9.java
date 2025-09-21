// Lesson9.java
public class Lesson9 {
    public static void main(String[] args) {
        Animal dog = new Dog();
        dog.eat();
    }
}

abstract class Animal {
    abstract void eat();
}

class Dog extends Animal {
    @Override
    void eat() {
        System.out.println("eeeeeaaaatttt");
    }
}

