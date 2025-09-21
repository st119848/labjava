public class Lesson3 {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Element at index " + i + ": " + numbers[i]);
        }
        System.out.println(numbers[2]); // แสดงผล 30
        numbers[2] = 35; // เปลี่ยนค่า index ที่ 2 เป็น 35
        System.out.println(numbers[2]); // แสดงผล 35
        
        String[] fruits = {"Apple", "Banana", "Cherry"};
        for(int i = 0; i< fruits.length; i++){
            System.out.println(fruits[i]);
        }
        System.out.println(fruits[2]);
    }
}
