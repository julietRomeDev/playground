package class3;
import java.util.*;
public class Exercise33 {
	
	/*
	 * Create a login system with four attemps available
	 */

	public static void main(String[] args) {
		
		String message = null;
		int validPassword = 123, password = 0, attemptRemains = 4;
		Scanner console = new Scanner(System.in);
		
		do {
			message = "Enter the password! Attemps remain: ";
			System.out.println(message + attemptRemains);
			password = console.nextInt();
			attemptRemains--;
			
			if(password == validPassword) {
				message = "Logged in!";
				System.out.print(message);
				break;
			}else {
				message = "wrong password!";
				System.out.println(message);
			}
			
			if(attemptRemains == 0) {
				System.out.println("No more left.");
			}
			
		}while(attemptRemains >  0);

	}

}
