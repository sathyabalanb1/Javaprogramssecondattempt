package programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Removeoccurrence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {11,7,9,15,4,7,8,24,19,7};
		
		int b[] = {1,2,3,4,5};
		
		int c[] = {12};
		
		int ans[];
		ans=removeOccurrence(a,7);
		System.out.println(Arrays.toString(ans));
		
		ans=removeOccurrence(b,10);
		System.out.println(Arrays.toString(ans));
		
		ans=removeOccurrence(c,12);
		System.out.println(Arrays.toString(ans));

	}
	
	public static int[] removeOccurrence (int x[],int n) {
		
		int i=0;
		List<Integer>output = new ArrayList<>();
		
		while(i<x.length) {
			if(n !=x[i]) {
				output.add(x[i]);
			}
			i++;
		}
		
		x=output.stream().mapToInt(Integer::intValue).toArray();
		
		return x;
	}

}
