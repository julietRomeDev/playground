package class2;

public class Exercise30 {

	// Determine the size of a file:
	/*
		Less than 1MB:      Small
		From 1MB to 10MB:   Medium
		Greater than 10MB:  Big
 	*/

 	public static void main(String[] args) {
 		
 		String denomination = "MB";
 		String fileName = "Test";
 		String nomenclature = null;
 		double size;

 		size = 0.25;

 		if (size <= 1) {
 			nomenclature = "Small";
 			System.out.println("The file: " + fileName + ", its: " + size + denomination +
 			", and its nomenclature is: " + nomenclature);
 			
 		}else if(size > 1 && size <= 10) {
 			nomenclature = "Medium";
 			System.out.println("The file: " + fileName + ", its: " + size + denomination +
 			", and its nomenclature is: " + nomenclature);
 		
 		}else if(size > 1 && size > 10) {
 			nomenclature = "Big";
 			System.out.println("The file: " + fileName + ", its: " + size + denomination +
 			", and its nomenclature is: " + nomenclature);	

 		}
 	}

}