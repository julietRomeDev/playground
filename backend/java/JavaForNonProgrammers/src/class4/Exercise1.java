package class4;

public class Exercise1 {

	// Inform the array of [index - value
	// Inform how many times appears the number 20
	// Totalize the vector
	// Show the odds numbers

	public static void main(String[] args) {

		int numbers[] = { 10, 20, 5, 15, 30, 20 };
		int totalizedArray = 0, totalOf20 = 0, oddNumbers = 0, higher = numbers[0];

		for (int i = 0; i < numbers.length; i++) {
			totalizedArray += numbers[i];
			System.out.println("Index: " + i + ", value: " + numbers[i]);

			if (numbers[i] == 20) {
				totalOf20++;
			}

			if (numbers[i] % 2 == 1) {
				oddNumbers++;
				System.out.println("Odd number: " + numbers[i]);

			}

			if (numbers[i] > higher) {
				higher = numbers[i];
			}

		}
		System.out.println("Total: " + totalizedArray);
		System.out.println("Quantity of 20: " + totalOf20);
		System.out.println("Quantity of odds: " + oddNumbers);
		System.out.println("Higher: " + higher);
	}
}
