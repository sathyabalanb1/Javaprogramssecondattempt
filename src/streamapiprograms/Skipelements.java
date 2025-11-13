package streamapiprograms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Skipelements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer>ip = Arrays.asList(5,10,15,20,25,30,35,40,45,50);
		
	//	skipElements(ip);
		
		skipElementsAttempt2(ip);

	}
	
	public static void skipElements (List<Integer>input) {
		
		List<Integer>output = input.stream()
									.skip(2)
									.collect(Collectors.toList());
		
		output.forEach(num -> System.out.print(num+","));
		System.out.println();
	}
	
	public static void skipElementsAttempt2 (List<Integer>input) {
		
		List<Integer>output = input.stream()
									.skip(4)
									.collect(Collectors.toList());
		
		output.forEach(num->System.out.print(num+","));
		System.out.println();
	}

}
