package programs;

public class Printtwodimensionalarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[][] = { {10,11,12},{13,14,15},{16,17,18,19}};
		
		printTwoDimensionalArray(a);

	}
	
	public static void printTwoDimensionalArray (int x[][]) {
		int i=0,j=0;
		
		while(i<x.length) {
			j=0;
			while(j<x[i].length) {
				System.out.print(x[i][j]+" ");
				j++;
			}
			System.out.println();
			i++;
		}
	}

}
