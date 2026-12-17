package class3;

import java.util.*;

public class Exercise34 {

	/*
	 * Ask the user for numbers and add those until the user presses 0.
	 */

	public static void main(String[] args) {

		int userNumber, addition = 0;
		boolean exit = false;
		Scanner console = new Scanner(System.in);

		do {
			System.out.println("Enter a number to be sum: ");
			System.out.println("INFO: PRESS 0 TO EXIT");

			userNumber = console.nextInt();

			if (userNumber == 0) {
				exit = true;
			} else {
				addition += userNumber;

			}

		} while (!exit);
		System.out.println("Result: " + addition);

	}

}
