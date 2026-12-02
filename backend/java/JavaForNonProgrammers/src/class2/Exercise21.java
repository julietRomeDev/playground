package class2;

public class Exercise21 {

	// Determine if a product is available or run-out of it

	public static void main(String[] args) {
		
		int productStock = 30;
		boolean isAvailable;

		if (productStock > 0) {
			isAvailable = true;
			System.out.println("Stock available");
		}else{
			
		if (productStock < 0 && productStock <= 1) {
			isAvailable = false;
			System.out.println("Running out");
			}
		}
	}
}