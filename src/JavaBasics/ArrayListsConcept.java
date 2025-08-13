package JavaBasics;

import java.util.*;

public class ArrayListsConcept {

	public static void main(String[] args) {
		
		ArrayList ar=new ArrayList();
		
		ar.add(100);
		ar.add(200);
		ar.add(500);
		
		System.out.println(ar.size());
		
		ar.add(600);
		
		System.out.println(ar.size());
		
		ar.add("Test");
		ar.add(12.36);
		ar.add('A');
		
		System.out.println(ar.size());
		
		System.out.println(ar.get(4));
		
		System.out.println(ar.get(6));

		for (int i=0; i<ar.size(); i++) {
			System.out.println(ar.get(i));
		}
		
		ArrayList<Integer> ar1=new ArrayList<Integer>();
	}

}
