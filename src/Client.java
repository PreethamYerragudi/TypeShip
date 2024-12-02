import javax.swing.*;
import java.io.*;
import java.net.*;
import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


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
    private static final String[] USER_OPTIONS = {"Log in to Existing User", "Create New User"};
    private static final String[] USER_ACTIONS = {"Search Users", "Add Friend", "Block User",
            "Chat with Users", "See Friend Requests", "See Friends", "See Blocked Users"};
    private static final String[] CHAT_OPTIONS = {"Message Existing Chat", "Start New Chat"};
    private static final String[] MESSAGE_OPTIONS = {"Send", "Delete"};
    private static String currentUser;
    static JButton delete; // a button to signal that the user wishes to delete the message
    static JButton send; // a button to signal that the user wishes to send a message
    static JTextField messageText; // a text field where the user enters text for a message

    public static void main(String[] args) {
        //connects to server
        try (Socket socket = new Socket("localhost", 4000)) {
            JOptionPane.showMessageDialog(null, "Connected to server");
            String choice = showUserOptionsDialog();

            BufferedReader bfr = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter pw = new PrintWriter(socket.getOutputStream());
            String username = "";
            String password = "";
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
                    JOptionPane.showMessageDialog(null,
                            "Invalid Username or Password!", "Error",
                            JOptionPane.ERROR_MESSAGE);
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
                username = JOptionPane.showInputDialog(null, "Create username: ",
                        "Username Creation", JOptionPane.QUESTION_MESSAGE);
                //sending over username
                pw.println(username);
                pw.flush();

                //receives boolean (success if username is not taken)
                boolean success = Boolean.parseBoolean(bfr.readLine());
                currentUser = username;
                while (!success) {
                    JOptionPane.showMessageDialog(null, "Username already taken",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    username = JOptionPane.showInputDialog(null, "Create username: ",
                            "Username Creation", JOptionPane.QUESTION_MESSAGE);

                    pw.println(username);
                    pw.flush();
                    success = Boolean.parseBoolean(bfr.readLine());
                }
                newPassword = JOptionPane.showInputDialog(null, "Create password: ",
                        "Password Creation", JOptionPane.QUESTION_MESSAGE);
                //sends to server the username and password of new User
                pw.println(username);
                pw.println(newPassword);
                pw.flush();
                currentUser = username;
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
                            JOptionPane.showMessageDialog(null,
                                    "Friend request sent to " + friendingUser,
                                    "Friend Request Sent", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            //user not found
                            JOptionPane.showMessageDialog(null, success,
                                    "Error", JOptionPane.ERROR_MESSAGE);
                            //prompts if user wants to return to main
//                            int toMainMenu = JOptionPane.showConfirmDialog(null, "Go to Main Menu?",
//                                    "Return To Main", JOptionPane.YES_NO_OPTION);
//                            if (toMainMenu == JOptionPane.NO_OPTION) {
//                                keepGoing = false;
//                            }
                        }
                        //prompts if user wants to return to main
//                        int toMainMenu = JOptionPane.showConfirmDialog(null, "Go to Main Menu?",
//                        "Return To Main", JOptionPane.YES_NO_OPTION);
//                        if (toMainMenu == JOptionPane.NO_OPTION) {
//                            keepGoing = false;
//                        }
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
                            JOptionPane.showMessageDialog(null, "User Information: " + userInfo,
                                    "User Information", JOptionPane.INFORMATION_MESSAGE);

//                            //if user is not already a friend
//                            if (!userInfo.equals("friend")) {
//                                //friend the user that was searched for?
//                                request = JOptionPane.showConfirmDialog(null,
//                                        "Send Friend Request to: " + userInfo + "?",
//                                        "Friend Request", JOptionPane.YES_NO_OPTION);
//
//                                if (request == JOptionPane.YES_OPTION) {
//                                    //sends user being friended to server
//                                    pw.println("friend request");
//                                    pw.println(userSearchingFor);
//                                    pw.flush();
//                                    JOptionPane.showMessageDialog(null, "Friend request sent to " + userSearchingFor,
//                                            "Friend Request Sent", JOptionPane.INFORMATION_MESSAGE);
//                                    //prompts if user wants to return to main
////                                    int toMainMenu = JOptionPane.showConfirmDialog(null, "Go to Main Menu?",
////                                            "Return To Main", JOptionPane.YES_NO_OPTION);
////                                    if (toMainMenu == JOptionPane.NO_OPTION) {
////                                        keepGoing = false;
////                                    }
//                                }
//                            }

                        } else {
                            //user being searched for is not found
                            JOptionPane.showMessageDialog(null, "User Not Found",
                                    "Error", JOptionPane.ERROR_MESSAGE);
//                            //prompts if user wants to return to main
//                            int toMainMenu = JOptionPane.showConfirmDialog(null, "Go to Main Menu?",
//                            "Return To Main", JOptionPane.YES_NO_OPTION);
//                            if (toMainMenu == JOptionPane.NO_OPTION) {
//                                keepGoing = false;
//                            }
                        }
                    } while (userSearchingFor == null || userSearchingFor.isEmpty());
                }

                /*BLOCK**/
                if (action.equals("Block User")) {
                    String toBlock = JOptionPane.showInputDialog(null,
                            "Please input username of the User you wish to block", "Block User",
                            JOptionPane.QUESTION_MESSAGE);
                    //sends username of person to be blocked to server
                    pw.println("blocking user");
                    pw.println(toBlock);
                    pw.println(currentUser);
                    pw.flush();
                    String blocked = bfr.readLine();
                    //maybe have blocked start with true or false. If true, line ends. If false, there's a dash
                    //and then reasoning for why it failed.
                    //Example: false - User does not exist
                    boolean cont = true;
                    while (blocked.length() > 4 && cont) {
                        String reason = blocked.substring(7);
                        JOptionPane.showMessageDialog(null,
                                reason, "Error",
                                JOptionPane.ERROR_MESSAGE);
                        int go = JOptionPane.showConfirmDialog(null,
                                "Do you wish to go back to checking for a blocked user?", "Continue?",
                                JOptionPane.YES_NO_OPTION);
                        if (go == JOptionPane.YES_OPTION) {
                            toBlock = JOptionPane.showInputDialog(null,
                                    "Please input username of the User you wish to block", "Block User",
                                    JOptionPane.QUESTION_MESSAGE);
                            pw.println("blocking user");
                            pw.println(toBlock);
                            pw.println(currentUser);
                            pw.flush();
                            blocked = bfr.readLine();
                        } else {
                            cont = false;
                        }
                    }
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


                    /*JPANEL CREATION FOR MESSAGING*/
//                    JFrame msgFrame = new JFrame();
//
//                    msgFrame.setTitle("Messaging");
//
//                    Container holder = msgFrame.getContentPane();
//                    holder.setLayout(new BorderLayout());
////                    JPanel msgPanel = new JPanel();
//
//                    msgFrame.setSize(617, 1107);
//                    msgFrame.setLocationRelativeTo(null);
//                    msgFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
//                    msgFrame.setVisible(true);
//
//
//                    JPanel footer = new JPanel();
//
//                    messageText = new JTextField("");
//                    footer.add(messageText);
//
//                    delete = new JButton("Delete");
//                    delete.setBackground(Color.decode("#D1AD82"));
//                    delete.setBorder(null);
//                    footer.add(delete);
//
//                    send = new JButton("Send");
//                    send.setBackground(Color.decode("#D1AD82"));
//                    send.setBorder(null);
//                    footer.add(send);
//
//                    holder.add(footer, BorderLayout.SOUTH);
//
//                    delete.addActionListener(new ActionListener() {
//                        public void actionPerformed(ActionEvent e) {
//                            String message = messageText.getText();
//                            pw.println("delete");
//                            pw.flush();
//                            pw.println(message);
//                            pw.flush();
//                            messageText.setText("");
//                        }
//                    });
//
//                    send.addActionListener(new ActionListener() {
//                        public void actionPerformed(ActionEvent e) {
//                            String message = messageText.getText();
//                            pw.println("send");
//                            pw.flush();
//                            pw.println(message);
//                            pw.flush();
//                            messageText.setText("");
//                        }
//                    });

                    //prompts if user wants to open existing chat
                    //or start new chat
                    String chatOptions = showChatOptionsDialog();
                    pw.println("chat with users");
                    pw.flush();
                    /*STARTING NEW CHAT**/
                    String success = "true"; // default is true for people who want to message existing ppl
                    if (chatOptions.equals("Start New Chat")) {
                        pw.println("start new chat");
                        pw.flush();
                        String otherUser = JOptionPane.showInputDialog(null,
                                "Please input the name of the user you wish to message with.",
                                "New DM Creation", JOptionPane.INFORMATION_MESSAGE);
                        //sending username of current user and username of who they want to chat with
                        pw.println(currentUser);
                        pw.println(otherUser);
                        pw.flush();

                        success = bfr.readLine();
                        //server will return a boolean and reasoning if needed. For example, if the DM file was made,
                        //success will return true. If it wasn't successful, the server will return:
                        //false - reasoning here

                        while (success.length() > 4) {
                            String reasoning = success.substring(success.indexOf("-") + 2);
                            JOptionPane.showMessageDialog(null,
                                    "Error! Unable to complete message request due to: " + reasoning,
                                    "Error!", JOptionPane.ERROR_MESSAGE);
                            otherUser = JOptionPane.showInputDialog(null,
                                    "Please input the name of the user you wish to message with.",
                                    "New DM Creation", JOptionPane.INFORMATION_MESSAGE);
                            pw.println(currentUser);
                            pw.println(otherUser);
                            pw.flush();
                            success = bfr.readLine();

                        }
                        //skips if they gave up trying to DM new user
                        if (success.length() == 4) { //so if they kept reattempting
                            // to message with this user & succeeded
                            JOptionPane.showMessageDialog(null, "DM successfully initiated!",
                                    "Success!", JOptionPane.INFORMATION_MESSAGE);
                        }

                    }

                    /*MESSAGE EXISTING CHAT **/
                    if (chatOptions.equals("Message Existing Chat")) {
                        pw.println("message existing user");
                        pw.flush();
                        ArrayList<String> existingUsers = new ArrayList<>();
                        int total = 0;
                        String[] messageUserChoices;
                        //write who we are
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
                            pw.println("send");
                            pw.flush();
                            pw.println(msg);
                            pw.flush();
                        }
                        //if user wants to delete the message
                        if (messageAction.equals("Delete")) {
                            //tells server that the user wants to delete the msg
                            pw.println("delete");
                            pw.flush();
                            pw.println(msg);
                            pw.flush();
                        }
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
                    pw.println(username);
                    pw.flush();
                    //ArrayList of friend requests
                    ArrayList<String> requests = new ArrayList<>();

                    String nextLine = bfr.readLine();
                    while (!nextLine.equals("END")) {
                        requests.add(nextLine);
                        nextLine = bfr.readLine();
                    }
                    //displays all friend requests
                    if (!requests.isEmpty()) {
                        String[] requestArray = requests.toArray(new String[requests.size()]);
                        String friendChoices;
                        do {
                            friendChoices = (String) JOptionPane.showInputDialog(null,
                                    "Accept Friend Request",
                                    "Message Options", JOptionPane.QUESTION_MESSAGE, null, requestArray,
                                    requestArray[0]);
                        } while (friendChoices == null || friendChoices.isEmpty());

                        //sends the user whose friend request was accepted to the server
                        pw.println("friend request accepted");
                        pw.flush();
                        pw.println(friendChoices);
                        pw.flush();
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "No Friend Requests", "Information", JOptionPane.INFORMATION_MESSAGE);
                        pw.println("empty");
                    }

                }

                if (action.equals("See Friends")) {
                    //sends to the server that currentUser wants to look at friend requests
                    pw.println("see friends");
                    pw.flush();
                    pw.println(username);
                    pw.flush();
                    //ArrayList of friend requests
                    ArrayList<String> requests = new ArrayList<>();
                    String nextLine = bfr.readLine();
                    while (!nextLine.equals("END")) {
                        requests.add(nextLine);
                        nextLine = bfr.readLine();
                    }
                    //displays all friend requests
                    if (!requests.isEmpty()) {
                        String[] requestArray = requests.toArray(new String[requests.size()]);
                        String friendChoices;

                        JOptionPane.showMessageDialog(null, requestArray,
                                "Message Options", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "No Friends", "Information", JOptionPane.INFORMATION_MESSAGE);
                    }

                }

                if (action.equals("See Blocked Users")) {
                    //sends to the server that currentUser wants to look at friend requests
                    pw.println("see blocked");
                    pw.flush();
                    pw.println(username);
                    pw.flush();
                    //ArrayList of friend requests
                    ArrayList<String> blocked = new ArrayList<>();

                    String nextLine = bfr.readLine();
                    while (!nextLine.equals("END")) {
                        blocked.add(nextLine);
                        nextLine = bfr.readLine();
                    }
                    //displays all friend requests
                    if (!blocked.isEmpty()) {
                        String[] requestArray = blocked.toArray(new String[blocked.size()]);
                        String friendChoices;

                        JOptionPane.showMessageDialog(null, requestArray,
                                "Message Options", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "No Blocked Users", "Information", JOptionPane.INFORMATION_MESSAGE);
                    }

                }

            } while (keepGoing);

        } catch (Exception e) {
            e.printStackTrace();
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
     */
    public static String showChatOptionsDialog() {
        String selection;
        do {
            selection = (String) JOptionPane.showInputDialog(null,
                    "Who would you like to chat with?",
                    "Chat Options", JOptionPane.QUESTION_MESSAGE, null, CHAT_OPTIONS, CHAT_OPTIONS[0]);
        } while (selection == null || selection.isEmpty());

        return selection;
    }

    /**
     * Displays option to send or delete a message
     *
     * @return send or delete
     */
    public static String messageOptionsDialog() {
        String selection;
        do {
            selection = (String) JOptionPane.showInputDialog(null, "Send or Delete?",
                    "Message Options", JOptionPane.QUESTION_MESSAGE, null,
                    MESSAGE_OPTIONS, MESSAGE_OPTIONS[0]);
        } while (selection == null || selection.isEmpty());

        return selection;
    }

}
