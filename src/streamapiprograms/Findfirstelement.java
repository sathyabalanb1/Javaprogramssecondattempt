package streamapiprograms;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Findfirstelement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String>words = Arrays.asList("Yathya","swetha","Swathi","Anbu","Dhinil");
		
		List<String>words2 = Arrays.asList("abc","bca","cab","def","kgf"); 
		
	//	findFirstElement(words);
	//	findFirstElement(words2);
		
		findFirstElementAttempt2(words);
		findFirstElementAttempt2(words2);

	}
	
	public static void findFirstElement (List<String>input) {
		
		Optional<String>output = input.stream()
										.filter(word -> word.startsWith("S"))
										.findFirst();
		
		output.ifPresentOrElse(System.out::println, ()->System.out.println("None"));
	}
	
	public static void findFirstElementAttempt2 (List<String>input) {
		
		Optional<String>output = input.stream()
										.filter(word -> word.startsWith("S"))
										.findFirst();
		
		output.ifPresentOrElse(System.out::println, ()->System.out.println("No Elements Exist"));
		
	}

}
