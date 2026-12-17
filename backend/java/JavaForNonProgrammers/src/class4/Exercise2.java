package class4;

public class Exercise2 {
	
	/*
	 * Requirements:
	 * - Inform the annual inflation
	 * - Inform the lower inflation, with the name of the month
	 * - Inform the higher inflation, with the name of the month
	 * - Inform the average of the inflation (total inflation / 2)
	 */

	public static void main(String[] args) {
		
		//INDEX
		double inflation[] = {
				0.8, 0.1, 0.3, 0.4, 0.3, 0.6,
				0.5, 0.3, 0.7, 0.3, 0.2, 0.9
		};
		
		
		double totalInflation = 0, average, higher = inflation[0], annualInflation = 0;
		double higherMonth = 0, minorMonth = 0, lower = inflation[0];
		for(int i = 0; i < inflation.length; i++) {
			totalInflation += inflation[i];
			
			if(inflation[i] > higher) {
				higher = inflation[i];
				higherMonth = i;
			}
			
			if(inflation[i] < lower) {
				lower = inflation[i];
				minorMonth = i + 1;
			}
			annualInflation = inflation[i] * 12;
		}
			
		System.out.println("Total Inflation: " + totalInflation);
		average = totalInflation / inflation.length;
		System.out.println("Average: " + average);
		System.out.println("Higher inflation: " + higher + " of the month: " + higherMonth);
		System.out.println("Annual inflation: " + annualInflation);
		System.out.println("Minor inflation: " + lower + " of the month: " + minorMonth);
	}

}
