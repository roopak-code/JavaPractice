package Collections;

import java.nio.file.spi.FileSystemProvider;
import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListConcepts {

	public static void main(String[] args) {
		
		
		ArrayList myList=new ArrayList(); // Heterogeneous data
		
		ArrayList<Integer> intList=new ArrayList<Integer>(); // Homogeneous data
		
		myList.add("Roopak");
		myList.add(27);
		myList.add('S');
		myList.add(true);
		myList.add(23.55);
		myList.add(null);
		myList.add(null);
		myList.add('S');
		
		// Size of the array list
		System.out.println(myList.size());
		
		// To print array list
		System.out.println(myList);
		
		// Remove element from arrayList
		
		myList.remove(5);
		
		System.out.println(myList);
		
		// Insert element in the array list
		
		myList.add(5, "Test");
		
		System.out.println(myList);
		
		// modify element in the arraylist (modify/replace/change)
		
		myList.set(5, "Test Java");
		
		System.out.println(myList);
		
		// Access specific element from array list
		
		System.out.println(myList.get(3));
		
		System.out.println("--------------------");
		
		// Reading all the elements from array list
		
		// using normal for loop
		
		for (int i=0; i<myList.size(); i++) {
			
			System.out.println(myList.get(i));
			
		}
		
		System.out.println("--------------------");
		
		// using enhanced or for each loop
		
		for (Object x:myList) {
			System.out.println(x);
		}
		
		// By using iterator
		
		System.out.println("--------------------");
		
		Iterator it=myList.iterator();
		
		while(it.hasNext()) {
			
			System.out.println(it.next());
			
		}
		
		// Checking array list empty or not
		
		System.out.println(myList.isEmpty());
		
		//remove all the data from array list
		
		ArrayList myList2=new ArrayList();
		
		myList2.add("Test Java");
		
		myList2.add(23.55);
		
		myList2.add(true);
		
		myList.removeAll(myList2);
		
		System.out.println(myList);
		
		myList2.clear();
		
		System.out.println(myList2);
		
		System.out.println(myList2.isEmpty());
		
		

	}

}
