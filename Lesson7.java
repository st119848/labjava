public class Lesson7 {
    public static void main(String[] args) {
        Circle circle = new Circle("Red", 7.0);
        System.out.println("Color " + circle.getColor());
    }
}

class Shape{
    protected String color;
    public String getColor(){
        return this.color;
    }
}
class Circle extends Shape{
    protected double radius;
    public Circle(String color, double radius){
        this.color = color;
        this.radius = radius;
    }

}