package PracticeInterviewQuestions;

public class SwapIntVariables {

	public static void main(String[] args) {
		
		
		// Using a third temporary variable
		int a=5;
		int b=6;
		
		int c;
		
		c=a;
		a=b;
		b=c;
		
		System.out.println(a);
		System.out.println(b);
		
		// Without using temporary variable
		
		int x=18;
		
		int y=9;
		
		x=x+y;
		y=x-y;
		x=x-y;
		
		System.out.println(x);
		System.out.println(y);
		
		// Using XOR operator
		
		int p=40;
		int q=98;
		
		p=p^q;
		q=p^q;
		p=p^q;
		
		System.out.println(p);
		System.out.println(q);

	}

}
