package class3;

public class Exercise48 {

	// Show all prime numbers between 1 and 200

	public static void main(String[] args) {
		int i, j;
		for (i = 2; i <= 200; i++) {
			
			int counter = 0;
			String isDivisible = "";
			
			for (j = 1; j <= i; j++) {
				
				if (i % j == 0) {
					counter++;
					isDivisible += j + " and ";

				}

			}
			if (counter == 2) {
				System.out.println("The number: " + i + " is divisible by: " + isDivisible);
			}
		}

	}

}
