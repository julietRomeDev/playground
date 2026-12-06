package class2;

import java.util.*;

public class Exercise51 {

	// Ask the age and determinate if the person is an adult or not

	public static void main(String[] args) {
		
		int age;
		Scanner console = new Scanner(System.in);

		System.out.println("Enter your age:");
		age = console.nextInt();

		if (age >= 18) {
			System.out.println("You're an adult");
		}else {
			System.out.println("You're a kid");
		}
	}
}