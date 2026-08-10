package arrays;

import java.util.Scanner;

public class dupilicate {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter array size");
		int n=sc.nextInt();
		int[]nums=new int[n];
		for(int i=0;i<n;i++) {
			nums[i]=sc.nextInt();
		}
		//remove duplicates
		for(int i=0;i<n;i++) {
			boolean f=false;
						
			for(int j=0;j<i;j++) {
				if(nums[i]==nums[j]) {
					f=true;
					break;
				}
			}
			if(!f) {
				System.out.println(nums[i]+"");
			}
		}

	}

}
