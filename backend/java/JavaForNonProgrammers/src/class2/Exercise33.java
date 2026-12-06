package class2;

public class Exercise33 {

	// Determinate the access level of an user:
	/*
		1: Invited
		2: User
		3: Moderator
		4: Administrator
	*/
	public static void main(String[] args) {
		
		int level = 4;
		String levelName = null;

		if (level == 1) {
			levelName = "Invited";
			System.out.println("Level: " + levelName + ", code: " + level);
		}else if(level == 2) {
			levelName = "User";
			System.out.println("Level: " + levelName + ", code: " + level);
		}else if(level == 3) {
			levelName = "Moderator";
			System.out.println("Level: " + levelName + ", code: " + level);
		}else if(level == 4) {
			levelName = "Administrator";
			System.out.println("Level: " + levelName + ", code: " + level);
		}else if(level == 0) {
			levelName = "Unknown";
			System.out.println("Level: " + levelName + ", code: " + level);
		}

	}
}