package class3;

import java.util.*;

public class CalculateSalary {

	public static void main(String[] args) {
		
		Scanner console = new Scanner(System.in);

		char category;
		double salary;

		System.out.println("Enter category");
		category = console.next().charAt(0);

		System.out.println("Enter salary");
		salary = console.nextDouble();

		switch(Character.toLowerCase(category) ) {
		case 'a':
			salary *= 1.50;
			break;
		case 'b':
			salary *= 1.35;
			break;
		case 'c':
			salary = 1.20;
		}
		System.out.println("Adjusted salary: " + salary);

	}
}