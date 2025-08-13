package ExceptionHandling;

public class MultipleCatchBlocks {

	public static void main(String[] args) {
		
		System.out.println("Program is started");
		
		 String st=null;
		 	
		try
		{
			 System.out.println(st.length());
		}
		catch( ArithmeticException e)
		{
			System.out.println("Handled Exception");
			System.out.println(e.getMessage());
		}
		catch( NullPointerException e)
		{
			System.out.println("Handled Exception");
			System.out.println(e.getMessage());
		}

		catch( NumberFormatException e)
		{
			System.out.println("Handled Exception");
			System.out.println(e.getMessage());
		}
		catch( Exception e)
		{
			System.out.println("Handled Exception");
			System.out.println(e.getMessage());
		}

		System.out.println("Program is completed");
		System.out.println("Program is exited");

		
		

	}

}
