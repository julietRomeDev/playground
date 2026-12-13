package class3;
import java.util.Scanner;
public class Exercise29 {
	
	// Develop a program that determinate if a number is a palindrome
	
	
	public static void main(String[] args) {
		int number = 1, reversedNumber = 0, originalNumber, digit;
		
		Scanner console = new Scanner(System.in);
		System.out.println("Enter a number:");
		number = console.nextInt();
		originalNumber = number;
		
		while(number > 0) {
			digit = number % 10;
			reversedNumber = reversedNumber * 10 + digit;
			number = number / 10;
		}
		
		if(originalNumber == reversedNumber) {
			System.out.println("The number: " + originalNumber + " is a palindrome number");
		}else {
			System.out.println("The number: " + originalNumber + " isn't a palindrome number");
		}
		console.close();

	}

}
