package array2d;

import java.util.Scanner;

public class DiagonalArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int rows=sc.nextInt();
		int cols=sc.nextInt();
		int[][] nums=new int[rows][cols];
		//read Array elements
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				nums[i][j]=sc.nextInt();
				
			}
		}
		//print diagonal elements
		for(int i=0;i<rows;i++) {
			System.out.print(nums[i][i]);
		}
		System.out.println();
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				if(i==j) {
				System.out.print(nums[i][j]+"");
				}
				else {
					System.out.print("0");
				}
		
			}
			System.out.println();
		}
		
		
	}

}
