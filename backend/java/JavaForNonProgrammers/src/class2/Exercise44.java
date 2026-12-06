package class2;

public class Exercise44 {

	// Show the name of the geometric figure
	/*
		1. Circle
		2. Square
		3. Triangle
		4. Rectangle
	*/

	public static void main(String[] args) {
		
		int select = 4 ;
		String figure = "";

		switch (select) {
			case 1:
				figure = "Circle";
				System.out.println("Selected: " + select + ", figure: " + figure);
				break;
			case 2:
				figure = "Square";
				System.out.println("Selected: " + select + ", figure: " + figure);
				break;
			case 3:
				figure = "Triangle";
				System.out.println("Selected: " + select + ", figure: " + figure);
				break;
			case 4:
				figure = "Rectangle";
				System.out.println("Selected: " + select + ", figure: " + figure);
				break;
			default:
				if (select != 1 && select != 2 && select != 3 && select != 4 &&
				 figure.equals("")) {
					System.out.println("You must select an option (1-4)");
				}
		}
	}
}