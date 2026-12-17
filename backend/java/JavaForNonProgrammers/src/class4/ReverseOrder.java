package class4;

import java.util.Arrays;
import java.util.Collections;

public class ReverseOrder {

	public static void main(String[] args) {
		
		Integer original[] = {1002, 104, 309, 500};
		
		Arrays.sort(original, Collections.reverseOrder());
		System.out.println(Arrays.toString(original));
	}

}
