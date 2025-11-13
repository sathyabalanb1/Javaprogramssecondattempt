package streamapiprograms;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Findmaximumvalue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer>ip = Arrays.asList(2,6,8,12,16,20,9);
		List<Integer>ip2 = Arrays.asList(2);
		
	//	findMaximumValue(ip);
	//	findMaximumValue(ip2);
		
		findMaximumValueAttempt2(ip);
		findMaximumValueAttempt2(ip2);

	}
	
	public static void findMaximumValue (List<Integer>input) {
		
		Optional<Integer>output = input.stream()
										.max(Integer::compareTo);
		
		output.ifPresentOrElse(System.out::println, ()->System.out.println("None"));
										
	}
	
	public static void findMaximumValueAttempt2(List<Integer>input) {
		
		Optional<Integer>output = input.stream()
										.max(Integer::compareTo);
		
		if(output.isPresent()) {
			System.out.println(output.get());
		}else {
			System.out.println("None");
		}
	}

}
