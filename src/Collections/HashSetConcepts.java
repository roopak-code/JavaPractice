package Collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class HashSetConcepts {

	public static void main(String[] args) {

		HashSet mySet = new HashSet();

		mySet.add(100);
		mySet.add(100);
		mySet.add("Welcome");
		mySet.add(true);
		mySet.add(10.36);
		mySet.add(null);
		mySet.add(null);

		System.out.println(mySet);

		// Removing element
		mySet.remove(10.36);
		System.out.println(mySet);
		
		// Insertion is not possible
		
		// accessing specific element is not possible
		
		ArrayList al=new ArrayList(mySet);
		
		System.out.println(al);
		System.out.println(al.get(2));
		
		System.out.println(mySet);

		for (Object x:mySet) {
			System.out.println(x);
		}
		
		Iterator i=mySet.iterator();
		
		while(i.hasNext()) {
			
			System.out.println(i.next());
		}
		
		System.out.println(mySet.size());

	}

}
