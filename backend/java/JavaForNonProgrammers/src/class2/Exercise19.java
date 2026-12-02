package class2;

public class Exercise19 {

	// Calculate if an alumn approved an assignment
	// Minimum score: 6

	public static void main(String[] args) {
		
		int minimumScore = 6, alumnScore = 5;

		if(alumnScore >= minimumScore) {
			System.out.println("Approved!");
		}else{

			if (alumnScore < minimumScore) {
				System.out.println("Not approved!");
			}
		}
	}
}