package programs;

public class Transposetwodimensionalarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[][] = { {10,11,12}, {13,14,15}, {16,17,18} };
		System.out.println("Before Transpose");
		Printtwodimensionalarray.printTwoDimensionalArray(a);
		System.out.println("After Transpose");
		transposeTwoDimensionalArray(a);
		Printtwodimensionalarray.printTwoDimensionalArray(a);
		

	}
	
	public static void transposeTwoDimensionalArray (int x[][]) {
		
		int i=0,j=0,temp;
		
		while(i<x.length) {
			j=i;
			while(j<x.length) {
				temp=x[i][j];
				x[i][j]=x[j][i];
				x[j][i]=temp;
				j++;
			}
			i++;
		}
		
		return;
	}

}
