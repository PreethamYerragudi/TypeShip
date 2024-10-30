import java.util.ArrayList;

/**
 * UserInterface.java
 * <p>
 * A User interface that defines what a User class needs to contain
 * <p>
 * Purdue University - CS180 - Fall 2024
 *
 * @author Sabine Kanz
 * @version 10/30/2024
 */

public interface UserInterface {

    public String toString();

    public String getUsername();

    public String getPassword();

    public void setPassword(String password);

    public void setUsername(String username);

    public boolean addFriend(User f, boolean repeat);

    public boolean removeFriend(User f);

    public ArrayList<Users> getFriendsList();

    public ArrayList<Users> getBlockedList();

    public boolean addBlockedUser(User u);

    public boolean removeBlockedUser(User u);

    public boolean sendMessage(String message, User toUser);

    public boolean deleteMessage(String message, User toUser);

    public ArrayList getPeopleDMing();

    public ArrayList getDMFileNames();

    public void addPeople DMing(User u);

    public boolean getVerified();

    public void setVerified(boolean verified);

    public boolean getMessageRestriction();

    public void setMessageRestriction(String message);

    public boolean equals(User u);
}