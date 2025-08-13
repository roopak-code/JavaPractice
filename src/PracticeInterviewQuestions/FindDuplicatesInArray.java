package PracticeInterviewQuestions;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FindDuplicatesInArray {

	public static void main(String[] args) {
		
		String names[]= {"Java","Ruby","Python","Java","C", "Ruby"};
		
		// time complexity is O(n*n) -- worst solution
		for (int i=0; i<names.length; i++) {
			for (int j=i+1; j<names.length; j++) {
				if (names[i].equals(names[j])) {
					
					System.out.println("Duplicate element is: " + names[i]);
					
				}
			}
		}
		
		// HashSet stores unique values
		
		Set<String> str=new HashSet<String>();
		
		for (String name: names) {
			if (str.add(name) == false) {
				System.out.println("Duplicate Elemen is: " + name);
			}
				
		}
		
		// Using HashMap
		
		Map<String, Integer> strmp=new HashMap<String, Integer>();
		
		for (String name: names) {
			
			Integer count=strmp.get(name);
			
			if (count == null) {
				strmp.put(name, 1);
			}
			else {
				strmp.put(name, ++count);
			}
			
		}
		
		Set<java.util.Map.Entry<String,Integer>> mp=strmp.entrySet();
		
		for (java.util.Map.Entry<String, Integer> entry: mp) {
			if(entry.getValue()>1) {
				System.out.println(entry.getKey());
			}
			
		}
		
		
	}
	
}
