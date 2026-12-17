package class3;
import java.util.*;
public class Exercise36 {
	
	/*
	 * Create a program for calculate the circle, square and triangle area
	 * Exit with 0
	 * */

	public static void main(String[] args) {
		
		Scanner console = new Scanner(System.in);
		double circleArea, squareArea, triangleArea, radius, base, height, side;
		int option;
				
		do {
			
			// Menu
			System.out.println("Select a Figure: ");
			System.out.println("1- Circle");
			System.out.println("2- Triangle");
			System.out.println("3- Square");
			System.out.println("0- Exit");
			
			option = console.nextInt();
			
			switch(option) {
			case 1:
				System.out.println("Circle area: (enter the radius)");
				radius = console.nextDouble();
				circleArea = Math.PI * Math.pow(radius, 2);
				System.out.println("Result: " + circleArea);
				break;
			case 2:
				System.out.println("Triangle area: (Enter the base)");
				base = console.nextDouble();
				System.out.println("Triangle area: (enter the height)");
				height = console.nextDouble();
				triangleArea = (base * height) / 2;
				System.out.println("Triangle area: " + triangleArea);
				
				break;
			case 3:
				System.out.println("Square area (Enter the side)");
				side = console.nextDouble();
				squareArea = side * side;
				System.out.println("Squarea area: " + squareArea);
	
				break;
			case 0:
				System.out.println("Bye");
				break;
				default:
					System.out.println("INVALID OPTION");
			}
		}while(option != 0);
		console.close();
		

	}

}
