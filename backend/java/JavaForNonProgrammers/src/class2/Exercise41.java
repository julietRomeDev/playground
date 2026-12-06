package class2;

public class Exercise41 {

	// Convert Kilometers -> Meters
	//         Meters -> Centimeters
	//         Kilograms -> Grams

	public static void main(String[] args) {
		
		int option = 3;
		double value = 2, result;

		switch (option) {
		case 1:
			result = value * 100;
			System.out.println("Meters: " + result);
			break;
		case 2:
			result = value * 100;
			System.out.println("Centimeters: " + result);
			break;
		case 3:
			result = value * 1000;
			System.out.println("Grams: " + result);
			break;

		default:
			System.out.println("ILLEGAL OPTION");

			
		}
	}
}