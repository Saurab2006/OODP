package Week2.Workshop2;
abstract class Shape {
    abstract double area();
}
class Circle extends Shape {
    double radius = 3;
    @Override
    double area() {
        return 3.14 * radius * radius;
    }
}
class Rectangle extends Shape {
    double length = 5.5;
    double width = 5;
    @Override
    double area() {
        return length * width;
    }
}
public class qn7 {
    public static void main(String[] args) {
        Circle c = new Circle();
        Rectangle r = new Rectangle();
        System.out.println("Circle Area: " + c.area());
        System.out.println("Rectangle Area: " + r.area());
    }
}