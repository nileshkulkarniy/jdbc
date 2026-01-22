package jdbc_connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/*Scrollable ResultSet
 * -------------------
 * 
 * A scrollable resultSet in JDBC allows you to move the cursor in any direction
 * to navigate through the rows of the result set.
 */

public class ExampleForScrollableResultSet {

	public static void main(String[] args) {
		
		String jdbcurl = "jdbc:mysql://localhost:3306/aits";
		String username = "root";
		String password = "root";
		
		try(Connection c = DriverManager.getConnection(jdbcurl,username,password);
			Statement s = c.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY))
		{
			String selectData = "SELECT StudentID, FirstName, LastName FROM Student";
			ResultSet resultSet = s.executeQuery(selectData);
			
			//move the cursor to the last row
			resultSet.last();
			//retrieve the data from the last row
			String lastID = resultSet.getString("StudentID");
			String fname = resultSet.getString("FirstName");
			String lname = resultSet.getString("LastName");
			System.out.println("Last Student ID : " + lastID + ", Name : " + fname+ " "+lname);
			
			
			//move the cursor to the first row
			resultSet.first();
			//retrieve the data from the first row
			String FirstID = resultSet.getString("StudentID");
			fname = resultSet.getString("FirstName");
			lname = resultSet.getString("LastName");
			System.out.println("First Student ID : " + FirstID + ", Name : " + fname+ " "+lname);
		
		    
			//move the cursor to the absolute row
			resultSet.absolute(3);
			//retrieve the data from the last row
			String absoluteID = resultSet.getString("StudentID");
			fname = resultSet.getString("FirstName");
			lname = resultSet.getString("LastName");
			System.out.println("Absolute Student ID : " + absoluteID + ", Name : " + fname+ " "+lname);
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}

	}

}
