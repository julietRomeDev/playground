package class3;

public class Exercise10 {

	// Print the multiply of
	// Odd numbers between
	// - 10 and 10

	public static void main(String[] args) {
	
		int number = -10;
		int result = 1;
		

		while(number <= 10) {
			if(number %2 != 0) {
				result *= number;

			}
			number++;
		}
		System.out.println("Result: " + result);


	}
}