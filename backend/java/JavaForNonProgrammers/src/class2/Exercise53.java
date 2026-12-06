package class2;

import java.util.*;

public class Exercise53 {

	// Calculate the Average: Ask the user to enter three grades and calculate
	// student's Average

	public static void main(String[] args) {
		
		double grade1, grade2, grade3;
		double average;

		Scanner console = new Scanner(System.in);

		System.out.println("Enter the first grade: ");
		grade1 = console.nextDouble();
		System.out.println("Enter the second grade: ");
		grade2 = console.nextDouble();
		System.out.println("Enter the third grade: ");
		grade3 = console.nextDouble();

		average = (grade1 + grade2 + grade3) / 3;
		System.out.println("Student Averge: " + average);
	}
}