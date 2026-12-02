package class2;

public class Exercise11 {

	//Show a message if a calification is greater than or equal than 10

	public static void main(String[] args) {
		
		String message = "";
		int calification = 10;

		if (calification >= 10) {
			message = "You passed";
			System.out.println("Calification: " + calification + ", " + message);
			
		}
	}
}