package JavaBasics;

import java.util.Arrays;

public class MutableVsImmutable {

	public static void main(String[] args) {
		
		// Mutable can change
		int a[]= {20,30,10,12,56,10};
		
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		
		// Immutable
		
		String s=new String("Welcome");
		
		s.concat("to Java Training");
		
		System.out.println(s);
		
		String UpdatedS=s.concat("to Java Training");
		
		System.out.println(UpdatedS);
		
		StringBuffer abc=new StringBuffer("Java");
		
		abc.append("Training");
		
		System.out.println(abc);
	

	}

}
