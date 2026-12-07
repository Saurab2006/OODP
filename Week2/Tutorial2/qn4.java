package Week2.Tutorial2;
class Shape {
    String color;
    Shape(String color) {
        this.color = color;
    }
    void printArea() {
        System.out.println("Area of Shape");
    }
}

class Rectangle extends Shape {
    double length;
    double width;
    Rectangle(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }
    @Override
    void printArea() {
        double area = length * width;
        System.out.println("Rectangle Details:");
        System.out.println("Color: " + color);
        System.out.println("Area of Rectangle: " + area);
    }
}

class Square extends Shape {
    double side;
    Square(String color, double side) {
        super(color);
        this.side = side;
    }
    @Override
    void printArea() {
        double area = side * side;
        System.out.println("\nSquare Details:");
        System.out.println("Color: " + color);
        System.out.println("Area of Square: " + area);
    }
}
public class qn4 {

	public static void main(String[] args) {
		 Rectangle r = new Rectangle("Pink", 9, 1);
	        Square s = new Square("Skyblue", 4);
	        r.printArea();
	        s.printArea();
	}

}
