package jdbc_connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ExampleForDDL {

	public static void main(String[] args) {
		
		String jdbcurl = "jdbc:mysql://localhost:3306/anpd3911";
		String username = "root";
		String password = "root";
		
		try(Connection c = DriverManager.getConnection(jdbcurl, username, password);
			Statement s = c.createStatement())
		{
			String createTable = "CREATE TABLE user(id INT primary key, name VARCHAR(255))";
			s.execute(createTable);
			System.out.println("Table created successfully!");
			
			String alterTable = "ALTER TABLE user ADD COLUMN email varchar(255)";
			s.execute(alterTable);
			System.out.println("Table altered!");
			
			/*String dropTable = "DROP TABLE user";
			s.execute(dropTable);
			System.out.println("Table dropped successfully");*/
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}

	}

}
