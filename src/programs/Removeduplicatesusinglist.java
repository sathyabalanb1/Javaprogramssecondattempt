package programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Removeduplicatesusinglist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {10,10,10,10,12,12,12,15,15,18,18,19,20};
		
		int b[] = {5,2,1,3,4};
		
		int c[] = {13,12,13};
		
		int ans[];
		ans=removeDuplicatesUsingList(a);
		System.out.println(Arrays.toString(ans));
		
		ans=removeDuplicatesUsingList(b);
		System.out.println(Arrays.toString(ans));
		
		ans=removeDuplicatesUsingList(c);
		System.out.println(Arrays.toString(ans));

	}
	
	public static int [] removeDuplicatesUsingList (int x[]) {
		
		int i=0,j=0;
		
		Arrays.sort(x);
		
		List<Integer>output = new ArrayList<>();
		
		while(i<x.length) {
			j=i;
			output.add(x[i]);
			while(j<x.length) {
				if(x[i]==x[j]) {
					j++;
				}else {
					break;
				}
			}
			i=j;
		}
		
		return output.stream().mapToInt(Integer::intValue).toArray();
	}

}
