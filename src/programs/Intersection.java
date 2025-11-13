package programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Intersection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {2,4,6,8,10};
		int b[] = {1,3,5,7,9};
		
		int c[] = {21,34,41,22,35};
		int d[] = {11,21,34,45,61};
		
		int e[] = {12,12,13,14,15,15,15,17,18,21,21,21};
		int f[] = {12,12,12,15,17,17,17,19,21};
		
		int ans[];
		ans=interSection(a,b);
		System.out.println(Arrays.toString(ans));
		
		ans=interSection(c,d);
		System.out.println(Arrays.toString(ans));
		
		ans=interSection(e,f);
		System.out.println(Arrays.toString(ans));

	}
	
	public static int [] interSection (int x[],int y[]) {
		int i=0,j=0;
		
		List<Integer>result = new ArrayList<>();
		
		while(i<x.length && j<y.length) {
			if(x[i]==y[j]) {
				
				if(result.isEmpty() || result.get(result.size()-1) != x[i]) {
					result.add(x[i]);
				}
				i++;
				j++;
			}else if(x[i]<y[j]) {
				i++;
			}else if(x[i]>y[j]) {
				j++;
			}
		}
		
		return result.stream().mapToInt(Integer::intValue).toArray();
		
		
	}

}
