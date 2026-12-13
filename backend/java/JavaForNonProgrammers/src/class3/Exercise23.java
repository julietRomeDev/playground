package class3;
import java.util.*;
public class Exercise23 {
	
	//Calculate the factorial of a number
	
	public static void main(String[] args) {
		Scanner console = new Scanner(System.in);
		int number, factorial = 1, counter;
		
		System.out.println("Enter a number:" );
		number = console.nextInt();
		counter = number;
		while(counter > 0) {
			
			factorial *= counter;
			counter--;
		}
		System.out.println("Factorial: " + factorial);
		console.close();
	}

}
