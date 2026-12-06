package class2;

public class Exercise31 {

	// Calculate the discount of a shop
	/*
		Less than 10.000  No discount (0%)
		10.000 to 49.999  Discount (5%)
		50.000 to 99.000  Discount (10%)
		100.00 or greater Discount (20%)
	*/

	
public static void main(String[] args) {

    double price = 75000;
    double discount;
    double finalPrice;

    if (price <= 10000) {
        discount = 0;
    } else if (price <= 50000) {
        discount = 0.05;
    } else if (price <= 100000) {
        discount = 0.10;
    } else {
        discount = 0.20;
    }

    finalPrice = price - (price * discount);

    System.out.println("Original price: " + price);
    System.out.println("Discount: " + (discount * 100) + "%");
    System.out.println("Final price: " + finalPrice);
}



}