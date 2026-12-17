package class3;

import java.util.*;

public class Exercise38 {

	/*
	 * Ask for a number and determinate if it's a prime
	 * 
	 * Prime numbers:
	 * 
	 * 
	 */

	public static void main(String[] args) {

		Scanner console = new Scanner(System.in);
		int number, divisor = 2;
		boolean isPrime = true;

		System.out.println("Enter a number: ");
		number = console.nextInt();

		if (number < 2) {
			isPrime = false;
		} else if (number == 2) {
			isPrime = true;
		} else {

			do {

				if (number % divisor == 0) {
					isPrime = false;
				} else {
					divisor++;
				}

			} while (divisor < number && isPrime);

		}

		if (isPrime) {
			System.out.println("the number: " + number + " It's prime");

		} else {
			System.out.println("the number: " + number + " it's not prime");
		}
	}

}
