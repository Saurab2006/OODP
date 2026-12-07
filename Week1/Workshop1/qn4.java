package Week1.Workshop1;

public class qn4 {

    public static void main(String[] args) {
        double a = 5.5;
        double b = 4;
        double c = 3;
        double s = (a + b + c) / 2;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        System.out.println("Semi-perimeter = " + s);
        System.out.println("Area of Triangle = " + area);

    }

}