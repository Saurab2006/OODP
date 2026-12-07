package Week1.Workshop1;
import  java.util.Scanner;

public class qn5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the length of one side");
		double side = sc.nextDouble();
		double area = side * side;
        System.out.println("Area of the square = " + area);
        sc.close();

	}

}
