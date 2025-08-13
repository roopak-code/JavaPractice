package ExceptionHandling;

import java.util.Scanner;

public class ExceptionsConcept {

	public static void main(String[] args) {

		System.out.println("Program is started");

		Scanner sc = new Scanner(System.in);

		  int num=sc.nextInt();
		 
		 System.out.println((100/num)); // Arithmetic Exception
		 
		 int []a=new int[5];
		 
		 System.out.println("Enter the position");
		
		 int position=sc.nextInt();
		 
		 System.out.println("Eneter the value");
		  
		 int value=sc.nextInt();
		 
		 a[position]=value; // Array Out of bound exception
		 
		 System.out.println(a[position]=value);
		 
		 
		 String s="welcome";
		 
		  int number=Integer.parseInt(s); // Number Format Exception
		 
		  System.out.println(s);
		 
		 
		 String st=null;
		 
		  System.out.println(st.length()); // null pointer exception
		 
		 
		System.out.println("Program is completed");
		System.out.println("Program is exited");

	}

}
