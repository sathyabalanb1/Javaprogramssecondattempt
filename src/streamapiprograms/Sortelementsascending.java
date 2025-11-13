package streamapiprograms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Sortelementsascending {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer>ip = Arrays.asList(7,3,5,15,9,2,11,10,13);
		
//		sortElementsAscending(ip);
		
		sortElementsAscendingAttempt2(ip);

	}
	
	public static void sortElementsAscending (List<Integer>input) {
		
		List<Integer>output = input.stream()
									.sorted()
									.collect(Collectors.toList());
		output.forEach(num -> System.out.print(num+","));
		System.out.println();
	}
	
	public static void sortElementsAscendingAttempt2 (List<Integer>input) {
		
		List<Integer>output = input.stream()
									.sorted()
									.collect(Collectors.toList());
		
		output.forEach(num->System.out.print(num+","));
		
		System.out.println();
	}
	
	

}
