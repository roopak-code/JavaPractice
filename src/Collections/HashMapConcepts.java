package Collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class HashMapConcepts {

	public static void main(String[] args) {
		
		
		HashMap<Integer, String> hm=new HashMap<Integer, String>();
		
		hm.put(101, "John");
		
		hm.put(102, "Alex");
		
		hm.put(103, "ABC");
		
		hm.put(102, "David");
		
		hm.put(104, "Tree");
		
		System.out.println(hm);
		
		System.out.println(hm.size());
		hm.remove(104);
		
		System.out.println(hm);
			
		System.out.println(hm.get(101));
		
		System.out.println(hm.keySet());
		
		System.out.println(hm.values());
		
		System.out.println(hm.entrySet());
		
		for (Object x:hm.keySet()) {
			System.out.println(hm.get(x));
		}
		
		
		Iterator<Entry<Integer, String>> it=hm.entrySet().iterator();
		
		while(it.hasNext()){
			
			Entry<Integer, String> entry=it.next();
			System.out.println(entry.getKey()+ "    "+ entry.getValue());
		}
		
		

	}

}
