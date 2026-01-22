package jdbc_connection;

/*Callable Statement in JDBC is used to call stored procedures in a database.
 * 
 *Stored Procedures are precompiled collections of one or more SQL elements, which 
 *can be executed as a single unit.
 *
 *Callable Statement Allows you to execute these stored procedures and retrieve their 
 *output parameters.
 */
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ExampleForCallableStatement {

	public static void main(String[] args) {
		
		String jdbcurl = "jdbc:mysql://localhost:3306/anpd3911";
		String username = "root";
		String password = "root";
		
		String userId = "1";
		
		String callProcedure = "{CALL getById(?)}";
		
		try(Connection c = DriverManager.getConnection(jdbcurl, username, password);
			CallableStatement cs = c.prepareCall(callProcedure))
		{
			cs.setString(1, userId);
			
			ResultSet rs = cs.executeQuery();
			
			while(rs.next())
			{
				String userName = rs.getString("name");
				String email = rs.getString("Email");
				System.out.println("Name : " + userName + ", Email : "+email);
			}
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}

	}

}
