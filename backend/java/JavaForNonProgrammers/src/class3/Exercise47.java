package class3;

import java.util.*;

public class Exercise47 {

	// Show all divisors of a number

	public static void main(String[] args) {
		Scanner console = new Scanner(System.in);
		int number = 14;
		System.out.println("Enter a number: ");
		number = console.nextInt();

		for (int i = 1; i <= number; i++) {
			if (number % i == 0) {
				System.out.println("The number: " + number + " is divisible by: " + i);
			}

		}

	}

}
