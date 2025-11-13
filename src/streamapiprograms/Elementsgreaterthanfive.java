package streamapiprograms;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Elementsgreaterthanfive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer>input = Arrays.asList(4,5,10,3,9,6,7,2,8,1,12);
		
		List<Integer>input2 = Arrays.asList(2,3,4,1);
		
	//	elementsGreaterThanFive(input);
		
		elementsGreaterThanFive(input2);

	}

	public static void elementsGreaterThanFive (List<Integer>input) {

		long output = input.stream()
				.filter(num->num>5)
				.count();
		
		System.out.println(output);
	}
	
	public static void elementsGreaterThanFiveAttempt2 (List<Integer>input) {
		
		long output = input.stream()
							.filter(num->num>5)
							.count();
		
		System.out.println(output);
	}

}
