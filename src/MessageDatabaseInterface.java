import java.io.*;

/**
 * MessageDatabaseInterface.java
 * Interface that provides what the MessageDatabase should do
 *
 * @author Colleen Li
 * @version October 30, 2024
 */

interface MessageDatabaseInterface {
    //reads file of Users
    //returns true if read successfully, false if not
    boolean readAllUsers();

    //reads file of txt files corresponds to chats
    //returns true if read successfully, false if not
    boolean readFilesPerUserChat();

    //adds message to each chat (txt files) if user is classified as user
    //skips blocked users
    //returns true if sent, false if not
    boolean sendToUsersOnly(String message);

    //adds message to each chat (txt files) if user is friend
    //friends shouldn't be blocked
    //returns true if sent, false if not
    boolean sendToFriendsOnly(String message);

    //adds message to each chat (txt files)- friends and users
    //skips blocked users
    //returns true if sent, false if not
    boolean sendToAll(String message);

    //finds if there is a chat with the User user
    //returns txt file of the chat with the user if found
    String findChat(User username);

    //creates a new chat with the user
    //returns true if chat is successfully created, false if not
    boolean createChat(User username);

    //deletes chat with the user
    //returns true if chat is successfully deleted, false if not
    boolean deleteChat(User username);

    //writes chat (all messages) with specified User into outputOfChat txt file
    //returns true if writing chat into txt file was successful, false if not
    boolean readChat(User username);
}