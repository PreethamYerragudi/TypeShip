import java.util.ArrayList;

/**
 * Team Project CS 180 - Direct Messaging
 *
 * This is the UserDatabase Interface that UserDatabase implements
 * It simply declares methods of the UserDatabase class
 *
 * @author Venkata Chelliboyina, CS 180
 *
 * @version November 1, 2024
 *
 */

public interface UserDatabaseInterface {

    public void readUsers(String filename); //fills allUsers arrayList with data from a file, data arranged by one user per line

    public String viewUser(String username); //finds the User with given username in the database, returns the toString of that User

    public void addUser(User newUser); //adds the given user to the database

    public ArrayList<User> getVerifiedOnly(); //creates a new ArrayList filled with only verified users, returns the ArrayList

    public User findUser(String username); //returns the user with the given username

}
