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

    public String toString();

    public String getUsername();

    public String getPassword();

    public void setPassword(String password);

    public void setUsername(String username);

    public boolean addFriend(User f, boolean repeat);

    public boolean removeFriend(User f);

    public ArrayList<User> getFriends();

    public ArrayList<User> getBlocked();

    public boolean addBlockedUser(User u);

    public boolean removeBlockedUser(User u);

    public boolean sendMessage(String message, User toUser);

    public boolean deleteMessage(String message, User toUser);

    public ArrayList<User> getPeopleDMing();

    public ArrayList<File> getDMFiles();

    public boolean addPeopleDMing(User u, String filename, boolean repeat);

    public boolean getVerified();

    public void setVerified(boolean verified);

    public boolean getMessageRestriction();

    public void setMessageRestriction(boolean messageRestriction);

    public boolean equals(User u);
}