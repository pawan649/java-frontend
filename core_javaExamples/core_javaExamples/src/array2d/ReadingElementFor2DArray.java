package array2d;

import java.util.Scanner;

public class ReadingElementFor2DArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter row size");
		int rows =sc.nextInt();
		System.out.println("Enter col size");
		int cols=sc.nextInt();
		int[][] nums=new int[rows][cols];
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				nums[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				System.out.print(nums[i][j]+" ");
			}
			System.out.println();
		}

	}

}
