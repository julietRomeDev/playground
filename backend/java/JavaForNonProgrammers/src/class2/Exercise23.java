package class2;

public class Exercise23 {

	//Determine if a number is out of the range from 1 to 100

	public static void main(String[] args) {
		
		int range = 101;
		
		if (range >= 1 && range <= 100) {
			System.out.println("In range");
		}else{

			if (range < 1 || range > 100) {
				System.out.println("Out of range");
			}
		}
	}
}