package programs;

import java.util.Arrays;

public class Quicksortversiontwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {12,7,25,3,18,10};
		
		int b[] = {8,4};
		
		int c[] = {5};
		
		quickSort(a,0,a.length-1);
		System.out.println(Arrays.toString(a));
		
		quickSort(b,0,b.length-1);
		System.out.println(Arrays.toString(b));
		
		quickSort(c,0,c.length-1);
		System.out.println(Arrays.toString(c));
		

	}
	
	public static void quickSort (int x[],int lb,int ub) {
		
		int loc;
		
		if(lb<ub) {
			loc=partition(x,lb,ub);
			quickSort(x,lb,loc-1);
			quickSort(x,loc+1,ub);
		}
		
		return;
	}
	
	public static int partition(int x[],int lb,int ub) {
		
		int start=lb,end=ub,pivot=x[lb],pivotpos=lb,temp;
		
		while(start<end) {
			
		while(x[start]<=pivot) {
			start++;
			if(start==x.length) {
				break;
			}
		}
		
		while(x[end]>pivot) {
			end--;
			if(end==0) {
				break;
			}
		}
		
		if(start<end) {
			temp=x[end];
			x[end]=x[start];
			x[start]=temp;
		}
		
	}
		temp=x[end];
		x[end]=x[pivotpos];
		x[pivotpos]=temp;
		
		return end;
	}

}
