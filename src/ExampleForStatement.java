package jdbc_connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/*JDBC statements :
 * --------------
 * In JDBC, the statement interface is used to execute SQL statements against 
 * a database. Used to general purpose access to your database.
 * 
 * It is useful when you are using static SQL statements that do not change
 * dynamically.
 * 
 * 
 */

public class ExampleForStatement {

	public static void main(String[] args) {
	
		String jdbcurl = "jdbc:mysql://localhost:3306/anpd3911";
		String username = "root";
		String password = "root";
		
		try {
			Connection c = DriverManager.getConnection(jdbcurl, username, password);
			
			//create a statement object
			
			Statement s = c.createStatement();
			//Creating a new table
			String createTable = "CREATE TABLE users(id INT PRIMARY key, name VARCHAR(255))";
		    s.execute(createTable);
		    System.out.println("Table created successfully");
		    
		    //Insert data into the table
		    String insertData = "Insert into users(id, name) VALUES(1, 'Madhu'),(2, 'Vamsi'),(3, 'Iram')";
		    int rowsAffected = s.executeUpdate(insertData);
		    System.out.println(rowsAffected + " added successfully");
		    
		    //Retrieve data from the table
		    String selectData = "SELECT * FROM users";
		    s.executeQuery(selectData);
		    s.close();
		    c.close();
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
	}

}
