package OopsConcepts;

public class MethodOverloading {
	
	public static void main(String[] args) {
		
		MethodOverloading obj = new MethodOverloading();
		
		obj.sum();
		obj.sum(1);
		obj.sum(1,2);
		
	}
	
	public void sum() {
		System.out.println("Method with Zero Parameters");
	}
	
	public void sum(int i) {
		System.out.println("Method with 1 Parameters");
		System.out.println(i);
	}
	
	public void sum(int i, int k) {
		System.out.println("Method with 2 Parameters");
		System.out.println(i+k);
	}
	
	public void sum(double i) {
		System.out.println("Method with 1 Parameters");
		System.out.println(i);
	}



}

