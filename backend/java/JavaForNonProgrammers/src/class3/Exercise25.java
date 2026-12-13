package class3;
import java.util.*;
public class Exercise25 {
	
	// Count how many positive number enter the user until the user enter a negative one
	// Use console.

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		int numbers = 1;
		int count = 0;
		
		while(numbers > 0) {
			
			System.out.println("Enter a number: ");
			numbers = scan.nextInt();
			
			if(numbers > 0) {
				count++;
				
			}
			
		}
		System.out.println("How many?: " + count);
	}

}
