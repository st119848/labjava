public class Lesson8 {
    public static void main(String[] args) {
        Vehicle car1 = new Vehicle("Toyota", "Camry");
        Vehicle car2 = new ElectricCar("Nissan", "Leaf", 40);

        car1.startEngine(); // เรียกเมธอดของ Vehicle
        car2.startEngine(); // เรียกเมธอดของ ElectricCar

    }
}

// คลาสแม่
class Vehicle {
    protected String make;
    protected String model;

    public Vehicle(String make, String model) {
        this.make = make;
        this.model = model;
    }
    
    public void startEngine() {
        System.out.println("Engine started.");
    }
}

// คลาสลูกที่สืบทอดจาก Vehicle
class ElectricCar extends Vehicle {
    private int batteryCapacity;

    public ElectricCar(String make, String model, int batteryCapacity) {
        super(make, model); // เรียก constructor ของคลาสแม่
        this.batteryCapacity = batteryCapacity;
    }

    public void charge() {
        System.out.println("Charging the battery...");
    }
    public void startEngine() {
        System.out.println("Electric motor started silently.");
    }
   
}