package class3;

import java.util.*;

public class Exercise30 {
/*
 * Create a calculator app with the followings operations:
 * 
 *  - Addition
 *  - Substraction
 *  - Multiplication
 *  - Division
 *  
 *  Add a menu that allow to exit by pressing 0
 * */
	public static void main(String[] args) {
		double number1, number2, result;
		int operation = 0;
		Scanner console = new Scanner(System.in);
		do {
			
			
			System.out.println("Enter the first number: ");
			number1 = console.nextDouble();
			System.out.println("Thanks, now, enter the second number: ");
			number2 = console.nextDouble();
			System.out.println("Thanks, now, enter an operation: ");
			System.out.println("1 - Addition, 2 Substraction, 3 Multiplication, ");
			System.out.println("4 Division");
			
			System.out.println("For exit press 0");
			
			operation = console.nextInt();
			
			switch(operation) {
			
			case 0:
				System.out.println("Bye!");
			break;
			case 1:
				result = number1 + number2;
				System.out.println("The addition is: " + result);
				break;
			case 2:
				result = number1 - number2;
				System.out.println("The substraction is: " + result);
				break;
			case 3:
				result = number1 * number2;
				System.out.println("The multiplication is: " + result);
				break;
			case 4:
				
				if(number2 != 0) {
					result = number1 / number2;
					System.out.println("The division is: " + result);
					
				}else {
					System.out.println("Error: Divison by zero");
					
				}
				break;
			default: 
				 System.out.println("Illegal operation!");
			}
			
			
		}while(operation != 0);
		console.close();

	}

}
