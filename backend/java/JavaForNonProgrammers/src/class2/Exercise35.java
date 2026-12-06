package class2;

public class Exercise35 {

	// Determinate the state of a battery:

	/*
		0 to 10% : Critical
		11 to 30% : Low
		31 to 70% : Medium
		71 to 100% : High
	*/

	public static void main(String[] args) {
		
		int battery;
		String status;
		battery = 72;


		if (battery <= 0 && battery >= 0 && battery == 10 && battery != 11) {
			status = "Battery Status: CRITICAL! Please, connect your phone";
			System.out.println("Battery: " + battery + "%, " + status);
		
		}else if(battery >= 11 && battery <= 30 && battery != 31) {
			status = "Battery Status: LOW! Please, connect your phone";
			System.out.println("Battery: " + battery + "%, " + status);
		
		}else if(battery >= 31 && battery <= 70 && battery != 71) {
			status = "Battery Status: Medium!";
			System.out.println("Battery: " + battery + "%, " + status);

		}else if(battery >= 71 && battery <= 100) {
			status = "Battery Status: High!";
			System.out.println("Battery: " + battery + "%, " + status);
		}



	}
}