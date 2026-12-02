package class2;

public class Exercise6 {

	//Determine if a person is an adult.
	public static void main(String[] args) {
		
		int age = 18, legalAge = 18;
		boolean isAnAdult = false;
		
		if(age == legalAge) {
			System.out.println("It's legal");
			isAnAdult = true;

			if(age != legalAge) {
				System.out.println("It's illegal");
				isAnAdult = false;
			}
		}
		System.out.println(isAnAdult);
		
		

	}
}