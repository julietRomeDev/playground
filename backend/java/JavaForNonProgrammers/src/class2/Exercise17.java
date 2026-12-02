package class2;

public class Exercise17 {

	//Determine is a person (by its age) it's an adult, a teenager or a kid

	public static void main(String[] args) {

		int age = 3;

		if (age  >= 18) {
			System.out.println("It's an adult!");
		}else{

			if (age >= 14) {
				System.out.println("It's a teenager!");
			}else {

				if (age >= 10) {
					System.out.println("It's a kid!");
				
				}else{

					if (age <= 4) {
						System.out.println("It's a baby!");
					}
				}
			}
		}
	}
	

}