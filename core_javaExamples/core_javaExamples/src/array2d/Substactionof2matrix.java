package array2d;

import java.util.Arrays;
import java.util.Scanner;

public class Substactionof2matrix {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter row size for matrix1");
		int row1=sc.nextInt();
		System.out.println("Enter col size for matrix1");
		int col1=sc.nextInt();
		int[][]matrix1= new int [row1][col1];
		for(int i=0;i<row1;i++) {
			for(int j=0;j<col1;j++) {
				matrix1[i][j]=sc.nextInt();
			}
		}
		System.out.println("Enter row size for matrix2");
		int row2=sc.nextInt();
		System.out.println("Enter col size for matrix2");
		int col2=sc.nextInt();
		int [][]matrix2=new int [row2][col2];
		for(int i=0;i<row2;i++) {
			for(int j=0;j<col2;j++) {
				matrix2[i][j]=sc.nextInt();
			}
		}
		int [][] result=new int[row1][col1];
		for(int i=0;i<row1;i++) {
			for(int j=0;j<col2;j++) {
				result[i][j]=matrix1[i][j]-matrix2[i][j];
			}
		}
		System.out.println("result matrix");
		for(int i=0;i<row1;i++) { 
			for(int j=0;j<col1;j++) {
				System.out.print(result[i][j]+" ");
			}
			
			
		
		System.out.println(Arrays.deepToString(result));
		}
		
		
	}

}
