package class3;

public class Exercise8 {

	// Print the add of even numbers
	// of 1 to 25

	public static void main(String[] args) {
		
		int counter = 1;
		int finalEven = 0;

		while(counter <= 25) {
			if(counter %2 == 0) {
			finalEven += counter;	
			
			}
						
			counter++;
		}	
		
		System.out.println("The add of even numbers is: " + finalEven);
	}	
}