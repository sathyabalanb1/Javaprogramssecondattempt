package programs;

import java.util.HashMap;
import java.util.Map;

public class Highestoccurredcharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a = "abaabacdecadddddlkjdklko";
		
		highestOccurredCharacter(a);
		
		highestOccurredCharacter("");
		
		highestOccurredCharacter("123456789987652222");

	}
	
	public static void highestOccurredCharacter (String s1) {
		
		if(s1==null || s1.length()==0) {
			System.out.println("Invalid input");
			return;
		}
		
		Map<Character,Integer>frequencyMap = new HashMap<>();
		
		for(char ch:s1.toCharArray()) {
			frequencyMap.put(ch, frequencyMap.getOrDefault(ch, 0)+1);
		}
		
		char maxChar='\0';
		int maxFrequency=0;
		
		for(Map.Entry<Character, Integer>entry:frequencyMap.entrySet()) {
			if(maxFrequency<entry.getValue()) {
				maxFrequency=entry.getValue();
				maxChar=entry.getKey();
			}
		}
		
		System.out.println("Max Occurred Character is: "+maxChar);
		return;
	}

}
