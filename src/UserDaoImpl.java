package jdbc_connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UserDaoImpl implements UserDAO {
	
	String jdbcurl = "jdbc:mysql://localhost:3306/anpd3911";
	String username = "root";
	String password = "root";
	
	private static final String INSERT_USER_SQL = "INSERT INTO user(name, email, id) VALUE(?,?,?)";
    private static final String SELECT_USER_BY_ID_SQL = "SELECT * FROM user WHERE id = ?";
    private static final String SELECT_ALL_USERS_SQL = "SELECT * FROM user";
    private static final String UPDATE_USER_SQL = "UPDATE user SET name = ?, email = ? WHERE id = ?";
    private static final String DELETE_USER_SQL = "DELETE FROM user WHERE id = ? ";
    
    public void addUser(User user)
    {
    	try(Connection c = DriverManager.getConnection(jdbcurl, username, password);
    		PreparedStatement ps = c.prepareStatement(INSERT_USER_SQL))
    	{
    		ps.setString(1, user.getName());
    	    ps.setString(2, user.getEmail());
    	    ps.setInt(3, user.getId());
    	    ps.executeUpdate();
    	    System.out.println("User added successfully");
    	}
    	catch(SQLException e)
    	{
    		e.printStackTrace();
    	}
    }
    
    public User getUserById(int id)
    {
    	User user = null;
    	    try(Connection c = DriverManager.getConnection(jdbcurl, username, password);
        		PreparedStatement ps = c.prepareStatement(SELECT_USER_BY_ID_SQL))
        	{
        		ps.setInt(1, id);
        		ResultSet resultSet = ps.executeQuery();
        		if(resultSet.next())
        		{
        			user = new User();
        			user.setId(resultSet.getInt("id"));
        			user.setName(resultSet.getString("name"));
        			user.setEmail(resultSet.getString("email"));
        		}
        	}
        	catch(SQLException e)
        	{
        		e.printStackTrace();
        	}
    	    return user;
    }
    
    public List<User> getAllUsers()
    {
    	List<User> users = new ArrayList<>();
    	
    	try(Connection c = DriverManager.getConnection(jdbcurl, username, password);
    			Statement s = c.createStatement())
    	{
    		ResultSet resultSet = s.executeQuery(SELECT_ALL_USERS_SQL);
    		while(resultSet.next())
    		{
    			User user = new User();
    			user.setId(resultSet.getInt("id"));
    			user.setName(resultSet.getString("name"));
    			user.setEmail(resultSet.getString("email"));
    			users.add(user);
    		}
    	}
    	catch(SQLException e)
    	{
    		e.printStackTrace();
    	}
    	return users;
    }
    
    
    public void updateUser(User user)
    {
    	 try(Connection c = DriverManager.getConnection(jdbcurl, username, password);
         		PreparedStatement ps = c.prepareStatement(UPDATE_USER_SQL))
         	{
    		 ps.setString(1, user.getName());
     	     ps.setString(2, user.getEmail());
     	     ps.setInt(3, user.getId());
     	     ps.executeUpdate();
     	     System.out.println("User updated successfully");
            }
         	catch(SQLException e)
         	{
         		e.printStackTrace();
         	}
    }
    
    public void deleteUser(int id)
    {
    	try(Connection c = DriverManager.getConnection(jdbcurl, username, password);
         		PreparedStatement ps = c.prepareStatement(DELETE_USER_SQL))
         	{
    	      ps.setInt(1, id);
     	      ps.executeUpdate();
         	}
         	catch(SQLException e)
         	{
         		e.printStackTrace();
         	}
    }
    
    public static void main(String[] args)
    {
    	User user = new User();
    	user.setId(13);
    	user.setName("Sahana");
    	user.setEmail("sahana@gmail.com");
    	//new UserDaoImpl().addUser(user);
    	new UserDaoImpl().deleteUser(1);
    	
    	user.setEmail("Updated@email.com");
    	new UserDaoImpl().updateUser(user);
    	
    }
}
