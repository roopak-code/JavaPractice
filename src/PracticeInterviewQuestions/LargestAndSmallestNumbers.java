package PracticeInterviewQuestions;

import java.util.Arrays;

public class LargestAndSmallestNumbers {

	public static void main(String[] args) {
		
		int numbers[]= {10,-4,56,78,-1,2,-87,75,79,-89};
		
		int largest=numbers[0];
		int smallest=numbers[0];
		
		for (int i=1; i<numbers.length; i++) {
			if (numbers[i]>largest) {
				largest=numbers[i];
			}
			else if (numbers[i]<smallest) {
				smallest=numbers[i];
			}
		}
		
		System.out.println(Arrays.toString(numbers));
		System.out.println("Largest Number is: " + largest);
		
		System.out.println("Smalles Number is: " + smallest);

	}

}
