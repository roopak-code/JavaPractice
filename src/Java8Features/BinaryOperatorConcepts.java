package Java8Features;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;

public class BinaryOperatorConcepts {

	public static void main(String[] args) {
//		Represents an operation upon two operands of the same type, producing a result of the same type as the operands. 
//		This is a specialization of BiFunction for the case where the operands and the result are all of the same type.

		BinaryOperator<Integer> func = (x1, x2) -> x1 + x2;

		int sum = func.apply(10, 20);

		System.out.println(sum);

		// bifuntion interface
		BiFunction<Integer, Integer, Integer> func2 = (x1, x2) -> x1 + x2;

		int result = func.apply(100, 20);

		System.out.println(result);

	}

}
