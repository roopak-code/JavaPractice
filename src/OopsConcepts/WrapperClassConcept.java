package OopsConcepts;

public class WrapperClassConcept {

	public static void main(String[] args) {
		
		String x ="100";
		
		System.out.println(x+20);
		
		int i=Integer.parseInt(x); // data conversion from string to int
		
		System.out.println(i+20);
		
		String y = "86.35";
		
		Double z=Double.parseDouble(y);
		
		System.out.println(z+2);
		
		//int to string
		
		int k=90;
		
		System.out.println(k+1);
		
		String s=String.valueOf(k);
		
		System.out.println(s+8);
		
		/*
		 * String u="58A"; Integer.parseInt(u); This will give number format exception
		 */
	}

}
