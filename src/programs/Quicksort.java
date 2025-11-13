package programs;

import java.util.Arrays;

public class Quicksort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {7,6,10,5,9,2,1,15,7};
		
		quickSort(a,0,a.length-1);
		System.out.println(Arrays.toString(a));

	}
	
	public static void quickSort (int x[],int lb, int ub) {
		
		int loc;
		
		if(lb<ub) {
			loc = partition(x,lb,ub);
			quickSort(x,lb,loc-1);
			quickSort(x,loc+1,ub);
		}
		
		return;
	}
	
	public static int partition (int x[],int lb,int ub) {
		
		int start=lb,end=ub,pivot=x[lb],pivotpos=lb,temp;
		
		while(start<end) {
			
			while(x[start]<=pivot) {
				start++;
				if(start==x.length-1) {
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
				temp=x[start];
				x[start]=x[end];
				x[end]=temp;
			}
		}
		
		temp=x[pivotpos];
		x[pivotpos]=x[end];
		x[end]=temp;
		
		return end;
	}

}
