package streamapiprograms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Touppercase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String>words = Arrays.asList("reshma","monisha","suganya","gracy");
		
	//	toUpperCase(words);
		
		toUpperCaseAttempt2(words);

	}
	
	public static void toUpperCase (List<String>input) {
		
		List<String>output = input.stream()
									.map(word -> word.toUpperCase())
									.collect(Collectors.toList());
		System.out.println(output);
	}
	
	public static void toUpperCaseAttempt2 (List<String>input) {
		
		List<String>output = input.stream()
									.map(word -> word.toUpperCase())
									.collect(Collectors.toList());
		output.forEach(word -> System.out.println(word));
	}

}
