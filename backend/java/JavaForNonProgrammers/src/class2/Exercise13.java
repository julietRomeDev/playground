package class2;

public class Exercise13 {

	//Show a message if stock is available

	public static void main(String[] args) {
		
		int stock = 5;
		boolean isAvailable = false;

		if(stock >=5) {
			isAvailable = true;
			System.out.println("Stock: " + stock + ", is available: " + isAvailable);
		}
	}
}