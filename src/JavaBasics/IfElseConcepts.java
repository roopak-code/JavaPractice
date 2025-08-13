package JavaBasics;

public class IfElseConcepts {

	public static void main(String[] args) {
		
		/*
		 * comparison operators < > <= >= == !=
		 */
		
		int a = 20;
		int b = 30;
		
		if(b>a) {
			System.out.println("b is greater than a");
		}
		else {
			System.out.println("a is greater than a");
		}
		
		int d=56;
		int e=56;
		

		if(d==e) {
			System.out.println("d is equal to e");
		}
		else {
			System.out.println("d is not equal to e");
		}
		
		int f=560;
		int g=97;
		int h=96;
		
		if(f>g & f>h) {
			System.out.println("f is greater");
		}
		else if (g>h){
			System.out.println("g is greater than");
		}
		else {
			System.out.println("h is greater than");
		}
		
		

	}

}
