package class2;

public class Exercise36 {

	// Show the name of the day by the numbers from 1 to 7

	public static void main(String[] args) {
		
		int numberOfDay;
		String nameOfDay = null;
		numberOfDay = 1;

		switch(numberOfDay) {
		case 1:
			nameOfDay = "Monday";
			break;
		case 2:
			nameOfDay = "Tuesday";
			break;
		case 3:
			nameOfDay = "Wednesday";
			break;
		case 4:
			nameOfDay = "Thursday";
			break;
		case 5:
			nameOfDay = "Friday";
			break;
		case 6:
			nameOfDay = "Saturday";
			break;
		case 7:
			nameOfDay = "Sunday";
			break;
		default:
			nameOfDay = "Doesnt Exist";

		}
		System.out.println(nameOfDay);
	}
}