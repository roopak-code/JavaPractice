package OopsConcepts;

public class FunctionsConcepts {

	public static void main(String[] args) {
		
		
		FunctionsConcepts obj=new FunctionsConcepts();
		
		obj.test();
		
		int  l= obj.add();
		System.out.println(l);
		
		String s= obj.def();
		System.out.println(s);
		
		int div=obj.abc(10,2);
		System.out.println(div);

	}
	
	//non static method
	
	public void test() {// no input no output
		System.out.println("Test Method");
	}
	
	public int add() {// no input output
		System.out.println("add method");
		int a=1;
		int b=2;
		int c=a+b;
		
		return c;
	}
	
	public String def() {// no input output
		System.out.println("def method");
		String s="Selenim";
		return s;
	}
	
	public int abc(int x, int y) {// input output
		System.out.println("abc Method");
		int d=x/y;
		return d;
	}

} 
