package programs;

public class Removecharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String ans;
		ans=removeCharacter("sathyabalan",'a');
		System.out.println(ans);
		
		ans=removeCharacter("aaaa",'a');
		System.out.println(ans);
		
		ans=removeCharacter("bavithra",'z');
		System.out.println(ans);
		
		ans=removeCharacter("",'z');
		System.out.println(ans);
		
		ans=removeCharacter("zebra",'z');
		System.out.println(ans);
		
		ans=removeCharacter(null,'z');
		System.out.println(ans);

	}
	
	public static String removeCharacter (String s1, char c) {
		
		int i=0;
		char ch;
		
		if(s1==null || s1.length()==0) {
			return s1;
		}
		
		StringBuilder sb = new StringBuilder(s1);
		
		while(i<sb.length()) {
			ch=sb.charAt(i);
			if(c==ch) {
				sb.deleteCharAt(i);
			}else {
				i++;
			}
		}
		
		return sb.toString();
	}

}
