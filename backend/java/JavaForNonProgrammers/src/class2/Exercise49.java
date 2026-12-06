package class2;

import java.util.*;

public class Exercise49 {

	// Area of a Circle: Ask the user for the radius and calculate the area using the constant
	//PI

	public static void main(String[] args) {
		
		final double PI = 3.141592653589793;
		double radius;
		double area;

		Scanner console = new Scanner(System.in);
		System.out.println("Enter the radius:");
		radius = console.nextDouble();

		area = PI * radius * radius;
		System.out.println("The area is: " + area);
	}
}