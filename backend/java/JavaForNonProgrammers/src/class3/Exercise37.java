package class3;

import java.util.*;

public class Exercise37 {

	/*
	 * Create a fake bank account and show the following options:
	 * 
	 * Bank name: Bank of Gates Bank options:
	 * 
	 * 1- Check balance 
	 * 2- Deposit money (ask a fake account (long datatype)) 
	 * 3- Withdraw
	 * 
	 * Test contact: john
	 */

	public static void main(String[] args) {
		final String BANK_NAME = "Bank of Gates";
		int option = 1;
		long depositToAccount = 000001234L;
		long checkBalance = 0, withdraw = 1000, recievedMoney = 0, sendingMoney = 5000;
		boolean isLogged = true;
		Scanner console = new Scanner(System.in);
		String contact, wannaTransfer;

		do {

			System.out.println("Welcome to: " + BANK_NAME + ", choose an option: ");
			System.out.println("1- Check Balance");
			System.out.println("2- Deposit");
			System.out.println("3- Withdraw");
			System.out.println("0- Log out");

			option = console.nextInt();

			switch (option) {
			case 0:
				System.out.println("Goodbye.");
				isLogged = false;
				break;
			case 1:
				System.out.println("Balance: ");
				System.out.println(checkBalance);
				break;
			case 2:
				System.out.println("Deposit: ");
				System.out.println("Enter the name of your contact:");
				contact = console.next();

				if (contact.equals("john")) {
					System.out.println("Account of John: " + depositToAccount + "Account number:" + depositToAccount);
					System.out.println("Wanna to transfer? (Y/N)");
					wannaTransfer = console.next();

					if (wannaTransfer.equals("y") || wannaTransfer.equals("Y")) {
						System.out.println("Transfered: " + sendingMoney);
					}
				}
				break;
			case 3:
				System.out.println("You have: " + withdraw);
				break;
			default:
				System.out.println("You don't have an account");
			}

		} while (!isLogged);
		console.close();

	}

}
