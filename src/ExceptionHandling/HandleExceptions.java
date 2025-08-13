package ExceptionHandling;

import java.util.Scanner;

public class HandleExceptions {

	public static void main(String[] args) {

		System.out.println("Program is started");

		Scanner sc = new Scanner(System.in);

		int num = sc.nextInt();

		try
		{
			System.out.println((100 / num)); // Arithmetic Exception
		}
		catch(ArithmeticException e)
		{
			System.out.println("Invalid Number Entered");
			System.out.println(e.getMessage());
		}
		finally
		{
			System.out.println("Finally Blcok");
		}

		System.out.println("Program is completed");
		System.out.println("Program is exited");

	}

}
