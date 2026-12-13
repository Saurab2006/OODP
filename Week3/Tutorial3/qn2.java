package Week3.Tutorial3;
class AreaCalculator {
    public void calculateArea(double length, double width) {
        double area = length * width;
        System.out.println("Area of Rectangle: " + area);
    }
    public void calculateArea(double side) {
        double area = side * side;
        System.out.println("Area of Square: " + area);
    }
    public void calculateArea(double base, double height, boolean isTriangle) {
        double area = 0.5 * base * height;
        System.out.println("Area of Triangle: " + area);
    }
}
public class qn2 {

    public static void main(String[] args) {
        AreaCalculator obj = new AreaCalculator();
        obj.calculateArea(10, 5);
        obj.calculateArea(4);
        obj.calculateArea(8, 6, true);
    }
}
