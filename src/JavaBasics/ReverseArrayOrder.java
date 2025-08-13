package JavaBasics;

import java.util.Arrays;

public class ReverseArrayOrder {

	public static void main(String[] args) {
		
		int a[]={10,25,3,44,35};
				
		System.out.println(Arrays.toString(a));
		
		for (int i=a.length-1; i>=0; i--) {
			System.out.println(a[i]);
		}

	}

}
