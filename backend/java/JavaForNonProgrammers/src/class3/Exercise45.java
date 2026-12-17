package class3;

public class Exercise45 {
	
	// Show the first 20 numbers of Fibonacci sequence

	public static void main(String[] args) {
		
		int first = 0, second = 1, next = 0;
		
		for(int i = 0; i< 20; i++) {
			System.out.println("Actual number: " + first);
			next = first + second;
			first = second;
			second = next;
			
		}

	}

}
