package programs;

public class Reversestringrecursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String ans;
		ans=reverseStringRecursion("sathyabalan");
		System.out.println(ans);
		
		ans=reverseStringRecursion("xy");
		System.out.println(ans);
		
		ans=reverseStringRecursion("z");
		System.out.println(ans);

	}
	
	public static String reverseStringRecursion (String s1) {
		
		if(s1==null || s1.length()<=1) {
			return s1;
		}
		
		int i=0,j=s1.length()-1;
		char c;
		
		c=s1.charAt(j);
		
		return c+reverseStringRecursion(s1.substring(i, j));
	}

}
