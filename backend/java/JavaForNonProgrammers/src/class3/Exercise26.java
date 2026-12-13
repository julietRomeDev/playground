package class3;
import java.util.*;
public class Exercise26 {
	
	// Ask for a number and show its digits in reverse order
	
	public static void main(String[] args) {
		
		int numbers, digit;
		Scanner scan = new Scanner(System.in);
			
		System.out.println("Enter the digits: ");
		numbers = scan.nextInt();
		
		
		while(numbers > 0) {
			
			// Obtain last digit
			digit = numbers % 10;
			
			// Show the digit
			System.out.println("Digit: " + digit);
			
			
			// Delete the last digit
			numbers /= 10;
		}
	}

}
