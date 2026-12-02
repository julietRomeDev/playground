package class2;

public class Exercise10 {

	//Show a message if temperature > 30°C

	public static void main(String[] args) {
		
		String message = "";
		int temperature = 34;

		if(temperature > 30) {
			message = "Temperature over 30°C";
			System.out.println(message);
		}
	}
}