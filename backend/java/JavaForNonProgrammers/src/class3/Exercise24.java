package class3;

public class Exercise24 {

	public static void main(String[] args) {
		
		int number = 1, counter = 0;
		
		while(number <= 200) {
			
			if(number %2 == 0) {
				counter = counter + 1;
				
			}
			number++;
		}
		System.out.println(counter);
		

	}

}
