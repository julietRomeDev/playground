package class2;

public class Exercise22 {

	// Determine if a persona can login into a system depending its age
	// Minium age: 18
	public static void main(String[] args) {
		
		//Matrix Service PC - Managment System
		int minimumAge = 18;

		if(minimumAge >= 18) {
		System.out.println("Welcome to matrix!");
		}

		if(minimumAge >= 18) {
			System.out.println("Welcome! You're 18 or older!");
		}else{

			if (minimumAge < 18) {
				System.out.println("Sorry! You cannot enter.");
			}
		}
	}
}