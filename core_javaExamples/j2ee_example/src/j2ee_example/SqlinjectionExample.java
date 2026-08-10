package j2ee_example;

import java.beans.Statement;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class SqlinjectionExample {
	public static void main(String[] args) {
		try {
			
		
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter Acount user name");
		String aUserName=br.readLine();
		System.out.println("Enter password for the user");
		String Apass=br.readLine();
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3307/world","root","pawan123");
		Statement st=(Statement) con.createStatement();
		String sqlQ="select*from account where accountUserName='"+aUserName+"'AND Apass='"+Apass+"';";
		ResultSet rs=((java.sql.Statement) st).executeQuery(sqlQ);
		if(rs.next()) {
			System.out.println("Acount Balancec="+rs.getDouble(3));
		}
		}catch(Exception e) {
			System.out.println(e);
		}
	}

}
