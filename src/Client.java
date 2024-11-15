import javax.swing.*;
import java.io.*;
import java.net.*;
import java.util.ArrayList;


/**
 * CS180-Team Project - Client.java
 * <p>
 * A Client class that connects users to the server so that Users can sign in to their account, send and receive
 * messages, block and friend other users, and search for other users.
 * </p>
 * Purdue University - CS180 - Fall 2024
 *
 * @author Sabine Kanz
 * @author Colleen Li
 * @version 11/14/2024
 */

public class Client implements ClientInterface {
    //options in initial decision for users who are first entering the app
    private static final String[] USER_OPTIONS = {"Log in to Existing User", "Create New User"};
    private static final String[] USER_ACTIONS = {"Search Users", "Add Friend", "Block User",
            "Chat with Users", "See Friend Requests"}; //user actions once they enter the app
    private static final String[] CHAT_OPTIONS = {"Message Existing Chat", "Start New Chat"};
    // User options to either message in an exisitng chat or start a new chat
    private static final String[] MESSAGE_OPTIONS = {"Send", "Delete"}; //user decisions when chatting
    private static String currentUser; // username of the current client

    public static void main(String[] args) {
        //connects to server
        try (Socket socket = new Socket("localhost", 4000)) {
            JOptionPane.showMessageDialog(null, "Connected to server");
            String choice = showUserOptionsDialog();

            BufferedReader bfr = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter pw = new PrintWriter(socket.getOutputStream());
            String username = "";
            String password = "";
            String newUsername = "";
            String newPassword = "";
            // send boolean of whether user already exists.
            // True = user already exists and is logging into an existing user
            pw.println(choice.equals("Log in to Existing User"));
            pw.flush();

            /*EXISTING USER ****/
            if (choice.equals("Log in to Existing User")) {
                username = JOptionPane.showInputDialog(null, "Please enter your username.",
                        "Username", JOptionPane.QUESTION_MESSAGE);
                password = JOptionPane.showInputDialog(null, "Please enter your password.",
                        null, JOptionPane.QUESTION_MESSAGE);

                //sending username and password to server
                pw.println(username);
                pw.println(password);
                pw.flush();
                //receive boolean back from server on whether login was successful
                boolean success = Boolean.parseBoolean(bfr.readLine());
                currentUser = username;
                while (!success) {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    username = JOptionPane.showInputDialog(null, "Please enter your username.",
                            "Username", JOptionPane.QUESTION_MESSAGE);
                    password = JOptionPane.showInputDialog(null, "Please enter your password.",
                            null, JOptionPane.QUESTION_MESSAGE);
                    //sending username and password again
                    pw.println(username);
                    pw.println(password);
                    pw.flush();
                    success = Boolean.parseBoolean(bfr.readLine());
                    currentUser = username;
                }
            }
            /*NEW USER ****/
            if (choice.equals("Create New User")) {
                newUsername = JOptionPane.showInputDialog(null, "Create username: ",
                        "Username Creation", JOptionPane.QUESTION_MESSAGE);
                //sending over username
                pw.println(newUsername);
                pw.flush();

                //receives boolean (success if username is not taken)
                boolean success = Boolean.parseBoolean(bfr.readLine());
                currentUser = newUsername;
                while (!success) {
                    JOptionPane.showMessageDialog(null, "Username already taken",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    newUsername = JOptionPane.showInputDialog(null, "Create username: ",
                            "Username Creation", JOptionPane.QUESTION_MESSAGE);

                    pw.println(newUsername);
                    pw.flush();
                    success = Boolean.parseBoolean(bfr.readLine());
                }
                newPassword = JOptionPane.showInputDialog(null, "Create password: ",
                        "Password Creation", JOptionPane.QUESTION_MESSAGE);
                //sends to server the username and password of new User
                pw.println(newUsername);
                pw.println(newPassword);
                pw.flush();
                currentUser = newUsername;
            }
            //successful login
            JOptionPane.showMessageDialog(null, "Log in Successful!",
                    "Successful login", JOptionPane.INFORMATION_MESSAGE);

            boolean keepGoing = true;
            //returns to main menu until user wants to quit
            do {
                //displaying main options
                String action = showUserActionsDialog();

                /*FRIEND**/
                if (action.equals("Add Friend")) {
                    //add implementation
                    String friendingUser;
                    do {
                        friendingUser = JOptionPane.showInputDialog(null,
                                "Send Friend Request to: ",
                                "Friend Request", JOptionPane.QUESTION_MESSAGE);
                        //sends user to server
                        //server checks if the user exists
                        //makes sure the user is not blocked and not already friend
                        pw.println("friend request");
                        pw.println(friendingUser);
                        pw.println(currentUser);
                        pw.flush();

                        //if success, server sends over "true"
                        //if failure, server sends over [reason for failure]
                        String success = bfr.readLine();
                        //if success, server sets user to friend
                        if (success.equals("true")) {
                            //successful friend request sent
                            JOptionPane.showMessageDialog(null, "Friend request sent to " +
                                    friendingUser, "Friend Request Sent", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            //user not found
                            JOptionPane.showMessageDialog(null, success,
                                    "Error", JOptionPane.ERROR_MESSAGE);
                            //prompts if user wants to return to main
                            int toMainMenu = JOptionPane.showConfirmDialog(null,
                                    "Go to Main Menu?", "Return To Main", JOptionPane.YES_NO_OPTION);
                            if (toMainMenu == JOptionPane.NO_OPTION) {
                                keepGoing = false;
                            }
                        }
                        //prompts if user wants to return to main
                        int toMainMenu = JOptionPane.showConfirmDialog(null, "Go to Main Menu?",
                                "Return To Main", JOptionPane.YES_NO_OPTION);
                        if (toMainMenu == JOptionPane.NO_OPTION) {
                            keepGoing = false;
                        }
                    } while (friendingUser == null || friendingUser.isEmpty());
                }

                /*SEARCH**/
                if (action.equals("Search Users")) {
                    String userSearchingFor;
                    String userInfo;
                    int request;

                    do {
                        userSearchingFor = JOptionPane.showInputDialog(null, "Enter Username: ",
                                "Search for User", JOptionPane.QUESTION_MESSAGE);
                        //sends username being searched to server
                        pw.println("search user");
                        pw.println(userSearchingFor);
                        pw.flush();
                        // server finds username being searched
                        // if username being searched exists, server returns true
                        // if username being searched doesn't exist, server returns false
                        boolean success = Boolean.parseBoolean(bfr.readLine());
                        if (success) {
                            //info of user being searched (sent from server)
                            userInfo = bfr.readLine();

                            /*
                             *
                             * HOW WILL THE USERINFO BE SENT FROM THE SERVER
                             *
                             * */

                            JOptionPane.showMessageDialog(null, "User Information: " + userInfo,
                                    "User Information", JOptionPane.INFORMATION_MESSAGE);

                            //if user is not already a friend
                            if (!userInfo.equals("friend")) {
                                //friend the user that was searched for?
                                request = JOptionPane.showConfirmDialog(null,
                                        "Send Friend Request to: " + userInfo + "?",
                                        "Friend Request", JOptionPane.YES_NO_OPTION);

                                if (request == JOptionPane.YES_OPTION) {
                                    //sends user being friended to server
                                    pw.println("friend request");
                                    pw.println(userSearchingFor);
                                    pw.flush();
                                    JOptionPane.showMessageDialog(null,
                                            "Friend request sent to " + userSearchingFor,
                                            "Friend Request Sent", JOptionPane.INFORMATION_MESSAGE);
                                    //prompts if user wants to return to main
                                    int toMainMenu = JOptionPane.showConfirmDialog(null,
                                            "Go to Main Menu?", "Return To Main",
                                            JOptionPane.YES_NO_OPTION);
                                    if (toMainMenu == JOptionPane.NO_OPTION) {
                                        keepGoing = false;
                                    }
                                } else {
                                    //user does not want to send friend request
                                    //prompts if user wants to return to main
                                    int toMainMenu = JOptionPane.showConfirmDialog(null,
                                            "Go to Main Menu?", "Return To Main",
                                            JOptionPane.YES_NO_OPTION);
                                    if (toMainMenu == JOptionPane.NO_OPTION) {
                                        keepGoing = false;
                                    }
                                }
                            }

                        } else {
                            //user being searched for is not found
                            JOptionPane.showMessageDialog(null, "User Not Found",
                                    "Error", JOptionPane.ERROR_MESSAGE);
                            //prompts if user wants to return to main
                            int toMainMenu = JOptionPane.showConfirmDialog(null,
                                    "Go to Main Menu?", "Return To Main", JOptionPane.YES_NO_OPTION);
                            if (toMainMenu == JOptionPane.NO_OPTION) {
                                keepGoing = false;
                            }
                        }
                    } while (userSearchingFor == null || userSearchingFor.isEmpty());
                }

                /*BLOCK**/
                if (action.equals("Block User")) {
                    String toBlock = JOptionPane.showInputDialog(null,
                            "Please input username of the User you wish to block", "Block User",
                            JOptionPane.QUESTION_MESSAGE);
                    //sends username of person to be blocked to server
                    pw.println("current user");
                    pw.println(currentUser);
                    pw.println("blocking user");
                    pw.println(toBlock);
                    pw.flush();
                    String blocked = bfr.readLine();
                    //maybe have blocked start with true or false. If true, line ends. If false, there's a dash
                    //and then reasoning for why it failed.
                    //Example: false - User does not exist
                    boolean cont = true;
                    while (blocked.length() > 4 && cont) {
                        String reason = blocked.substring(8);
                        JOptionPane.showMessageDialog(null,
                                "Failed to blocked user for following reason: " + reason, "Error",
                                JOptionPane.ERROR_MESSAGE);
                        int go = JOptionPane.showConfirmDialog(null,
                                "Do you wish to go back to checking for a blocked user?", "Continue?",
                                JOptionPane.YES_NO_OPTION);
                        if (go == JOptionPane.YES_OPTION) {
                            toBlock = JOptionPane.showInputDialog(null,
                                    "Please input username of the User you wish to block", "Block User",
                                    JOptionPane.QUESTION_MESSAGE);
                            pw.println("current user");
                            pw.println(currentUser);
                            pw.println("block user");
                            pw.println(toBlock);
                            pw.flush();
                            blocked = bfr.readLine();
                        } else {
                            cont = false;
                        }
                    }
                    //if successfully blocked the user
                    if (blocked.length() == 4) {
                        JOptionPane.showMessageDialog(null, "Successfully blocked user!",
                                "Blocking Success", JOptionPane.PLAIN_MESSAGE);
                    }
                    //prompts if user wants to return to main
                    int toMainMenu = JOptionPane.showConfirmDialog(null, "Go to Main Menu?",
                            "Return To Main", JOptionPane.YES_NO_OPTION);
                    if (toMainMenu == JOptionPane.NO_OPTION) {
                        keepGoing = false;
                    }
                }

                /*CHAT**/
                if (action.equals("Chat with Users")) {
                    //prompts if user wants to open existing chat
                    //or start new chat
                    String chatOptions = showChatOptionsDialog();

                    /*STARTING NEW CHAT**/
                    String success = "true"; // default is true for people who want to message existing ppl
                    if (chatOptions.equals("Start New Chat")) {
                        String otherUser = JOptionPane.showInputDialog(null,
                                "Please input the name of the user you wish to message with.",
                                "New DM Creation", JOptionPane.INFORMATION_MESSAGE);
                        //sending username of current user and username of who they want to chat with
                        pw.println("start new chat");
                        pw.println("user");
                        pw.println(currentUser);
                        pw.println("chatting with");
                        pw.println(otherUser);
                        pw.flush();

                        success = bfr.readLine();
                        //server will return a boolean and reasoning if needed. For example, if the DM file was made,
                        //success will return true. If it wasn't successful, the server will return:
                        //false - reasoning here
                        boolean reattempt = true;
                        while (success.length() > 4 && reattempt) {
                            String reasoning = success.substring(success.indexOf("-") + 2);
                            JOptionPane.showMessageDialog(null,
                                    "Error! Unable to complete message request due to: " + reasoning,
                                    "Error!", JOptionPane.ERROR_MESSAGE);
                            int cont = JOptionPane.showConfirmDialog(null,
                                    "Would you like to try again?", "Continue?",
                                    JOptionPane.YES_NO_OPTION);
                            if (cont == JOptionPane.NO_OPTION) {
                                reattempt = false;
                            } else {
                                otherUser = JOptionPane.showInputDialog(null,
                                        "Please input the name of the user you wish to message with.",
                                        "New DM Creation", JOptionPane.INFORMATION_MESSAGE);
                                pw.println("start new chat");
                                pw.println("user");
                                pw.println(currentUser);
                                pw.println("chatting with");
                                pw.println(otherUser);
                                pw.flush();
                                success = bfr.readLine();
                            }
                        }
                        //skips if they gave up trying to DM new user
                        //however, if there was a success, then do if statement
                        if (success.length() == 4) {
                            JOptionPane.showMessageDialog(null, "DM successfully initiated!",
                                    "Success!", JOptionPane.INFORMATION_MESSAGE);
                        }

                    }

                    /*MESSAGE EXISTING CHAT **/
                    if (success.length() == 4) {
                        ArrayList<String> existingUsers = new ArrayList<>();
                        int total = 0;
                        String[] messageUserChoices;
                        //write who we are
                        pw.println("message existing user");
                        pw.println(currentUser);
                        pw.flush();

                        //adds users that current user already has open chats with
                        String nextLine = bfr.readLine();
                        while (!nextLine.equals("END")) {
                            existingUsers.add(nextLine);
                            total++;
                            nextLine = bfr.readLine();
                        }

                        messageUserChoices = new String[total];
                        //changes ArrayList to an array
                        for (int i = 0; i < total; i++) {
                            messageUserChoices[i] = existingUsers.get(i);
                        }

                        //displays all users that current user
                        //has an existing chat with
                        String userToChat;
                        do {
                            userToChat = (String) JOptionPane.showInputDialog(null,
                                    "Who would you like to chat with?", "Open Chat",
                                    JOptionPane.QUESTION_MESSAGE, null, messageUserChoices, messageUserChoices[0]);
                        } while (userToChat == null);

                        //sends user to chat with to server
                        pw.println("current user");
                        pw.println(currentUser);
                        pw.println("chat with");
                        pw.println(userToChat);
                        pw.flush();

                        String txtOfChat = bfr.readLine();

                        /*
                         *
                         * NEXT PHASE: displays chat into JFrame
                         *
                         * */

                        //send message
                        String msg;
                        do {
                            msg = JOptionPane.showInputDialog(null, "Message: ",
                                    "Sending Message...", JOptionPane.PLAIN_MESSAGE);
                        } while (msg == null);

                        String messageAction = messageOptionsDialog();
                        if (messageAction.equals("Send")) {
                            //tells server that the user wants to send the msg
                            //resending all information
                            pw.println("current user");
                            pw.println(currentUser);
                            pw.println("chat with");
                            pw.println(userToChat);
                            pw.println("send");
                            pw.println(msg);
                            pw.flush();
                        }
                        //if user wants to delete the message
                        if (messageAction.equals("Delete")) {
                            //tells server that the user wants to delete the msg
                            pw.println("current user");
                            pw.println(currentUser);
                            pw.println("chat with");
                            pw.println(userToChat);
                            pw.println("delete");
                            pw.println(msg);
                            pw.flush();
                        }

                        /*
                         *
                         * NEXT PHASE: displays chat into JFrame with new msg
                         *
                         * */
                    }

                    //prompts if user wants to return to main
                    int toMainMenu = JOptionPane.showConfirmDialog(null, "Go to Main Menu?",
                            "Return To Main", JOptionPane.YES_NO_OPTION);
                    if (toMainMenu == JOptionPane.NO_OPTION) {
                        keepGoing = false;
                    }
                }

                /*SEE FRIEND REQUEST**/
                if (action.equals("See Friend Requests")) {
                    //sends to the server that currentUser wants to look at friend requests
                    pw.println("see friend requests");
                    pw.flush();
                    //ArrayList of friend requests
                    ArrayList<String> requests = new ArrayList<>();
                    int total = 0;

                    String nextLine = bfr.readLine();
                    while (!nextLine.equals("END")) {
                        requests.add(nextLine);
                        total++;
                        nextLine = bfr.readLine();
                    }

                    //displays all friend requests
                    String[] requestArray = new String[total];
                    String friendChoices;
                    do {
                        friendChoices = (String) JOptionPane.showInputDialog(null,
                                "Send or Delete?", "Message Options", JOptionPane.QUESTION_MESSAGE,
                                null, requestArray, requestArray[0]);
                    } while (friendChoices == null || friendChoices.isEmpty());

                    //sends the user whose friend request was accepted to the server
                    pw.println("friend request accepted");
                    pw.println(friendChoices);
                    pw.flush();

                }

            } while (keepGoing);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Host or port do not exist!", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }

    }

    /**
     * displays an input dialog asking the user to either log in to an existing user or create a new user
     * if they do not choose either option, an error message is displayed and the dialog is called again
     *
     * @return {@code String} selection of the user
     * @author Sabine Kanz
     */
    public static String showUserOptionsDialog() {
        String selection;
        do {
            selection = (String) JOptionPane.showInputDialog(null,
                    "Which action would you like to take?", "Initialize User",
                    JOptionPane.QUESTION_MESSAGE, null, USER_OPTIONS, USER_OPTIONS[1]);
            if (selection == null || selection.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select an option.",
                        "Error in selection", JOptionPane.ERROR_MESSAGE);
            }
        } while (selection == null || selection.isEmpty());

        return selection;
    }

    /**
     * Displays an input dialog asking the user to choose which action they wish to take - searching, blocking a user,
     * friending a user, or chatting with a user.
     *
     * @return {@code String} selection of user
     * @author Sabine Kanz
     */
    public static String showUserActionsDialog() {
        String action;
        do {
            action = (String) JOptionPane.showInputDialog(null,
                    "Which action would you like to take?", "User Actions",
                    JOptionPane.QUESTION_MESSAGE, null, USER_ACTIONS, USER_ACTIONS[0]);
        } while (action == null);

        return action;
    }

    /**
     * Displays option to chat with new user or existing user
     *
     * @return selection of whom to chat with
     * @author Colleen Li
     */
    public static String showChatOptionsDialog() {
        String selection;
        do {
            selection = (String) JOptionPane.showInputDialog(null,
                    "Who would you like to chat with?", "Chat Options", JOptionPane.QUESTION_MESSAGE,
                    null, CHAT_OPTIONS, CHAT_OPTIONS[0]);
        } while (selection == null || selection.isEmpty());

        return selection;
    }

    /**
     * Displays option to send or delete a message
     *
     * @return send or delete
     * @author Colleen Li
     */
    public static String messageOptionsDialog() {
        String selection;
        do {
            selection = (String) JOptionPane.showInputDialog(null, "Send or Delete?",
                    "Message Options", JOptionPane.QUESTION_MESSAGE, null, MESSAGE_OPTIONS,
                    MESSAGE_OPTIONS[0]);
        } while (selection == null || selection.isEmpty());

        return selection;
    }

}
