package Java8Features;

import java.util.function.Function;

public class FunctionalInterfaceConcepts {

	public static void main(String[] args) {
	
		
		Function<String , Integer> func= x -> x.length();
		
		int len=func.apply(" This is Java 8");
		
		System.out.println(len);
		
		//Chaining
		
		Function<Integer , Integer> func2= x -> x*2;
		
		int y=func.andThen(func2).apply("This is Java 8");
		System.out.println(y);
	}

}
