package programs;

public class Toptwonumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {18,44,25,39,44,39};
		
		int b[] = null;
		
		int c[] = {45};
		
		int d[] = {23,8,5,36,24,36,27};
		
		topTwoNumbers(a);
		
		topTwoNumbers(b);
		
		topTwoNumbers(c);
		
		topTwoNumbers(d);

	}
	
	public static void topTwoNumbers (int x[]) {
		
		if(x==null || x.length<2) {
			System.out.println("Array must contain atleast two numbers");
			return;
		}
		
		int firstMax = Integer.MIN_VALUE;
		int secondMax = Integer.MIN_VALUE;
		
		for(int num: x) {
			if(num>firstMax) {
				firstMax = num;
			}else if(num>secondMax && num<firstMax) {
				secondMax = num;
			}
		}
		
		if(secondMax==Integer.MIN_VALUE) {
			System.out.println("First max number: "+firstMax+" Second max number: "+"Not found");
		}else {
			System.out.println("First max number: "+firstMax+" Second max number: "+secondMax);
		}
		
		return;
		
	}

}
