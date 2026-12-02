package class2;

public class Exercise24 {

	// Check if there is sufficient founds to make a shop

	public static void main(String[] args) {
		
		double allFounds = 133.29;
		double priceOfShop = 124.20;

		if (allFounds >= priceOfShop) {
			System.out.println("You can shop this.");
		}else{
			if (allFounds < priceOfShop) {
				System.out.println("You have insufficient founds to shop this.");
			}
		}
	}
}