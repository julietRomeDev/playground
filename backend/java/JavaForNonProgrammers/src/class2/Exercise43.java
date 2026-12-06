package class2;

public class Exercise43 {

	//Create a menu for a store

	public static void main(String[] args) {
		
		int option;
		option = 1;

		System.out.println("Choose an option: " + "1. Products 2.Buy 3. See Cart 4. Finish");

		switch(option) {
		case 1:
			System.out.println("Products...");
			System.out.println("--------------");
			System.out.println("Product list.");
			break;
		case 2:
			System.out.println("Buy");
			System.out.println("--------------");
			System.out.println("Buy list");
			break;
		case 3:
			System.out.println("Buy");
			System.out.println("--------------");
			System.out.println("Cart");
			break;
		case 4:
			System.out.println("Thanks");
		}
	}
}