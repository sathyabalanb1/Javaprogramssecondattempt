package streamapiprograms;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Findanystring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> words = Arrays.asList("agathiya","agalya","bavithra","Angel");
		
		List<String> words2 = Arrays.asList("bavi","cat","divya","fahath");
		
		findAnyString(words);
		findAnyString(words2);

	}
	
	public static void findAnyString (List<String>input) {
		
		Optional<String> output	= input.stream()
								.filter(word -> word.startsWith("A"))
								.findAny();
		output.ifPresentOrElse(System.out::println, ()->System.out.println("None"));
	}

}
