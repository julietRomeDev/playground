package class2;

public class Exercise15 {

	//Show a message if user is admin

	public static void main(String[] args) {
		
		String user = "";
		boolean isAdmin = true;

		user = "admin";

		if (user.equals("normal") && isAdmin == false) {
			isAdmin = false; 
			System.out.println("The user: " + user + " is not admin.");
			
		}
		if(user.equals("admin") && isAdmin == true) {
			isAdmin = true;
			System.out.println("The user: " + user + " is admin. Full access");
		}
	}
}