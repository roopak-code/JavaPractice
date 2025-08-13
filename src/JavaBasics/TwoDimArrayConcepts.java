package JavaBasics;

public class TwoDimArrayConcepts {

	public static void main(String[] args) {
		
		String x[][]= new String[2][3];
		
		System.out.println(x.length); // this will give total number of rows
		System.out.println(x[0].length);  // this will give total number of columns
		
		x[0][0]="Abc";
		x[0][1]="Def";
		x[0][2]="ghi";
		x[1][0]="ghi";
		x[1][1]="Def";
		x[1][2]="Abc";
		
		
		
		System.out.println(x[1][1]);
		
		// To print all the values of an array
		
		for(int row=0;row<x.length;row++) {
			for(int col=0; col < x[0].length; col++) {
				System.out.println(x[row][col]);
			}
		}
		
		int [][]a= {
				{1,2},
				{3,4}
		};
		
		for (int p=0; p<a.length;p++) {
			
			for (int q=0; q<a[0].length; q++) {
				System.out.println(a[p][q]);
			}
			System.out.println();
		}
		
		for (int arr[]:a) {
			for (int y:arr) {
				System.out.println(y);
			}
		}

	}

}
