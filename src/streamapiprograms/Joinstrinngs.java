package streamapiprograms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Joinstrinngs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String>words = Arrays.asList("swapna","swathi","kavinila","angeline");
		
	//	concatenateToSingleString(words);
		
		concatenateToSingleString(words);

	}
	
	public static void concatenateToSingleString (List<String>input) {
		
		String output = input.stream()
			.collect(Collectors.joining(","));
		
		System.out.println(output);
	}
	
	public static void concatenateToSingleStringAttempt2 (List<String>input) {
		
		String output = input.stream()
								.collect(Collectors.joining(","));
		
		System.out.println(output);
	}

}
