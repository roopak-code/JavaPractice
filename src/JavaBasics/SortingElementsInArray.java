package JavaBasics;

import java.util.Arrays;

public class SortingElementsInArray {

	public static void main(String[] args) {
		
		int a[]={10,25,3,44,35};
		
		System.out.println("Before Sorting");
		System.out.println(Arrays.toString(a));
		
		Arrays.sort(a);
		
		System.out.println("After Sorting");
		System.out.println(Arrays.toString(a));
	}

}
