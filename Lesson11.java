public class Lesson11 {
    public static void main(String[] args) {
        // try-catch สำหรับจัดการข้อผิดพลาด
        try {
            int result = divide(10, 0);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.err.println("Error: " + e.getMessage());
        }

        // try-catch สำหรับ Custom Exception
        try {
            validateAge(20);
        } catch (InvalidAgeException e) {
            System.err.println("Validation Error: " + e.getMessage());
        } finally {
            System.out.println("This block always runs.");
        }

        try {
            validateName("XXX");
        } catch (InvalidNameException e) {
            System.err.println("Validation Error: " + e.getMessage());
        } finally {
            System.out.println("This block always runs 2.");
        }
    }

    public static int divide(int a, int b) {
        return a / b;
    }

    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or older.");
        }
    }
    public static void validateName(String name) throws InvalidNameException {
        if (name == "XXX"){
            throw new InvalidNameException("Name cannot be XXX.");
        }
    }
}

// สร้างไฟล์ Custom Exception: InvalidAgeException.java
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}
class InvalidNameException extends Exception{
    public InvalidNameException(String message) {
        super(message);
    }
}