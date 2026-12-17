package class3;

import java.util.*;

public class Exercise46 {

	// Ask the user for numbers, and determinate wich is the lower and higher.

	public static void main(String[] args) {

		int higherNumber = 0;
		int lowerNumber = 0;
		int userNumber = 0;
		Scanner console = new Scanner(System.in);

		for (int i = 0; i <= 12; i++) {
			System.out.println("Enter a number: ");
			userNumber = console.nextInt();

			if (i == 0) {
				higherNumber = userNumber;
				lowerNumber = userNumber;

			} else {

				if (userNumber > higherNumber) {
					higherNumber = userNumber;
				}	

				if (userNumber < lowerNumber) {
					lowerNumber = userNumber;
				}
				

			}

		}
		System.out.println("Lower user number: " + lowerNumber);
		System.out.println("Higher user number: " + higherNumber);
	}
}
