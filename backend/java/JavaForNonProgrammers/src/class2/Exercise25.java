package class2;

public class Exercise25 {

	// Calculate if a year is bisiesto or not

	public static void main(String[] args) {

		int year = 1900;

		if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
    		System.out.println("The year: " + year + " is a leap year");
		} else {
    		System.out.println("The year: " + year + " is not a leap year");
	}

}
  }
