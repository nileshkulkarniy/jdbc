package jdbc_connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class ExampleForConnection {

	public static void main(String[] args) {
		
		String jdbcurl = "jdbc:mysql://localhost:3306/anudip3911";
		String username = "root";
		String password = "";
		
		try {
			Connection c = DriverManager.getConnection(jdbcurl,username,password);
			System.out.println("Connection successful");
			c.close();
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}

}