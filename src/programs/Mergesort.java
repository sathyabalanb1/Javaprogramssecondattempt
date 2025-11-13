package programs;

import java.util.Arrays;

public class Mergesort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {15,5,24,8,1,3,16,10,20};
		
		mergeSort(a,0,a.length-1);
		System.out.println(Arrays.toString(a));

	}
	
	public static void mergeSort (int x[],int lb, int ub) {
		
		int mid;
		
		if(lb<ub) {
			mid=(lb+ub)/2;
			mergeSort(x,lb,mid);
			mergeSort(x,mid+1,ub);
			merge(x,lb,mid,mid+1,ub);
		}
		
		return;
	}
	
	public static void merge(int x[],int lb,int mid,int midplus,int ub) {
		
		int i=lb,j=midplus,k=0,l=0,m=lb;
		
		int temp[] = new int[(ub-lb)+1];
		
		while(i<=mid && j<=ub) {
			
			if(x[i]<x[j]) {
				temp[k]=x[i];
				k++;
				i++;
			}else {
				temp[k]=x[j];
				k++;
				j++;
			}
		}
		
		while(i<=mid) {
			temp[k]=x[i];
			k++;
			i++;
		}
		
		while(j<=ub) {
			temp[k]=x[j];
			k++;
			j++;
		}
		
		while(l<temp.length) {
			x[m]=temp[l];
			l++;
			m++;
		}
		
		return;
	}

}
