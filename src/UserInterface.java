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

    public String toString(); // returns String version

    public String getUsername(); // returns username

    public String getPassword(); // returns password

    public void setPassword(String password); // set password

    public void setUsername(String username); // set username

    public boolean addFriend(User f, boolean repeat); // add User f to friend list

    public boolean removeFriend(User f); // remove User f from friend list

    public ArrayList<User> getFriends(); // returns friend list

    public ArrayList<User> getBlocked(); // returns blocked Users list

    public boolean addBlockedUser(User u); // added User u to blocked users list

    public boolean removeBlockedUser(User u); // removes User u from blocked users list

    public boolean sendMessage(Message message); // sends a message object to another user

    public boolean deleteMessage(Message message); // deletes a sent message object

    public ArrayList<User> getPeopleDMing(); // returns arrayList of people who the current user is DMing

    public ArrayList<File> getDMFiles();

    public boolean addPeopleDMing(User u, String filename, boolean repeat);

    public boolean getVerified();

    public void setVerified(boolean verified);

    public boolean getMessageRestriction();

    public void setMessageRestriction(boolean messageRestriction);

    public boolean equals(User u);
}