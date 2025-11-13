package programs;

import java.util.Arrays;

public class Higherfrequencysortversiontwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {3,3,5,5,5,8,8,26,26,26,10,10,10,10,17,16};
		
		higherFrequencySortVersionTwo(a);
		System.out.println(Arrays.toString(a));

	}
	
	public static void higherFrequencySortVersionTwo (int x[]) {
		
		int i=0,j=0,k=0,loopstart=0,numstart=0,numend=0,max=0,maxnumber=0,count=0;
		
		Arrays.sort(x);
		
		while(i<x.length) {
			j=i;
			while(j<x.length) {
				k=j;
				while(k<x.length) {
					if(x[j]==x[k]) {
						count++;
						k++;
					}else {
						break;
					}
				}
				if(max<count) {
					max=count;
					maxnumber=x[j];
					loopstart=i;
					numstart=j;
					numend=k-1;
				}else if(max==count) {
					if(x[j]<max) {
						max=count;
						maxnumber=x[j];
						loopstart=i;
						numstart=j;
						numend=k-1;
					}
				}
				
				j=k;
				count=0;
			}
			rotateArrayCountBased(x,loopstart,numstart,numend,max);
			i=i+max;
			loopstart=0;
			numstart=0;
			numend=0;
			max=0;
		}
		
		return;
	}
	
	public static void rotateArray(int x[],int loopstart,int numstart,int numend) {
		
		int i=numend,j=numend-1,temp=x[numend];
		
		while(i>loopstart) {
			x[i]=x[j];
			i--;
			j--;
		}
		x[loopstart]=temp;
		return;
	}
	
	public static void rotateArrayCountBased(int x[],int loopstart,int numstart,int numend,int max) {
		
		int i=0;
		
		while(i<max) {
			rotateArray(x,loopstart,numstart,numend);
			i++;
		}
		
		return;
	}

}
