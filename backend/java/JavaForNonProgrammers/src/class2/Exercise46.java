package class2;

import java.util.*;

public class Exercise46 {

	// Ask for: Name, Surname and age. Then, show that info in console.

	public static void main(String[] args) {
		
		Scanner console = new Scanner(System.in);
		String name = null, surname = null;
		int age = 0;

		System.out.println("Enter a name:");
		name = console.next();
		System.out.println("Thanks, now, enter a surname");
		surname = console.next();
		System.out.println("Thanks, now, enter an age");
		age = console.nextInt();
		System.out.println("Thanks");

		System.out.println();
		System.out.println("YOUR DATA");
		System.out.println("Name: " + name + ", surname: " + surname + ", age: " + age);

	}
}