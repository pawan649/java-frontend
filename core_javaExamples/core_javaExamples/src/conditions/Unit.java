package conditions;
import java.util.Scanner;



public class Unit {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double unit=sc.nextInt();
		if(unit>0 && unit<=100)
		{
			
			System.out.println(unit*1.5);
		}
		else if(unit>=101 && unit<=200)
		{
			
			System.out.println(unit*2.0);
		}
		else if(unit>=201 && unit<=300)
		{
			
			System.out.println(unit*3.0);
			
		}
		else
		{
			
			System.out.println(unit*5.0);
		}
		
		
	}

}
