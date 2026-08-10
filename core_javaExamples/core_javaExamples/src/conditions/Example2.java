package conditions;
import java.util.Scanner;

public class Example2 {
	
	public static void main(String[] arges) {
		Scanner sc=new Scanner(System.in);
		int age=sc.nextInt();
		if(age>=18)
		{
			System.out.println("Eligible to vote");
		}
		else
		{
			System.out.println("Not eligible for the vote");
		}
		
	}
	
	

}
