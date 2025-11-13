package streamapiprograms;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Groupelements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Person>persons = Arrays.asList(new Person("sathya",31),new Person("bavithra",31),
								new Person("akshidha",20),new Person("monisha",20),new Person("swathika",25));
		
		
	//	groupElements(persons);
		
		groupByElements(persons);
	}
	
	public static void groupElements (List<Person>input) {
		
		Map<Integer,List<Person>>groupedElements = input.stream()
														.collect(Collectors.groupingBy(Person::getAge));
		
		System.out.println(groupedElements);
	}
	
	public static void groupByElements(List<Person>input) {
		
		Map<Integer,List<Person>>groupedElements = input.stream()
														.collect(Collectors.groupingBy(Person::getAge));
		System.out.println(groupedElements);
	}

}
