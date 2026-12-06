package class2;

import java.util.*;

public class Exercise52 {

	// Ask two numbers and determinate if its odd or even

	public static void main(String[] args) {
		
		Scanner console = new Scanner(System.in);
		int number;

		System.out.println("Enter a number (positive)");
		number = console.nextInt();

		if (number %2 == 0) {
			System.out.println("The number: " + number + " is odd");
		}else {
			System.out.println("The number: " + number + " is even");
		}


	}
}