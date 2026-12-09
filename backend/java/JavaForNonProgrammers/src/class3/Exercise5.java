package class3;

public class Exercise5 {

	// Print the numbers 1-0
	// Without 2, 5 and 9
	// One below the other

	public static void main(String[] args) {
		
		int number = 1;

		while(number <= 10) {
			
			if(number != 2 && number != 5 && number!= 9) {
			
			System.out.println(number);	
			
			}
			
			number++;
		}
	}
}