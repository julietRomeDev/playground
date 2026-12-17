package class4;

import java.util.Arrays;

public class UseOfArraysClass {

	public static void main(String[] args) {
		
		int original[] = {1002, 104, 309, 500};
		//An exact copy
		int copy[] = new int[original.length];
		
		for(int i = 0; i < original.length; i++) {
			copy[i] = original[i];
		}
		
		
		// Use of Array Class
		System.out.println("Original: " + Arrays.toString(original));
		System.out.println("Copy: " +  Arrays.toString(copy));
		
		// Ask if it's equals
		System.out.println("Are equals: " + Arrays.equals(original, copy));
		Arrays.sort(copy); //From major to minor
		System.out.println("Copy: " + Arrays.toString(copy));
		System.out.println("Are equals: " + Arrays.equals(original, copy));
		
		// Use of class System in Arrays
		System.arraycopy(original, 0, copy, 0, original.length);
		
	}

}
