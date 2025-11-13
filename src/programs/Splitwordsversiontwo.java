package programs;

import java.util.ArrayList;
import java.util.List;

public class Splitwordsversiontwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String>output;
		output=splitWords("I love      gracy i want to enjoy      gracy     ");
		printWords(output);
		
		output=splitWords("!@#$%^&*() )(*&^%$32!");
		printWords(output);

	}
	
	public static List<String> splitWords (String s1){
		
		int i=0,j=0,k=0,l=0,start=0,end=0,count=0;
		char c,d,e,ch;
		String temp;
		List<String>result = new ArrayList<>();
		
		while(i<s1.length()-1) {
			j=i;
			while(j<s1.length()) {
				c=s1.charAt(j);
				if(isAlphabet(c)) {
					count++;
					break;
				}
				j++;
			}
			
			if(count>0) {
				start=j;
			}else {
				return result;
			}
			k=start;
			
			while(k<s1.length()-1) {
				l=k+1;
				d=s1.charAt(k);
				e=s1.charAt(l);
				if(isAlphabet(d) && !isAlphabet(e)) {
					end=k;
					temp=pickWord(start,end,s1);
					result.add(temp);
					break;
				}
				k++;
			}
			i=l;
			count=0;
		}
		if(i==s1.length()-1) {
			ch=s1.charAt(i);
			if(isAlphabet(ch)) {
				end=i;
				temp=pickWord(start,end,s1);
				result.add(temp);
			}
		}
		return result;
	}
	
	public static boolean isAlphabet (char c) {
		
		if(c>='a' && c<='z') {
			return true;
		}else if(c>='A' && c<='Z') {
			return true;
		}else {
			return false;
		}
	}
	
	public static String pickWord (int start,int end, String s1) {
		
		int i=start;
		char c;
		
		StringBuilder sb = new StringBuilder();
		
		while(i<=end) {
			c=s1.charAt(i);
			sb.append(c);
			i++;
		}
		
		return sb.toString();
	}
	
	public static void printWords (List<String>words) {
		
		int i=0;
		
		if(words.size()==0) {
			System.out.println("Invalid Output");
			return;
		}
		
		while(i<words.size()) {
			System.out.println(words.get(i)+" ");
			i++;
		}
		return;
	}

}
