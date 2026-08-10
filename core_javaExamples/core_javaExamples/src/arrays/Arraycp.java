package arrays;

import java.io.PrintStream;
import java.util.Arrays;

public class Arraycp {

	public static void main(String[] args) {
		int [] arr= {10,20,45,67,89};
		System.out.println("size of arr="+arr.length);
		int[] nums= {4,1,56,33,67};
		Arrays.sort(nums);
		PrintStream printStream = new PrintStream(null);
		printStream.println("Sorted array"+Arraays.toString());
		
		int[] arr1=new int[5];
		System.out.println(Arrays.toString(arr1));
		Arrays.fill(arr1, -1);
		System.out.println(Arrays.toString(arr1));
		
		int[] arr2= {4,5,6,2,6};
		int[] copyArray=Arrays.copyOf(arr2, 5);
		System.out.println(Arrays.equals(arr1,arr2));
	}
}


