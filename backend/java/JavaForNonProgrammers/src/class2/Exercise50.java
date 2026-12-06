package class2;

import java.util.*;

public class Exercise50 {

	// Temperature converter: Ask a temperature in Celsius and convert it to Farenheit.

	public static void main(String[] args) {
		
		double celsius;
		double farenheit;

		Scanner console = new Scanner(System.in);
		System.out.println("Enter a temperature in Celsius:");
		celsius = console.nextDouble();

		farenheit = (celsius * 1.8) + 32;
		System.out.println("Temperature in farenheit is: " + farenheit);

	}
}