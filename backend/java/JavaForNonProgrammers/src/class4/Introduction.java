package class4;

public class Introduction {

	public static void main(String[] args) {
		
		int[] numbers; //Array creation
		int numbers2[] = {8, 9, 4, 5}; //Another way
		int total = 0;
		numbers = new int[3];
		// Value Assignment
		numbers[0] = 1;
		numbers[1] = 2;
		numbers[2] = 3;
		
//		System.out.println("Length of array: " + numbers.length);
		
//		for(int i = 0; i < numbers.length; i++) {
//			System.out.println(numbers[i]);
//		}
		
//		for(int i = 0; i < numbers.length; i++) {
//			System.out.println(numbers[0]);
//		}
	
		for(int i = 0; i < numbers2.length; i++) {
			total += numbers2[i];
		}
		System.out.println("total: " + total);
		
		

	}

}
