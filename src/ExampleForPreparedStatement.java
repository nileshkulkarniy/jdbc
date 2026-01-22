package jdbc_connection;
/* Prepared Statement :
 * 
 * A prepared statement in JDBC is a precompiled SQL Statement that can be executed
 * multiple times with different parameters.
 * 
 * Prepared statements are particularly useful when you need to execute the same
 * statement multiple times with different parameter values, as they are compiled
 * only once and can be executed multiple times, reducing overhead.
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ExampleForPreparedStatement {

	public static void main(String[] args) {
		
		String jdbcurl = "jdbc:mysql://localhost:3306/anpd3911";
		String username = "root";
		String password = "root";
		
		int userId = 2;
		String userName = "Vanisha";
		String userEmail = "vanisha@gmail.com";
		
		String insertData = "INSERT INTO user(id, name, email) VALUES(?, ?, ?)";
		
		Connection c = null;
		
		try {
			c = DriverManager.getConnection(jdbcurl, username, password);
			PreparedStatement ps = c.prepareStatement(insertData);
			ps.setInt(1, userId);
			ps.setString(2, userName);
			ps.setString(3, userEmail);
			
			int rowsAffected = ps.executeUpdate();
			
			if(rowsAffected > 0)
			{
				System.out.println("Record inserted successfully");
			}
			else
			{
				System.out.println("Failed to insert record");
			}
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		finally {
			try {
				c.close();
			}
			catch(SQLException e)
			{
				e.printStackTrace();
			}
		}
		
	}

}
