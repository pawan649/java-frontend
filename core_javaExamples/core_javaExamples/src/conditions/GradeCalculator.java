package conditions;
import java.util.Scanner;

public class GradeCalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt();
		if(m>90 && m<100) {
			System.out.println("Grade A");
		
		
		
	}
		else if(m>75 && m<90)
		{
			System.out.println("Grade B");
			
		}
		else if(m>65 && m<75) {
			System.out.println("Grade c");
		}
		else if(m>50 && m<65) {
			System.out.println("Grade D");
		}
		else {
			System.out.println("Fail");
		}
	}

}
