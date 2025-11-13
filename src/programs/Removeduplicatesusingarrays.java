package programs;

import java.util.Arrays;

public class Removeduplicatesusingarrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {10,10,10,10,12,12,12,15,15,18,18,19,20};
		
		int b[] = {5,2,1,3,4};
		
		int c[] = {13,12,13};
		
		int ans[];
		ans=removeDuplicates(a);
		System.out.println(Arrays.toString(ans));
		
		ans=removeDuplicates(b);
		System.out.println(Arrays.toString(ans));
		
		ans=removeDuplicates(c);
		System.out.println(Arrays.toString(ans));

	}
	
	public static int [] removeDuplicates (int x[]) {
		
		int i=0,j=0,k=0,count=0;
		
		count=uniqueNumbersCount(x);
		
		int output[] = new int[count];
		
		while(i<x.length) {
			j=i;
			output[k]=x[i];
			while(j<x.length) {
				if(x[i]==x[j]) {
					j++;
				}else {
					break;
				}
			}
			i=j;
			k++;
		}
		
		return output;
		
	}
	
	public static int uniqueNumbersCount (int x[]) {
		
		int i=0,j=0,uniquecount=0;
		
		Quicksort.quickSort(x, 0, x.length-1);
		
		while(i<x.length) {
			j=i;
			uniquecount++;
			while(j<x.length) {
				if(x[i]==x[j]) {
					j++;
				}else {
					break;
				}
			}
			i=j;
		}
		
		return uniquecount;
	}

}
