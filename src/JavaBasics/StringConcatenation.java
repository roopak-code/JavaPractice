package JavaBasics;

public class StringConcatenation {
	
	public static void main(String[] args) {
		
		// + is concatenation operator 
		// println is used to print on the console with a new line
		// print is just used to print on the console
		int a=24;
		int b=56;
		
		String x="Hello";
		String y="World";
		
		System.out.println(a+b);
		System.out.println(x+y);
		
		System.out.println(a+b+x+y);
		
		System.out.println(x+y+a+b);
		
		System.out.println(x+y+(a+b));
		
		System.out.println(a+b+x+y+a+y+b+x+a);
		
		System.out.print("Test no line new");
		System.out.println("Hello World!");
		
		System.out.println(a);
		
		System.out.println("The value of a is:"+a);
		
		System.out.println("The value of a+b is:"+ (a+b));
		
	}
}
