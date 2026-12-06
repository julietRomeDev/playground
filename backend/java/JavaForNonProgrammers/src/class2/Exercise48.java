package class2;

import java.util.*;

public class Exercise48 {

	//Calculator: Ask for two decimal numbers an show a menu with the followings parameters:
	/*
		+
		-
		*
		/

	*/
	
	public static void main(String[] args) {

		double number1 = 0, number2 = 0, result = 0;
		Scanner console = new Scanner(System.in);
		char operation = ' ';


		System.out.println("Give the first number:");
		number1 = console.nextDouble();
		System.out.println("Thanks, now, give the second number:");
		number2 = console.nextDouble();
		
		 System.out.println("Thanks, now, select an operation (+, -, *, /):");
        operation = console.next().charAt(0);

		
		switch (operation) {
		case '+':
			result = number1 + number2;
			break;
		case '-':
			result = number1 - number2;
			break;
		case '*':
			result = number1 * number2;
			break;
		case '/':
			result = number1 / number2;
			break;
		default:
			if (operation == ' ' && result != 0) {
				System.out.println("You must make a choice");
			}
			
		}
		System.out.println(result);
	}
}