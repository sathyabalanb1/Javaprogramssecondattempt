package streamapiprograms;

import java.util.Arrays;
import java.util.List;

public class Countwordsexpectedlength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String>words = Arrays.asList("sathya","cat","bat","rat","shot");
		
		countWordsGreaterThanThree(words);

	}
	
	public static void countWordsGreaterThanThree (List<String>input) {
		
		long total = input.stream()
							.filter(word -> word.length()>3)
							.count();
		
		System.out.println(total);
	}

}
