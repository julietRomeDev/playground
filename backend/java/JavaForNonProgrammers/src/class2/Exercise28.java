package class2;

public class Exercise28 {

	// Determine an age category:

	/*
		Less than 13: Kid
		13 to 17: Teenager
		18 to 59: Adult
		60+     : Ancient
	*/

	public static void main(String[] args) {
		
		int age;
		age = 12;

		if (age >= 13 && age <= 17) {
			System.out.println("Age: " + age + ", category: " + "Teenager");
			
		}else if(age >= 18 && age <= 59) {
			System.out.println("Age: " + age + ", category: " + "Adult");

		}else if(age > 59) {
			System.out.println("Age: " + age + ", category: " + "Ancient");
		}else if(age < 18) {
			System.out.println("Age: " + age + ", category: " + "Kid");
		}
	}
}