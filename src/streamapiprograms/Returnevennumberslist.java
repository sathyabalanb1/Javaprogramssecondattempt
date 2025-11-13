package streamapiprograms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Returnevennumberslist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer>ip = Arrays.asList(3,9,22,15,8,18,7,23,11,38,46);
		
		List<Integer>ans;
		ans=returnEvenNumbersList(ip);
		ans.stream().forEach(System.out::println);
		

	}
	
	public static List<Integer> returnEvenNumbersList (List<Integer>input){
		
		List<Integer>output = input.stream()
									.filter(num->num%2==0)
									.collect(Collectors.toList());
		
		return output;
	}

}
