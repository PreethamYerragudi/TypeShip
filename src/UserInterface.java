import java.util.ArrayList;
import java.io.*;

/**
 * UserInterface.java
 * <p>
 * A User interface that defines what a User class needs to contain
 * <p>
 * Purdue University - CS180 - Fall 2024
 *
 * @author Sabine Kanz
 * @version 10/31/2024
 */

public interface UserInterface {

    String toString(); // returns String version

    String getUsername(); // returns username

    String getPassword(); // returns password

    void setPassword(String password); // set password

    void setUsername(String username); // set username

    boolean addFriend(User f, boolean repeat); // add User f to friend list

    boolean removeFriend(User f); // remove User f from friend list

    ArrayList<User> getFriends(); // returns friend list

    ArrayList<User> getBlocked(); // returns blocked Users list

    boolean addBlockedUser(User u); // added User u to blocked users list

    boolean removeBlockedUser(User u); // removes User u from blocked users list

    boolean senDmessage(Message message); // sends a message object to another user

    boolean deleteMessage(Message message); // deletes a sent message object

    ArrayList<User> getPeopleDming(); // returns arrayList of people who the current user is Dming

    ArrayList<File> getDmFiles();

    boolean addPeopleDming(User u, String filename, boolean repeat);

    boolean getVerified();

    void setVerified(boolean verified);

    boolean getMessageRestriction();

    void setMessageRestriction(boolean messageRestriction);

    boolean equals(User u);
}