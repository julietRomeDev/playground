package class2;

public class Exercise40 {

	// Show the name of the OS
	// 1. Windows, 2. Linux, 3. MacOS, 4. D.O.S

	public static void main(String[] args) {
		
		String name = null;
		int option = 1;

		switch(option) {
		case 1:
			name = "Windows";
			System.out.println(name);
			break;
		case 2:
			name = "Linux";
			System.out.println(name);
			break;
		case 3:
			name = "MacOS";
			System.out.println(name);
			break;
		case 4:
			name = "DOS";
			System.out.println(name);
		default:
			if(option > 4) {
				System.out.println("YOU MUST MAKE A CHOICE (1-4)!");	
			}
			

		}
	}
}