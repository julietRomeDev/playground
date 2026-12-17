package class3;

import java.util.*;

public class Exercise43 {

	/*
	 * Ask for a number and display its multiplication table
	 */

	public static void main(String[] args) {

		Scanner console = new Scanner(System.in);

		int number, result;

		System.out.println("Enter a number: ");
		number = console.nextInt();

		for (int i = 0; i <= 10; i++) {
			result = i * number;
			System.out.println(i + " * " + number + " = " + result);
		}

	}

}
