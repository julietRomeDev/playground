package class3;
import java.util.*;
public class Exercise27 {

	// Show the sum of the positive numbers;
	public static void main(String[] args) {
		
		int positiveNumbers = 0, consoleInput = 1;
		
		Scanner console = new Scanner(System.in);
		
		while(consoleInput != 0) {
			System.out.println("Enter a number: ");
			consoleInput = console.nextInt();
			
			
			if(consoleInput > 0) {
				//consoleInput += positiveNumbers;
				positiveNumbers += consoleInput;
				
			}
		}
		System.out.println("Sum of Positive Numbers: " + positiveNumbers);
		console.close();

	}

}
