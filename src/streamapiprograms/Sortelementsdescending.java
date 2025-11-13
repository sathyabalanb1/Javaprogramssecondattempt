package streamapiprograms;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Sortelementsdescending {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer>input = Arrays.asList(9,2,17,4,11,19,10,6);
		sortElementsDescending(input);

	}
	
	public static void sortElementsDescending (List<Integer>input) {
		
		List<Integer>output = input.stream()
									.sorted(Comparator.reverseOrder())
									.collect(Collectors.toList());
		
		output.forEach(num -> System.out.print(num+","));
		
		System.out.println();
	}

}
