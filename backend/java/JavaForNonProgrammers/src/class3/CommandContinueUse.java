package class3;

public class CommandContinueUse {

	public static void main(String[] args) {
	
		for(int i = 1; i <= 10; i++) {
			
			if(i == 4) {
				continue;
			}
			System.out.println(i);
		}
	}

}
