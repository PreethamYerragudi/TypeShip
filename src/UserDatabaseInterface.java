import java.io.File;
import java.util.ArrayList;

/**
 * Team Project CS 180 - Direct Messaging
 * <p>
 * This is the UserDatabase Interface that UserDatabase implements
 * It simply declares methods of the UserDatabase class
 *
 * @author Venkata Chelliboyina, CS 180
 * @version November 1, 2024
 */

public interface UserDatabaseInterface {

    void readUsers(String filename); //fills allUsers arrayList with data from a file, data arranged by one user per
    // line

    String viewUser(String username); //finds the User with given username in the database,
    // returns the toString of that
    // User

    void addUser(User newUser); //adds the given user to the database

    ArrayList<User> getVerifiedOnly(); //creates a new ArrayList filled with only verified users, returns the ArrayList

    User findUser(String username); //returns the user with the given username

    File getFile(); //returns file

    String fileToString(File filename); //converts file to string

    void rewriteFile(); //updates the file

    void readUsers(ArrayList<User> givenUsers); //overloading the readUsers method to take an array list

    void setFile(String filename); //initializes the file name

    ArrayList<User> getAllUsers(); //returns the arayList all users

    boolean removeUser(String username); //removes user with given username from file and array list



}