package jdbc_example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class BatchProcessing_ex {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/world","root","pawan123");
			PreparedStatement pt=prepareStatement("insert into world(auserName,aPass,abalance)values(?,?,?)");
			pt.setInt(1,999);
			pt.setString(2, "pawan");
			pt.setInt(2, 24);
			int n=pt.executeUpdate();
			System.out.println(n+"row inserted");
			
		}catch(Exception e) {
			System.out.println(e);
		}

	}

	private static PreparedStatement prepareStatement(String string) {
		// TODO Auto-generated method stub
		return null;
	}

}
