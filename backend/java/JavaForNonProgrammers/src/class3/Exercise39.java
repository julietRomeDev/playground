package class3;
import java.util.*;
public class Exercise39 {

	/*
	 * Develop a program that allow's to student's scores until select
	 * the finish option. Then calculate the average.
	 */
	public static void main(String[] args) {
		Scanner console = new Scanner(System.in);
		double average = 0, scores = 0, sumOfScores = 0;
		int option = 0, counter = 0;
		
		
		do {
			System.out.println("===MENU===");
			System.out.println("1. Add score");
			System.out.println("2. Average score");
			System.out.println("0. Exit");
			
			option = console.nextInt();
			
			switch(option) {
			case 0:
				System.out.println("Bye.");
				average = 0;
				
				break;
			case 1:
				System.out.println("Enter score: ");
				scores = console.nextDouble();
				sumOfScores += scores;
				counter++;
				break;
			case 2:
				System.out.println("Average score: ");
				
				if(counter > 0) {
					average = sumOfScores / counter;
					System.out.println("Average of Scores: " + average);
				}else {
					System.out.println("No average detected.");
				}
				break;
				default:
					System.out.println("Invalid option.");
			}
			
		}while(option != 0);
	
		if(counter > 0 && sumOfScores > 0) {
			average = sumOfScores / counter;
			System.out.println("Average: " + average);
			
		}

	}

}
