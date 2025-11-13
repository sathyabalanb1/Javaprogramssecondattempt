package programs;

public class Anagrams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		boolean ans;
		ans=isAnagrams("silenT","Listen");
		System.out.println(ans);
		
		ans=isAnagrams("Army","Mary");
		System.out.println(ans);
		
		ans=isAnagrams("a gentleman","elegantman");
		System.out.println(ans);
		
		ans=isAnagrams("dormitory!","!dirty room");
		System.out.println(ans);
		
		ans=isAnagrams("sathya","!balaaa");
		System.out.println(ans);
		
		ans=isAnagrams("sathya","");
		System.out.println(ans);

	}
	
	public static String removePunctuations (String s1) {
		
		int i=0;
		char c;
		
		StringBuilder sb = new StringBuilder();
		
		while(i<s1.length()) {
			
			c=s1.charAt(i);
			if(c>='a' && c<='z') {
				sb.append(c);
			}else if(c>='A' && c<='Z') {
				sb.append(c);
			}
			i++;
		}
		
		return sb.toString();
		
	}
	
	public static String toLowerCase (String s1) {
		
		int i=0;
		char c,ch;
		StringBuilder sb = new StringBuilder();
		
		while(i<s1.length()) {
			
			c=s1.charAt(i);
			
			if(c>='a' && c<='z') {
				sb.append(c);
			}else {
				c = (char) (c+32);
				sb.append(c);
			}
			i++;
		}
		
		return sb.toString();
	}
	
	public static boolean isAnagrams (String s1, String s2) {
		
		int i=0,j=0;
		char c,d;
		
		s1=removePunctuations(s1);
		s2=removePunctuations(s2);
		
		if(s1.length() != s2.length() || s1.length()==0 || s2.length()==0) {
			return false;
		}
		
		s1=toLowerCase(s1);
		s2=toLowerCase(s2);
		
		int count[] = new int[26];
		int sum[] = new int[26];
		
		while(i<s1.length()) {
			c=s1.charAt(i);
			count[c-97]++;
			i++;
		}
		
		while(j<s2.length()) {
			d=s2.charAt(j);
			sum[d-97]++;
			j++;
		}
		
		return elementWiseEqual(count,sum);
	}
	
	public static boolean elementWiseEqual (int x[], int y[]) {
		
		int i=0;
		
		if(x.length != y.length) {
			return false;
		}
		
		while(i<x.length) {
			
			if(x[i] != y[i]) {
				return false;
			}
			i++;
		}
		
		return true;
	}

}
