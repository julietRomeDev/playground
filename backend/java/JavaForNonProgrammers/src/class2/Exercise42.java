package class2;

public class Exercise42 {

	// Show user type by its code:
	// 1. Administrator, 2. Guest, 3. User

	public static void main(String[] args) {
		
		char code;
		String userType;

		code = 'A';
		switch(code) {

		case 'A': 
			userType = "Administrator";
			System.out.println("You're Administrator");
			break;
		case 'G':
			userType = "Guest";
			System.out.println("You're Guest");
			break;
		case 'U': 
			userType = "User";
			System.out.println("You're an User");
		}	
	}
}