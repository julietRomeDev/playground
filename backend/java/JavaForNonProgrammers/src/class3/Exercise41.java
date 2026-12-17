package class3;

import java.util.*;

public class Exercise41 {

	/*
	 * Ask for two numbers and show its value from the minor to the major skipping 3
	 * by 3
	 * 
	 */

	public static void main(String[] args) {
		Scanner console = new Scanner(System.in);
		int number = 0, number2 = 0;

		System.out.println("Enter the fist number: ");
		number = console.nextInt();
		System.out.println("Enter the second number: ");
		number2 = console.nextInt();

		if (number < number2) {

			for (int i = number; i <= number2; i += 3) {
				System.out.println(i);
			}

		} else {

			for (int i = number2; i <= number; i += 3) {
				System.out.println(i);
			}
		}

	}

}
