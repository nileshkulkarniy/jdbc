package jdbc_connection;

import java.util.List;

/* Data Access Object(DAO) :
 * 
 * Provide an abstract interface to some type of database or persistance mechanism.
 * 
 * Contains CRUD operations for the data
 */
public interface UserDAO {
	
	void addUser(User user);
	User getUserById(int id);
	List<User> getAllUsers();
	void updateUser(User user);
	void deleteUser(int id);

}
