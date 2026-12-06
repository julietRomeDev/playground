package class2;

public class Exercise32 {

	// Clasify the speed of a connection:

	/*
		Less than 10Mbps: Slow
		10 to 49Mbps:     Normal
		50 to 99Mbps:     Speed
		100Mbps:          Very Speed
	*/

	public static void main(String[] args) {
		
		int connectionSpeed = 100;
		String nomenclature = "Mbps";
		String status;

		if (connectionSpeed >= 10 && connectionSpeed <=  49) {
			status = "Normal";
			System.out.println("The Internet speed is: " + connectionSpeed + nomenclature
			+ ", and the status is: " + status);
		
		}else if(connectionSpeed >=  50 && connectionSpeed <= 99) {
			status = "Speed";
			System.out.println("The Internet speed is: " + connectionSpeed + nomenclature
				+ ", and the status is: " + status);
		
		}else if(connectionSpeed >= 100) {
			status = "Very Speed";
			System.out.println("The Internet speed is: " + connectionSpeed + nomenclature 
				+ ", and the status is: " + status);
		}

	}
}