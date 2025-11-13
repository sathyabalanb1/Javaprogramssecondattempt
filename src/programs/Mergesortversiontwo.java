package programs;

import java.util.Arrays;

public class Mergesortversiontwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {15,29,7,6,18,13,5};
		
		int b[] = {12};
		
		int c[] = {4,3};
		
		mergeSort(a,0,a.length-1);
		System.out.println(Arrays.toString(a));
		
		mergeSort(b,0,b.length-1);
		System.out.println(Arrays.toString(b));
		
		mergeSort(c,0,c.length-1);
		System.out.println(Arrays.toString(c));
		

	}
	
	public static void mergeSort (int x[],int lb, int ub) {
		
		int mid;
		
		if(lb<ub) {
			mid = (lb+ub)/2;
			mergeSort(x,lb,mid);
			mergeSort(x,mid+1,ub);
			merge(x,lb,mid,mid+1,ub);
		}
		
		return;
	}
	
	public static void merge (int x[],int lb,int mid,int midplus,int ub) {
		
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
			m++;
			l++;
		}
		
		return;
	}

}
