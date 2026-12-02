package class2;

public class Exercise7 {
 
 	//Show a message if a number it's greater than 100

	public static void main(String[] args) {
		int number = 1000;

		if(number > 100) {
			System.out.println("The number: " + number + 
				" is greater than 100");
		}
		
		if(number < 100) {
			System.out.println("Then number: " + number + 
				" is minor than 100");
		}

		if (number == 100) {
			System.out.println("The number: " + number + 
				" is equal to 100");
		}
		
	}
}