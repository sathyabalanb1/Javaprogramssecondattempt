package programs;

public class Checksum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
        checkSum(32346);
		
		checkSum(500);
		
		checkSum(81);
		
		checkSum(42);
		
		checkSum(87);
		
		checkSum(5);
		
		checkSum(40321);
		
		checkSum(23456); 
		
		checkSum(9999); 
		
		
		
	
	}
	
	public static void checkSum (int n) {
		
		if(n>=0 && n<=9) {
			System.out.println(n);
			System.out.println("The unit digit itself is the checkdigit");
			System.out.println("There are no \"other digits\" left to compute an average");
			return;
		}
		
		int checkDigit=n%10,num=n/10,count=0,csum=0,mod,checkSum;
		
		while(num!=0) {
			count++;
			mod=num%10;
			csum=csum+mod*2;
			num=num/10;
		}
		checkSum=csum/count;
		
		if(checkSum>9) {
			num=checkSum;
			csum=0;
			while(num!=0) {
				mod=num%10;
				csum=csum+mod;
				num=num/10;
			}
			checkSum=csum;
		}
		
		if(checkSum==checkDigit) {
			System.out.println("Input: "+n+","+"Checkdigit: "+checkDigit);
			System.out.println("SUCCESS");
		}else {
			System.out.println("Input: "+n+","+"Checkdigit: "+checkDigit);
			System.out.println("FAIL");
		}
		
		return;
	}

}
