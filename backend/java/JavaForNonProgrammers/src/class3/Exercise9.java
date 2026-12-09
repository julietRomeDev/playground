package class3;

public class Exercise9 {

	// Print the add of odd numbers
	// of 1 to 25

	public static void main(String[] args) {
		
		int counter = 1;
		int finalOdd = 0;
		int finalEven = 0;

		while(counter <= 25) {
			if(counter %2 == 0) {
			finalEven += counter;	
			
			}else{
				finalOdd += counter; 

			}
						
			counter++;
		}	
		
		System.out.println("The add of odd numbers is: " + finalOdd);
		System.out.println("The add of even numbers is: " + finalEven);
	}	
}