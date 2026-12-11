package class3;
import java.util.*;
public class Exercise16 {
	
	/*
	 * Develop a program that allows the user to enter
	 * their password up to three times.
	 *
	 * If the password is correct, display "Welcome!"
	 *
	 * If the password is incorrect:
	 * - After the first failed attempt, display:
	 *   "You have two attempts left."
	 * - After the second failed attempt, display:
	 *   "Warning! Last chance!"
	 * - After the third failed attempt, display:
	 *   "Three incorrect attempts."
	 */
// Video minute: 1:55:38
	public static void main(String[] args) {
		
		Scanner console = new Scanner(System.in);
		
		int counter = 0;
		String password;
		
		do {
			System.out.println("Enter the password! Warning: You only have"
					+ "three attemps.");
			password = console.next();
			
			if (password.equals("123")) {
				System.out.println("Welcome!");
				break;
			
			}
			
			counter++;
			
			switch(counter) {
			case 1:
				System.out.println("Attention You have twp attemps");
				break;
			case 2:
				System.out.println("Attention: You have your last attemp");
				break;
			case 3:
				System.out.println("Three failed attemps");
				
			}
			
			
		}while(counter < 3);
		
		
		 console.close();
	}

}
