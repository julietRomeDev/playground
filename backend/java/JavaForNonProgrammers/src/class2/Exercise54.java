package class2;

import java.util.*;

public class Exercise54 {

	// Create a Login: 
	/*
		Ask for username an password, then comparate with a established variables
		and demonstrate that it's correct.
	*/

	public static void main(String[] args) {
		
		String username, password, compareUser, comparePassword;
		username = "root";
		password = "toor";

		Scanner console = new Scanner(System.in);

		System.out.println("Enter the username to be compared: ");
		compareUser = console.next();
		System.out.println("Enter the password to be compared: ");
		comparePassword = console.next();

		if (username.equals(compareUser) && password.equals(comparePassword)) {
			System.out.println("Welcome!");			
		}else if(!username.equals(compareUser) && !password.equals(comparePassword)) {
			System.out.println("Sorry, wrong credentials!");
		}



	}
}