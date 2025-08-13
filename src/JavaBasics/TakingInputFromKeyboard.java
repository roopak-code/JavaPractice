package JavaBasics;

import java.util.Scanner;

public class TakingInputFromKeyboard {

	public static void main(String[] args) {
		
		// int number=5; - This is hard coded value
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Please enter a number:");
		
		int num=sc.nextInt();
		
		System.out.println(num*2);
		
		System.out.println("Enter your Name");
		
		String name=sc.next();
		
		System.out.println("My Name is:" +name);
		
				
	}

}
