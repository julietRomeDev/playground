package class2;

public class Exercise26 {

	// Classify a grade

	/*
		0 to 3: Very Bad
		4 to 5: Bad
		6 to 7: Good
		8 to 9: Very Good
		10:     Excelent

	*/
	public static void main(String[] args) {
		
		int grade;

		grade = 10;
		if (grade == 10) {
			System.out.println("Grade: " + grade + " Excelent");
		}else if(grade >= 8 && grade <= 9) {
			System.out.println("Grade: " + grade + " Very Good");
		}else if(grade >= 6) {
			System.out.println("Grade: " + grade + " Good");
		}else if(grade >= 4) {
			System.out.println("Grade: " + grade + " Bad");
		}else{
			System.out.println("Grade: " + grade + " Very Bad");
		}

	}
}