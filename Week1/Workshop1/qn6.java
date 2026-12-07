package Week1.Workshop1;
import java.util.Scanner;
public class qn6 {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the temperature in celsius");
	double celsius = sc.nextDouble();
	double fahrenheit = (celsius * 9/5) + 32;
	 System.out.println("Temperature in Fahrenheit = " + fahrenheit);
     sc.close();	

	}

}
