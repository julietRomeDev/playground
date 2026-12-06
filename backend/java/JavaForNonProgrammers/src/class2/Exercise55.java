package class2;

import java.util.*;

public class Exercise55 {

	// Facturation System:
	/*
		Ask for the item name, price and quantity. Calculate the subtotal
		IVA (21%) and the final price.
	*/

	public static void main(String[] args) {
		
		String productName;
		double iva;
		double price;
		int quantity;
		double subtotal;
		double total;

		Scanner console = new Scanner(System.in);
		System.out.println("Enter product name:");
		productName = console.next();
		System.out.println("Enter price:");
		price = console.nextDouble();
		System.out.println("Enter quantity:");
		quantity = console.nextInt();

		subtotal = price * quantity;
		iva = subtotal * 0.21;
		total = subtotal + iva;

		System.out.println("Product Name: " + productName);
		System.out.println("IVA: " + iva);
		System.out.println("Price WITHOUT iva: " + price);
		System.out.println("Quantity: " + quantity);
		System.out.println("Subtotal: " + subtotal);
		System.out.println("Total: " + total);

	}
}