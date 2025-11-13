package streamapiprograms;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Distinctelements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer>input = Arrays.asList(6,3,8,2,3,6,10,6,2,1,8,8,8,15);
	//	distinctElements(input);
		
		distinctElementsAttempt2(input);

	}
	
	public static void distinctElements (List<Integer>input) {
		
		List<Integer>output = input.stream()
										.distinct()
										.collect(Collectors.toList());
		
		output.forEach(num -> System.out.print(num+" "));
		
		System.out.println();
	}
	
	public static void distinctElementsAttempt2 (List<Integer>input) {
		
		List<Integer>op = input.stream()
								.distinct()
								.collect(Collectors.toList());
		
		op.forEach(num-> System.out.println(num));
	}

}
