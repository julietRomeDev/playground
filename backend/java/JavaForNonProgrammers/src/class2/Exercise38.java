package class2;

public class Exercise38 {

	// Create a basic calculator with the options:
	// + - / * 

 	public static void main(String[] args) {
		
		double fvalue = 2; 
		double svalue = 4;
		double result = 0;
		char operator = '*';

		switch(operator) {
		case '+': 
			result = fvalue + svalue;
			break;
		case '-':
			result = fvalue - svalue;
			break;
		case '/':
			result = fvalue / svalue;
			break;
		case '*':
			result = fvalue * svalue;
			break;
		default:
			System.out.println("Invalid operator");

		}
		
		if (result != 0) {
			System.out.println("The result is: " + result);	
		}
	}
}