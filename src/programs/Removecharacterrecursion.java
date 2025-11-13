package programs;

public class Removecharacterrecursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String ans;
		ans=removeCharacterRecursion("sathyabalan",'a');
		System.out.println(ans);
		
		ans=removeCharacterRecursion(null,'a');
		System.out.println(ans);
		
		ans=removeCharacterRecursion("bavithra",'s');
		System.out.println(ans);
		
		ans=removeCharacterRecursion("",'s');
		System.out.println(ans);
		
		ans=removeCharacterRecursion("indhumathi",'i');
		System.out.println(ans);
		
		ans=removeCharacterRecursion("iiiiiiiii",'i');
		System.out.println(ans);

	}
	
	public static String removeCharacterRecursion (String s,char ch) {
		
		if(s == null || s.isEmpty()) {
			return s;
		}
		
		int i=0;
		char c;
		
		c=s.charAt(0);
		
		if(ch==c) {
			return removeCharacterRecursion(s.substring(1),ch);
		}
		
		return s.charAt(0)+removeCharacterRecursion(s.substring(1),ch);
		
	}

}
