package class3;

public class Exercise6 {

	// Print the numbers 1 to 30
	// Without print the numbers between
	// 10 and 20
	// One below other
	// Using || (OR)
	public static void main(String[] args) {
		
		int number = 1;

		while(number <= 30) {

			if (number <= 10 || number >= 30) {
				
				System.out.println(number);
				
			}
			number++;
		}
			
	}
}