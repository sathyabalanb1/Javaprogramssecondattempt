package programs;

import java.util.Arrays;

public class Longestsequenceversiontwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {1,2,3,4,100,200};
		
		int b[] = {5,7,10,11,12,15,16,17,18};
		
		int c[] = {8,10,12,13,17,18,19,20,24,25,26};
		
		int d[] = {7,9,10,13,15,16,95};
		
		int e[] = {2,4,6,8,10};
		
		int ans[];
		ans=longestSequence(a);
		System.out.println(Arrays.toString(ans));
		
		ans=longestSequence(b);
		System.out.println(Arrays.toString(ans));
		
		ans=longestSequence(c);
		System.out.println(Arrays.toString(ans));
		
		ans=longestSequence(d);
		System.out.println(Arrays.toString(ans));
		
		ans=longestSequence(e);
		System.out.println(Arrays.toString(ans));


	}
	
	public static int [] longestSequence (int x[]) {
		
		int i=0,j=0,k=0,start=0,end=0,count=0,total=0;
		
		int output[];
		
		Arrays.sort(x);
		
		while(i<x.length-1) {
			j=i;
			while(j<x.length-1) {
				k=j+1;
				if(x[j]+1==x[k]) {
					count++;
					j++;
				}else if(j==0) {
					break;
				}else if(j!=0) {
					if(x[j]-1==x[j-1]) {
						count++;
						break;
					}else {
						break;
					}
				}
			}
			
			if(j==x.length-1) {
				if(x[j]-1==x[j-1]) {
					count++;
					if(total<count) {
						total=count;
						start=i;
						end=j;
						break;
					}
				}
			}
			
			if(total<count) {
				total=count;
				start=i;
				end=j;
			}
			i=k;
			count=0;
		}
		
		if(total==0) {
			return x;
		}
		
		output=copyNumbers(start,end,total,x);
		return output;
	}
	
	public static int[] copyNumbers (int start,int end,int total,int x[]) {
		
		int i=start,k=0;
		
		int result[] = new int[total];
		
		while(i<=end) {
			result[k]=x[i];
			i++;
			k++;
		}
		
		return result;
	}

}
