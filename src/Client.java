import javax.swing.*;
import java.io.*;
import java.net.*;


/**
 * CS180-Team Project - Client.java
 * <p>
 * A Client class
 * <p>
 * Purdue University - CS180 - Fall 2024
 *
 * @author Sabine Kanz
 * @author Colleen Li
 * @version 11/12/2024
 */

public class Client {
    private static final String[] userOptions = {"Log in to Existing User", "Create New User"};
    private static final String[] userActions = {"Search Users", "Add Friend", "Block User", "Chat with Users"};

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
            pw.println(choice.equals("Log in to Existing User"));
            pw.flush();
            /****EXISTING USER ****/
            if (choice.equals("Log in to Existing User")) {
                while(true) {
                    username = JOptionPane.showInputDialog(null, "Please enter your username.",
                            "Username", JOptionPane.QUESTION_MESSAGE);
                    password = JOptionPane.showInputDialog(null, "Please enter your password.",
                            null, JOptionPane.QUESTION_MESSAGE);
                    pw.println(username);
                    pw.println(password);
                    pw.flush();
                    if(bfr.readLine().equals("false")) {
                        JOptionPane.showMessageDialog(null, "Invalid username or password","Error",JOptionPane.ERROR_MESSAGE);
                        continue;
                    }
                    JOptionPane.showMessageDialog(null, "Successfully logged in", "Info", JOptionPane.INFORMATION_MESSAGE);
                    break;
                }
                //receive boolean back maybe?
                boolean success = Boolean.parseBoolean(bfr.readLine());
                while (!success) {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password!", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    username = JOptionPane.showInputDialog(null, "Please enter your username.",
                            "Username", JOptionPane.QUESTION_MESSAGE);
                    password = JOptionPane.showInputDialog(null, "Please enter your password.",
                            null, JOptionPane.QUESTION_MESSAGE);
                    pw.write(username);
                    pw.write(password);
                    pw.flush();
                    success = Boolean.parseBoolean(bfr.readLine());
                }
            }
            /****NEW USER ****/
            if (choice.equals("Create New User")) {
                newUsername = JOptionPane.showInputDialog(null, "Create username: ",
                        "Username Creation", JOptionPane.QUESTION_MESSAGE);
                pw.write("Create Username," + newUsername);
                pw.flush();
                //receives boolean (success if username is not taken)
                boolean success = Boolean.parseBoolean(bfr.readLine());
                if (success) {
                    newPassword = JOptionPane.showInputDialog(null, "Create password: ",
                            "Password Creation", JOptionPane.QUESTION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Username already taken",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                //sends to server the username and password of new User
                pw.write("Create New User," + newUsername + "," + newPassword);
                pw.flush();
            }
            //successful login
            JOptionPane.showMessageDialog(null, "Log in Successful!",
                    "Successful login", JOptionPane.INFORMATION_MESSAGE);

            boolean keepGoing = true;
            //returns to main menu until user wants to quit
            do {
                //displaying main options
                String action = showUserActionsDialog();
                /**FRIEND**/
                if (action.equals("Add Friend")) {
                    //add implementation
                    String user;
                    do {
                        user = JOptionPane.showInputDialog(null,
                                "Send Friend Request to: ",
                                "Friend Request", JOptionPane.QUESTION_MESSAGE);
                        //sends user to server
                        //server checks if the user exists
                        //makes sure the user is not blocked and not already friend
                        pw.write("Friend Request," + user);
                        pw.flush();
                        boolean success = Boolean.parseBoolean(bfr.readLine());
                        //if success, server sets user to friend
                        if (success) {
                            //successful friend request sent
                            JOptionPane.showMessageDialog(null, "Friend request sent to " + user,
                                    "Friend Request Sent", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            //user not found
                            JOptionPane.showMessageDialog(null, "User Not Found",
                                    "Error", JOptionPane.ERROR_MESSAGE);
                            //prompts if user wants to return to main
                            int toMainMenu = JOptionPane.showConfirmDialog(null, "Go to Main Menu?", "Return To Main", JOptionPane.YES_NO_OPTION);
                            if (toMainMenu == JOptionPane.NO_OPTION) {
                                keepGoing = false;
                            }
                        }
                        //prompts if user wants to return to main
                        int toMainMenu = JOptionPane.showConfirmDialog(null, "Go to Main Menu?", "Return To Main", JOptionPane.YES_NO_OPTION);
                        if (toMainMenu == JOptionPane.NO_OPTION) {
                            keepGoing = false;
                        }
                    } while (user == null || user.isEmpty());
                }

                /**SEARCH**/
                if (action.equals("Search Users")) {
                    String userSearchingFor;
                    String userInfo;
                    int request;

                    do {
                        userSearchingFor = JOptionPane.showInputDialog(null, "Enter Username: ",
                                "Search for User", JOptionPane.QUESTION_MESSAGE);
                        //sends username being searched to server
                        pw.println("Search User," + userSearchingFor);
                        pw.flush();
                        //server finds username being searched
                        //if username being searched exists, server returns true
                        //if username being searched doesn't exist, server returns false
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
                                    "User Information", JOptionPane.INFORMATION_MESSAGE );

                            //if user is not already a friend
                            if (!userInfo.equals("friend")) {
                                //friend the user that was searched for?
                                request = JOptionPane.showConfirmDialog(null,
                                        "Send Friend Request to: " + userInfo + "?",
                                        "Friend Request", JOptionPane.YES_NO_OPTION);

                                if (request == JOptionPane.YES_OPTION) {
                                    //sends user being friended to server
                                    pw.write("Friend Request," + userSearchingFor);
                                    pw.flush();
                                    JOptionPane.showMessageDialog(null, "Friend request sent to " + userSearchingFor,
                                            "Friend Request Sent", JOptionPane.INFORMATION_MESSAGE);
                                    //prompts if user wants to return to main
                                    int toMainMenu = JOptionPane.showConfirmDialog(null, "Go to Main Menu?",
                                            "Return To Main", JOptionPane.YES_NO_OPTION);
                                    if (toMainMenu == JOptionPane.NO_OPTION) {
                                        keepGoing = false;
                                    }
                                } else {
                                    //user does not want to send friend request
                                    //prompts if user wants to return to main
                                    int toMainMenu = JOptionPane.showConfirmDialog(null, "Go to Main Menu?",
                                            "Return To Main", JOptionPane.YES_NO_OPTION);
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
                            int toMainMenu = JOptionPane.showConfirmDialog(null, "Go to Main Menu?", "Return To Main", JOptionPane.YES_NO_OPTION);
                            if (toMainMenu == JOptionPane.NO_OPTION) {
                                keepGoing = false;
                            }
                        }
                    } while (userSearchingFor == null || userSearchingFor.isEmpty());
                }

                if (action.equals("Chat with Users")) {
                    //implementation here
                }

            } while (keepGoing == true);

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
                    JOptionPane.QUESTION_MESSAGE, null, userOptions, userOptions[1]);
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
                    JOptionPane.QUESTION_MESSAGE, null, userActions, userOptions[0]);
        } while (action == null);

        return action;
    }
}