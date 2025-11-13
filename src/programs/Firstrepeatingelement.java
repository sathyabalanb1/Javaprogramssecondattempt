package programs;

public class Firstrepeatingelement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {10,5,3,4,3,5,6};
		
		int b[] = {6};
		
		int c[] = {10,11,12,13,14,15};
		
		int d[] = {23,26,29,30,31,34,36,38,38};
		
		int ans;
		ans=firstRepeatingElement(a);
		System.out.println(ans);
		
		ans=firstRepeatingElement(b);
		System.out.println(ans);
		
		ans=firstRepeatingElement(c);
		System.out.println(ans);
		
		ans=firstRepeatingElement(d);
		System.out.println(ans);

	}
	
	public static int firstRepeatingElement (int x[]) {
		
		int i=0,j=0;
		
		if(x.length==1) {
			return x[i];
		}
		
		while(i<x.length) {
			j=i+1;
			while(j<x.length) {
				if(x[i]==x[j]) {
					return x[i];
				}
				j++;
			}
			i++;
		}
		
		return -1;
	}

}
