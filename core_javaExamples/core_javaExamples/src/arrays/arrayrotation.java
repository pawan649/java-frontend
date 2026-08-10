package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class arrayrotation {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size");
		int n=sc.nextInt();
		int[]nums=new int[n];
		for(int i=0;i<n;i++) {
			nums[i]=sc.nextInt();
		}
		System.out.println("Enter left rotate k position");
		int k=sc.nextInt();
		int []result=new int [n];
		for(int i=0;i<n;i++) {
			result[i]=nums[(i+k)%n];
		}
		System.out.println("Result Array ");
		System.out.println(Arrays.toString(result));

	}

}
