package j2ee_example;

import java.sql.Scanner;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Statement;

import jdk.internal.org.jline.terminal.TerminalBuilder.SystemOutput;

import java.sql.Scanner;


public class jdbc_ex3 {

	public static void main(String[] args) {
		/*Scanner sc=new Scanner(System.in);
		System.out.println("Id :");
		int id=sc.nextInt();
		System.out.println("use name: ");
		String n=sc.next();
		System.out.println("user age: ");
		int age=sc.nextInt();*/
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/svpcet_clg\","root","pawan123");
			Statement st=con.createStatement();
		    Resultset rs=st.executeQuery("select * from users");
			while(rs.next()) {
				System.out.println("Name: "+rs.getInt(1));
				System.out.println("Name: "+rs.getString(2));
				System.out.println("Age: "+rs.getInt(3));
			}
			
			sc.close();
			
		}catch(Exception e) {
			System.out.println(e);
		}
		

	}

}
