package class2;

public class Exercise39 {

	// Create a menu with the following items:

	/*
		Login
		Register
		Recover Password
		Exit
	*/

	public static void main(String[] args) {
		
		String username = null;
		String email = null;
		String password = null;
		int exit = 0;
		int option = 4;

		switch(option) {
		case 1:
			if (option == 1) {
				System.out.println("Welcome! Please, enter the username");
				
			}
		case 2:
			if (option == 2) {
				System.out.println("Welcome! Please, enter your data: " );
				
			}

		case 3:
			if (option == 3) {
				System.out.println("Dont worry, you can recover your password here!");
				
			}

		case 4:
			if (option == 4) {
				exit = 1;
				System.out.println("Goodbye!");
			}
		}
	}

}