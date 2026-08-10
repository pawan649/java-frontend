package jdbc_Example;
import java.sql.*;

public class JDBC_Example2 { 

	public static void main(String[] args) {
		try {
		//step-1 load driver class-mysql
		Class.forName("com.mysql.cj.jdbc.Driver");
		//step-2 establish the connection
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/svpcet_clg","root","password");
		//step-3 create statement object
		Statement st=con.createStatement();
		//step-4 excute query
		st.execute("insert into usres(uId,uName,uAge) values(456,'vikash',45)");
		System.out.println("Query successfully excuted");
		con.close();
		}catch(Exception e) {
			System.out.println(e);
		}
     
	}

}