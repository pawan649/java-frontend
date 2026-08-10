package array2d;

import java.util.Arrays;
import java.util.Scanner;

public class Transposeofmatrix {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int rows=sc.nextInt();
		int cols=sc.nextInt();
		int[][]transpose=new int [rows][cols];
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				transpose[i][j]=sc.nextInt();
			}
		}
		System.out.println("matrix elements");
		System.out.println(Arrays.deepToString(transpose));
		
		int [][]  result=new int [rows][cols];
		
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				result[j][i]=transpose[i][j];
			}
		}
		System.out.println("Result Array");
		System.out.println(Arrays.deepToString(transpose));
		

	}

}
