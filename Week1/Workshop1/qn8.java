package Week1.Workshop1;
import java.util.Scanner;
public class qn8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 System.out.print("Enter first integer: ");
	        int num1 = sc.nextInt();
	        System.out.print("Enter second integer: ");
	        int num2 = sc.nextInt();
	        int addition = num1 + num2;
	        int subtraction = num1 - num2;
	        int multiplication = num1 * num2;
	        System.out.println("Addition = " + addition);
	        System.out.println("Subtraction = " + subtraction);
	        System.out.println("Multiplication = " + multiplication);
	        if (num2 != 0) {
	            double division = (double) num1 / num2;
	            System.out.println("Division = " + division);
	        } else {
	            System.out.println("Cannot divide by zero).");
	        }

	        sc.close();
		

	}

}
