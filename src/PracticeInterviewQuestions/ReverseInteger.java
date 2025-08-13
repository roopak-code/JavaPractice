package PracticeInterviewQuestions;

public class ReverseInteger {

	public static void main(String[] args) {
		
		int num=78945;
		
		int rev=0;
		
		while(num !=0) {
			
			rev=rev*10 + num %10;
			
			num=num/10;
		}
		
		System.out.println("Reverse number is: " + rev);
		
		int num1=123456789;
		
		StringBuffer s=new StringBuffer(String.valueOf(num1));
		
		System.out.println(s.reverse());
		

	}

}
