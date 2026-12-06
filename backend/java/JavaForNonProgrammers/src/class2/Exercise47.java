package class2;

import java.util.*;

public class Exercise47 {

	// Addition of numbers: Create a software that ask for two numbers an make the addition

	public static void main(String[] args) {
		
		Scanner console = new Scanner(System.in);
		int number1 = 0, number2 = 0, result = 0;

		System.out.println("Give the first number:");
		number1 = console.nextInt();
		System.out.println("Thanks, now, give the second number:");
		number2 = console.nextInt();
		System.out.println("Thanks, this are the followings numbers:");
		System.out.println("Number 1: " + number1 + ", number2: " + number2);

		System.out.println();
		result = number1 + number2;
		System.out.println("Result: " + result);
	}
}