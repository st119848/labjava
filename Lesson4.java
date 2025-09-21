public class Lesson4 {
    public static void main(String[] args) {
    //    greet("Oak");
    int area = calculateArea(14, 15);
    System.out.println("Area: " + area);
    }
    public static void sayHello(String name){
        System.out.println("Hello, " + name + "!");
    }
    public static int add(int a, int b){
        return a + b;
    }
    public static void greet(String name){
        System.out.println("Hello " + name + "!");
    }
    public static int calculateArea(int width, int height){
        return width * height;
    }
}
