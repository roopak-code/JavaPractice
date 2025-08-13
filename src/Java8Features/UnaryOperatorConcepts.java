package Java8Features;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class UnaryOperatorConcepts {

	public static void main(String[] args) {

		/*
		 * Represents an operation on a single operand that produces a result of the
		 * same type as its operand. This is a specialization of Function for the case
		 * where the operand and result are of the same type.
		 */

		UnaryOperator<Integer> func = x -> x * 4;

		int num = func.apply(4);

		System.out.println(num);

		Function<Integer, Integer> func1 = x -> x * 8;

		int num1 = func1.apply(4);

		System.out.println(num1);
		
		List<String> langList=new ArrayList<String>();
		
		langList.add("java");
		langList.add("Ruby");
		langList.add("Python");
		
		System.out.println(langList);
		
		langList.replaceAll(ele -> ele + "Roopak");
		
		System.out.println(langList);
		
		
		
		

	}

}
