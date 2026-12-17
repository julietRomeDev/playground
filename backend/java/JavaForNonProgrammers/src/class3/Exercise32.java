package class3;

import java.util.*;

public class Exercise32 {
	/*
	 * Create a menu for convert temperatures from Celsius to Farenehite
	 */
	public static void main(String[] args) {

		double temperature = 0;
		double conversion = 0;
		int option;
		String sufix;
		Scanner console = new Scanner(System.in);

		// menu

		do {

			System.out.println("Enter an option:");
			System.out.println("1 - C to F");
			System.out.println("2 - F to C");
			System.out.println("Enter 3 to exit");
			option = console.nextInt();

			switch (option) {
			case 1:
				System.out.println("Enter a temperature in C");
				temperature = console.nextDouble();
				conversion = (temperature * 9 / 5) + 32;
				sufix = "F";
				System.out.println("Converted temperature: " + conversion + " " + sufix);
				break;
			case 2:
				System.out.println("Enter a temperature in F");
				temperature = console.nextDouble();
				conversion = (temperature - 32) * 5 / 9;
				sufix = "C";
				System.out.println("Converted temperature: " + conversion + " " + sufix);
				break;
			case 3:
				System.out.println("Bye");
				if (temperature == 0 && conversion == 0) {
					System.out.println("Finished program");
				}
			default:
				if (option > 3) {
					System.out.println("Invalid option");

				}
			}

		} while (option != 3);

		console.close();
	}

}
