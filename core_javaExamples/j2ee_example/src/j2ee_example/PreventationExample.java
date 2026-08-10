package j2ee_example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class PreventationExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String Uname = sc.nextLine();

        System.out.print("Enter Password: ");
        String Upass = sc.nextLine();

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3307/world",
                    "root",
                    "pawan123");

            // SQL Query
            String sql = "SELECT * FROM account WHERE accountUserName=? AND apass=?";

            PreparedStatement pt = con.prepareStatement(sql);

            pt.setString(1, Uname);
            pt.setString(2, Upass);

            ResultSet rs = pt.executeQuery();

            if (rs.next()) {
                System.out.println("Login Successful");
                System.out.println("Balance = " + rs.getDouble(3));
            } else {
                System.out.println("Invalid Username or Password");
            }

            rs.close();
            pt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
