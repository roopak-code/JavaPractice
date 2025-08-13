package JavaBasics;

public class ArraysConcept {

	public static void main(String[] args) {
		
		
		// integer array
		
		//approach 1 when length is fixed and won't change in future
		int i[]=new int[4];
		i[0]=1;
		i[1]=2;
		i[2]=3;
		i[3]=4;
		
		// int a[]={1,2,3,4,5}; - approach 2 when length is dynamic and keeps changing
		
		System.out.println(i[3]);
		
		//System.out.println(i[4]); This will give ArrayIndexOutOfBoundsException
		
		System.out.println(i.length); // size or length of array
		
		// To print all values of array, use for loop
		
		for(int j=0; j<i.length; j++) {	
		System.out.println(i[j]);
		}
		System.out.println("-------------------------------");
		for(int x:i) {
			System.out.println(x);
		}
		System.out.println("-------------------------------");
		// double array
		double d[]=new double[3];
		
		d[0]=2.65;
		d[1]=6.58;
		d[2]=89.56;
		
		System.out.println(d[2]);
		
		// char array
		char c[]= new char[2];
		
		c[0]='a';
		c[1]='2';
		
		System.out.println(c[1]);
		
		//boolean array
		boolean b[]= new boolean[2];
		b[0]=true;
		b[1]=false;
		
		// String array
		String s[]=new String[3];
		
		s[0]="Hello";
		s[1]="World";
		s[2]="Test";
		
		System.out.println(s.length);
		
		// Object Array - it stores different data type values and it is super class of all classes
		
		Object ob[]=new Object[4];
		ob[0]="Roopak";
		ob[1]=27;
		ob[2]='S';
		ob[3]=23.66;
		
		System.out.println(ob[2]);
		System.out.println(ob[0]);
		System.out.println(ob.length);

	}

}

