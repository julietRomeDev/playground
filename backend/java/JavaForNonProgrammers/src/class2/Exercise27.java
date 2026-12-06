package class2;

public class Exercise27 {

	// Classify a temperature

	/*
		-0: Over zero
		0 to 15: Cold
		16 to 25: Temple
		26 to 35: Hot
		More than 35: very Hot
	*/

	public static void main(String[] args) {
		
		int temperature;
		temperature = 46;

		if (temperature >= 0 && temperature <= 15) {
			System.out.println("Temperature: " + temperature  + "°" + ": Cold");
		}else if(temperature >= 16 && temperature <= 25) {
			System.out.println("temperature: " + temperature + "°" + ": Temple");
		}else if(temperature >= 26 && temperature <= 35) {
			System.out.println("temperature: " + temperature + "°" + ": Hot");
		}else if(temperature < 0) {
			System.out.println("temperature: " + temperature + "°" + ": Over zero");
		}else{
			System.out.println("temperature: " + temperature + "°" + ": Very hot");
		}
	}
}