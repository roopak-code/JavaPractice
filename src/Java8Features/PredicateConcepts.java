package Java8Features;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateConcepts {

	public static void main(String[] args) {
		
		Predicate<Integer> func = a -> a>5;
		
		List<Integer> list=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		
		List<Integer> finalList = list.stream().filter(func).collect(Collectors.toList());
		
		System.out.println(finalList);

	}

}
