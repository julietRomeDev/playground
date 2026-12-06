package class2;

public class Exercise29 {

	// Classify a number:
	/*
		Positive
		Negative
		Equal to Zero
	*/

	public static void main(String[] args) {
		
		int number;
		number = -20;

		if(number > 0) {
			System.out.println("Positive");
		}else if(number == 0) {
			System.out.println("Zero");
		}else if(number < 0) {
			System.out.println("Negative");
		} 
	}
}