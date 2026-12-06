package class2;

public class Exercise45 {

	// Create a configuration menu:

	/*
		1. Update username
		2. Update password
		3. Change Language
		4. Logout
	*/

	public static void main(String[] args) {
		
		int option = 3;
		String username = "user1";
		String password = "123";
		String language = "en";
		boolean isLogged = true;

		System.out.println("Actual username: " + username);
		System.out.println("Actual password: " + password);
		System.out.println("Actual language: " + language);
		System.out.println("Login status: " + isLogged);


		switch(option) {
		case 1: 			
			username = "user2";
			break;

		case 2:
			password = "y2k2019";
			break;

		case 3:
			language = "es";
			break;

		case 4:
			if (option == 3) {
				System.out.println("Logged off");
				isLogged = false;
			}
			break;
		}

		System.out.println("Login status: " + isLogged);
		System.out.println("Username changed to: " + username);
		System.out.println("Logout in proces...");
		isLogged = false;

		System.out.println("Login status: " + isLogged);
		if (isLogged) {
			System.out.println("Password changed to: " + password);
			System.out.println("Password changed to: " + password);
			
		}
		
	}
}