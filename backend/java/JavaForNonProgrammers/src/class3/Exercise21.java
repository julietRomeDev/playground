package class3;
import java.util.*;
public class Exercise21 {
	
	// Ask user for numbers until the user press 0
	
	public static void main(String[] args) {
		
		int numbers = -1, numbersEnterByUser = 0;
		Scanner scanner = new Scanner(System.in);
		
		while(numbers != 0) {
			System.out.println("Enter numbers, for exit press -0");
			numbers = scanner.nextInt();
			numbersEnterByUser += numbers;
			
		}
		System.out.println("Numbers: " + numbersEnterByUser);
		scanner.close();
		
	}

}
