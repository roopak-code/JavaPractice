package JavaBasics;

public class OperatorsConcept {

	public static void main(String[] args) {
		
		// Arithmetic Operators +,-,*,/,%
		
		int a=1,b=2;
		
		System.out.println("Sum of a and b is:" + (a+b));
		System.out.println("Subraction of b and a is:" + (b-a));
		System.out.println("Multiplication of a and b is:" + (a*b));
		System.out.println("Division of a and b is:" + (b/a));
		System.out.println("Modulus of a and b is:" + (b%a));
		
		/*
		 * Relational/Comparison operators >, >=, <, <=, ==, =! returns boolean value
		 * true or false
		 */
		
		System.out.println(a>b); //false
		System.out.println(a>=b); //false
		System.out.println(a<b); //true
		System.out.println(a<=b); //true
		b=1;
		System.out.println(a==b); //true
		System.out.println(a!=b); //false
		
		//logical operators && || !
		// Works between 2 boolean variables
		
		boolean x=true;
		boolean y=false;
		
		System.out.println(x && y);
		System.out.println(x || y);
		System.out.println(!x);
		System.out.println(!y);
		
		// Assignment Operators =, +=,-=, *=, /=, %=
		
		int p =10;
		
		p+=5;
		System.out.println(p);
		
		p-=2;
		System.out.println(p);
		
		//conditional/ternary operator ?:
		
		//var=exp ? result1 : result2;
		
		int ar=100, br=200;
		
		int xr= (ar>br) ? ar: br;
		
		System.out.println(xr);
		
		
		
		
		
	}

}
