package class3;

import java.util.*;

public class Exercise12 {
		
	/*
	 * Print the sum of the values entered by console
	 * Exit with -1
	 */
	
	public static void main(String[] args) {
		
		Scanner console = new Scanner(System.in);
		
		int number, sumOfNumbers = 0;
		
	do {
		System.out.println("Enter the numbers or -1 to finish");
		number = console.nextInt();
		
		if(number != -1) {
			sumOfNumbers += number;
			
		}
		
		
	}while(number != -1);
		
	System.out.println(sumOfNumbers);
	
	console.close();
		
	}

}
