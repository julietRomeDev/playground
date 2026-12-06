package class2;

public class Exercise37 {

	// Show the name of the month by the number 1-12

	public static void main(String[] args) {
		
		int numberOfMonth;
		String nameOfMonth = null;
		numberOfMonth = 1;

		switch(numberOfMonth) {

		case 1:
			nameOfMonth = "January";
			break;
		case 2:
			nameOfMonth = "February";
			break;
		case 3:
			nameOfMonth = "March";
			break;
		case 4:
			nameOfMonth = "April";
			break;
		case 5:
			nameOfMonth = "May";
			break;
		case 6:
			nameOfMonth = "June";
			break;
		case 7:
			nameOfMonth = "July";
			break;
		case 8:
			nameOfMonth = "August";
			break;
		case 9:
			nameOfMonth = "October";
			break;
		case 10:
			nameOfMonth = "September";
			break;
		case 11:
			nameOfMonth = "November";
			break;
		case 12:
			nameOfMonth = "December";
		}
		System.out.println(nameOfMonth);
	}
}