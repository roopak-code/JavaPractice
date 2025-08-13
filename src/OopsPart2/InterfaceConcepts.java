package OopsPart2;


interface Shape{
	
	int length=10; // final & static
	int width=20; // final & static
	
	default void square() {// default method
		System.out.println("This is Square");
	}
	
	void circle();// abstract method
	
	static void rectangle() {// static method
		System.out.println("This is Rectangle");
	}
	
}

public class InterfaceConcepts implements Shape{
	
	public void circle() {
		System.out.println("This is Circle");
	}

	public static void main(String[] args) {
		
		InterfaceConcepts i=new InterfaceConcepts();
		
		i.circle();
		i.square();
		
		Shape.rectangle();
		
		System.out.println(i.length*i.width);
		
		Shape s=new InterfaceConcepts();
		
		s.circle();
		s.square();
		
		
		

	}

}
