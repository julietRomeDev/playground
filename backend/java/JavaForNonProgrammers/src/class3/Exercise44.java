package class3;
import java.util.*;
public class Exercise44 {

	/*
	 *  Ask the user a number a and calculate its !n
	 */
	public static void main(String[] args) {
		
		int number, result = 0, factorial = 1;
		Scanner console = new Scanner(System.in);
		System.out.println("Enter a number: ");
		number = console.nextInt();
		
		if(number == 0) {
			System.out.println("The factorial of zero is 1");
		}else if (number < 0){	
			System.out.println("Negative numbers not allowed.");
		}else {
			
			for(int i = 1; i <= number; i++) {
				factorial = factorial * i;
				result = factorial;
			}
			System.out.println("The factorial of: " + number + " is: " + result);
		}
	
	}

}
