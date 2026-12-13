package class3;
import java.util.*;
public class Exercise28 {
	
	// Ask user for numbers and determinate the average
	
	public static void main(String[] args) {
		int numbers = 1, sum = 0, counter = 0;
		double average;
		
		Scanner console = new Scanner(System.in);
		System.out.println("Enter the numbers: ");
		
		while(numbers != 0) {
			numbers = console.nextInt();
			
			if(numbers != 0) {
				sum += numbers;
				counter++;
				
			}
			
		}
		//Divide by Zero control
		if(counter > 0) {
			average = (double) sum / counter; //Casting
			System.out.println("Average: " + average);
		}else {
			System.out.println("Error: No numbers were entered. Average cannot be calculated.");
		}
		console.close();
	}
	

}