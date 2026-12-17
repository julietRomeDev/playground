package class3;

import java.util.*;

public class Exercise40 {

	/*
	 * Ask the user for a number and calculate the sum of all even numbers. From 1
	 * up to that number.
	 */

	public static void main(String[] args) {

		int numbers, sumOfNumbers = 0;
		Scanner console = new Scanner(System.in);
		System.out.println("Enter a number: ");
		numbers = console.nextInt();

		for (int i = 0; i <= numbers; i++) {

			if (i % 2 == 0) { // Check if a number is even
				sumOfNumbers += i;
			}
		}
		System.out.println("The sum is: " + sumOfNumbers);
		console.close();

	}

}
