package programs;

public class Permutations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		generatePermutations("xyz","");

	}
	
	public static void generatePermutations (String str, String prefix) {
		
		int i=0;
		
		String remaining;
		
		if(str.isEmpty()) {
			System.out.println(prefix);
			return;
		}
		
		while(i<str.length()) {
			
	//		remaining = str.substring(0, i) + str.substring(i);
			remaining = str.substring(0, i) + str.substring(i+1);
			generatePermutations(remaining,prefix+str.charAt(i));
			i++;
		}
		
		return;
	}

}
