package class2;

public class Exercise34 {

	// Clasify the performance of a computer based on the followings:

	/*
		Less than 4GB: Low Perf.
		4 to 8 GB    : Basic Perf.
		9 to 16 GB   : Medium Perf
		More than 16GB: High Perf 
	*/

	public static void main(String[] args) {
		
		int ram = 32;
		String nomenclature, performance = null;
		nomenclature = "GB";

		if (ram < 4) {
			performance = "Low performance";
			System.out.println("Your pc has: " + ram + nomenclature + ", and its performance is: " +
				performance);

		}else if(ram >= 4 && ram <= 8) {
			performance = "Basic performance";
			System.out.println("Your pc has: " + ram + nomenclature + ", and its performance is: " + 
				performance);

		}else if(ram >= 9 && ram <= 16) {
			performance = "Medium performance";
			System.out.println("Your pc has: " + ram + nomenclature + ", and its performance is: " +
				performance);

		}else if(ram > 16) {
			performance = "High Performance";
			System.out.println("Your pc has: " + ram + nomenclature + ", and its performance is: " +
				performance);
		}

	}
}