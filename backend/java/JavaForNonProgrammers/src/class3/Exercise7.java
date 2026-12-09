package class3;

public class Exercise7 {

	// Print the add numbers
	// of 1 to 25

	public static void main(String[] args) {
		
		int counter = 1;
		int finalOdd = 0;

		while(counter <= 25) {
			finalOdd += counter;			
			counter++;
		}	
		
		System.out.println("The add of odd numbers is: " + finalOdd);
	}	
}