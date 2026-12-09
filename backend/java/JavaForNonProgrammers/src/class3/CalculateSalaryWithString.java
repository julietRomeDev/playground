package class3;

import java.util.*;

public class CalculateSalaryWithString {

	public static void main(String[] args) {
		
		Scanner console = new Scanner(System.in);

		String category = "a";
		double salary;

		System.out.println("Enter category");
		category = console.next();

		System.out.println("Enter salary");
		salary = console.nextDouble();

		switch(category.toUpperCase()) {
		case "a":
			salary *= 1.50;
			break;
		case "b":
			salary *= 1.35;
			break;
		case "c":
			salary = 1.20;
		}
		System.out.println("Adjusted salary: " + salary);

	}
}