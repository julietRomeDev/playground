package class3;

public class Exercise18 {

	/*
	 * Repetition structure: for
	 * 
	 * 	for(variableDeclaration;condition;postAction) {
	 * 	 
	 * 	 sentence1;
	 * 	 sentence2;
	 *  
	 *  }
	 *
	 */
	
	public static void main(String[] args) {
		/*
		int number = 1; //Declaration of Variable
		while (number <= 10) { //condition
			number++; //postAction
			
		}*/
		
		 
		/* for(int i = 1; i <= 10; i++) {
			System.out.println(i);
		}*/
		
		/*
		int i = 1;
		for(; i <= 10; i++) {
			System.out.println(i);
		}
		*/
		
		for(int i = 1, j = 10; i <= 10; i++, j--) {
			System.out.println(i + " - " + (j > 5 ? j : ""));
		}
	}

}
