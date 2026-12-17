package class3;
import java.util.*;
public class Exercise31 {
	
	/*
	 * Ask for an age and determinate that it's between 0 and 120.
	 * */

	public static void main(String[] args) {
		
		String sufix = " years";
		int age;
		Scanner console = new Scanner(System.in);
		
		
		
		do {
			System.out.println("Enter an age: ");
			age = console.nextInt();
			
			if(age >= 0 && age <= 120) {
				System.out.println("The age: " + age + sufix +  " it's between 0 and 120");
			}else if(age > 120) {
				System.out.println("Age overflow");
				break;
			}
			
		}while(age < 0 || age > 120);
		console.close();
		
		

	}

}
