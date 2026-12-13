package class3;
import java.util.*;
public class Exercise22 {
	
	// Enter a Password until its correct

	public static void main(String[] args) {
		
		int password = 0, failedCounter = 0, correctPassword;
		correctPassword = 134;
		
		Scanner scanner = new Scanner(System.in);
		
		while(password != correctPassword) {
			
			System.out.println("Enter a password: ");
			password = scanner.nextInt();
			
			if(password != correctPassword) {
				failedCounter++;
			}else if(password == correctPassword) {
				break;
			
			}
			continue;
		}
		System.out.println("Pasword: " + password);
		System.out.println("Attempts: " + failedCounter);
	}

}
