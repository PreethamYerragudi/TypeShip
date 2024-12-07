import javax.swing.*;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

/**
 * CS180-Team Project - Server.java
 * <p>
 * A Client class that connects users to the server so that Users can sign in to their account, send and receive
 * messages, block and friend other users, and search for other users.
 * </p>
 * Purdue University - CS180 - Fall 2024
 *
 * @author Preetham Yerragudi
 * @author Venk
 * @version 11/14/2024
 */
public class Server implements Runnable, ServerInterface {
    static UserDatabase userDatabase = new UserDatabase();
    private Socket client;
    private User user;

    public Server(Socket client) {
        this.client = client;
    }

    public static void main(String[] args) {
        ServerSocket serverSocket = null;
        Socket socket = null;
        try {
            serverSocket = new ServerSocket(4000);
        } catch (Exception e) {
            e.printStackTrace();
        }
        while (true) {
            try {
                socket = serverSocket.accept();
                Thread client = new Thread(new Server(socket));
                client.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }

    public void run() {

        try (BufferedReader br = new BufferedReader(new InputStreamReader(client.getInputStream()));
             PrintWriter pw = new PrintWriter(new OutputStreamWriter(client.getOutputStream()))) {
            String choice = br.readLine();
            while (choice == null) {
                choice = br.readLine();
            }
            boolean logIn = Boolean.parseBoolean(choice);
            if (logIn) {
                System.out.println("Logging in");
                while (true) {
                    String username = br.readLine();
                    while (username == null) {
                        username = br.readLine();
                    }
                    String password = br.readLine();
                    while (password == null) {
                        password = br.readLine();
                    }
                    user = userDatabase.findUser(username);
                    if (user == null) {
                        pw.println("false");
                        pw.flush();
                        continue;
                    } else {
                        if (!user.getPassword().equals(password)) {
                            pw.println("false");
                            pw.flush();
                            continue;
                        }
                    }
                    System.out.println(user);
                    pw.println("true");
                    pw.flush();
                    pw.println(username);
                    pw.flush();
                    break;
                }
            } else {
                System.out.println("Creating new account");
                String username;
                String password;
                while (true) {
                    username = br.readLine();
                    while (username == null) {
                        username = br.readLine();
                    }
                    password = br.readLine();
                    while (password == null) {
                        password = br.readLine();
                    }
                    if (userDatabase.findUser(username) != null || username == null || username.equals("")) {
                        pw.println("false");
                        pw.flush();
                    } else {
                        pw.println("true");
                        pw.flush();
                        break;
                    }
                }
                user = new User(username, password);
                userDatabase.addUser(user);
                System.out.println("Created" + user);
                pw.println(username);
                pw.flush();
            }
            while (true) {
                String action = br.readLine();
                System.out.println(action);
                while (action == null) {
                    action = br.readLine();
                }
                if (action.equals("friend request")) {
                    String fromUsername = br.readLine();
                    while (fromUsername == null) {
                        fromUsername = br.readLine();
                    }
                    String toUsername = br.readLine();
                    while (toUsername == null) {
                        toUsername = br.readLine();
                    }
                    User fromUser = userDatabase.findUser(fromUsername);
                    User toUser = userDatabase.findUser(toUsername);
                    if (toUser == null) {
                        pw.println("user not found");
                        pw.flush();
                    } else if (!fromUser.sendFriendRequest(toUser) || toUser.getUsername().equals(fromUsername)) {
                        pw.println("friend request failed");
                        pw.flush();
                    } else {
                        userDatabase.replaceUser(toUsername, toUser);
                        userDatabase.replaceUser(fromUsername, fromUser);
                        pw.println("true");
                        pw.flush();
                    }

                } else if (action.equals("search user")) {
                    System.out.println("Searching user");
                    String searchedString = br.readLine();
                    System.out.println("searching for:" + searchedString);
                    while(searchedString == null) {searchedString = br.readLine();}

                    if (searchedString.equals("search user")) {
                        for (User u: userDatabase.getAllUsers()) {
                            System.out.println("prayers");
                            pw.println(u.getUsername());
                        }
                    } else {
                        for(User u: userDatabase.getAllUsers()){
                            System.out.println("here:" + u.getUsername());
                            if (u.getUsername().contains(searchedString)) {
                                System.out.println("here");
                                pw.println(u.getUsername());
                            }
                        }
                    }
                    pw.println("END");
                    pw.flush();
                } else if (action.equals("see friend requests")) {
                    String fromUsername = br.readLine();
                    while (fromUsername == null) {
                        fromUsername = br.readLine();
                    }
                    User currUser = userDatabase.findUser(fromUsername);
                    System.out.println("See friend requests" + currUser);
                    ArrayList<User> friendReqs = currUser.getFriendRequests();
                    ArrayList<String> friendReqUsernames = new ArrayList<>();
                    for (User s : friendReqs) {
                        friendReqUsernames.add(s.getUsername());
                    }
                    for (String s : friendReqUsernames) {
                        System.out.println(s);
                        pw.println(s);
                        pw.flush();
                    }
                    pw.println("END");
                    pw.flush();
                    String newChoice = br.readLine();
                    while (newChoice == null) {
                        newChoice = br.readLine();
                    }
                    if (!newChoice.equals("empty")) {
                        if (newChoice.equals("accept")) {
                            String friendName = br.readLine();
                            while (friendName == null) {
                                friendName = br.readLine();
                            }
                            User friend = userDatabase.findUser(friendName);
                            currUser.addFriend(friend);
                            userDatabase.replaceUser(currUser.getUsername(), currUser);
                            userDatabase.replaceUser(friend.getUsername(), friend);
                        } else {
                            String friendName = br.readLine();
                            while (friendName == null) {
                                friendName = br.readLine();
                            }
                            currUser.removeFriendRequest(friendName);
                            userDatabase.replaceUser(currUser.getUsername(), currUser);
                        }
                    }
                } else if (action.equals("see friends")) {
                    String username = br.readLine();
                    while (username == null) {
                        username = br.readLine();
                    }
                    User currUser = userDatabase.findUser(username);
                    ArrayList<User> friends = currUser.getFriends();
                    ArrayList<String> friendsUsernames = new ArrayList<>();
                    for (User s : friends) {
                        friendsUsernames.add(s.getUsername());
                    }
                    for (String s : friendsUsernames) {
                        pw.println(s);
                        pw.flush();
                    }
                    pw.println("END");
                    pw.flush();
                } else if (action.equals("blocking user")) {
                    String currUsername = br.readLine();
                    while (currUsername == null) {
                        currUsername = br.readLine();
                    }
                    String blockedUsername = br.readLine();
                    while (blockedUsername == null) {
                        blockedUsername = br.readLine();
                    }
                    User block = userDatabase.findUser(blockedUsername);
                    User currUser = userDatabase.findUser(currUsername);
                    if (block == null) {
                        pw.println("User does not exist");
                        pw.flush();
                    } else {
                        boolean passed = currUser.addBlockedUser(block);

                        if (passed) {
                            block.removeFriend(currUser);
                            userDatabase.replaceUser(currUser.getUsername(), currUser);
                            userDatabase.replaceUser(block.getUsername(), block);
                            pw.println("true");
                            pw.flush();
                        } else {
                            pw.println(block.getUsername() + " already blocked");
                            pw.flush();
                        }
                    }
                } else if (action.equals("see blocked")) {
                    String username = br.readLine();
                    while (username == null) {
                        username = br.readLine();
                    }
                    User currUser = userDatabase.findUser(username);
                    ArrayList<User> blocked = currUser.getBlocked();
                    ArrayList<String> blockedUsernames = new ArrayList<>();
                    for (User s : blocked) {
                        blockedUsernames.add(s.getUsername());
                    }
                    for (String s : blockedUsernames) {
                        pw.println(s);
                        pw.flush();
                    }
                    pw.println("END");
                    pw.flush();
                    String newChoice = br.readLine();
                    while (newChoice == null) {
                        newChoice = br.readLine();
                    }
                    if (!newChoice.equals("empty")) {
                        if (newChoice.equals("unblock")) {
                            String blockedName = br.readLine();
                            while (blockedName == null) {
                                blockedName = br.readLine();
                            }
                            User blockedUser = userDatabase.findUser(blockedName);
                            currUser.removeBlockedUser(blockedUser);
                            userDatabase.replaceUser(currUser.getUsername(), currUser);
                            userDatabase.replaceUser(blockedUser.getUsername(), blockedUser);
                        }
                    }
                } else if (action.equals("get current chats")) {
                    String username = br.readLine();
                    while (username == null) {username = br.readLine();}
                    System.out.println(username);
                    User currUser = userDatabase.findUser(username);
                    if (currUser != null) {
                        ArrayList<User> chattingWith = currUser.getPeopleDming();
                        for (User s : chattingWith) {
                            pw.println(s.getUsername());
                        }
                        pw.println("END");
                        pw.flush();
                    }
                } else if (action.equals("chat with users")) {

                    User currUser = userDatabase.findUser(br.readLine());
                    User toUser = userDatabase.findUser(br.readLine());

//                    String chatAction = currUser.findingChatWith(toUser);
                    String chatAction = MessageDatabase.findChat(currUser, toUser);

                    if (chatAction.equals("Chat not found")) {
                        currUser.addPeopleDming(toUser, currUser.getUsername() + "&" +
                                toUser.getUsername() + "-DMFile.txt");
                        toUser.addPeopleDming(currUser, toUser.getUsername() +
                                "&" + currUser.getUsername() + "-DMFile.txt");
                        chatAction = MessageDatabase.findChat(currUser, toUser);
                    }
                    System.out.println("chat: " + chatAction);
                    BufferedReader reader = new BufferedReader(new FileReader(chatAction));
                    String mess = reader.readLine();
                    while (mess != null) {
                        pw.println(mess);
                        pw.flush();
                        mess = reader.readLine();
                    }
                    reader.close();
                    pw.println("END");
                    pw.flush();

                    String chatAct = br.readLine();
                    while (!chatAct.equals("empty")) {
                        if (chatAct.equals("delete")) {
                            Message m = new TextMessage(br.readLine(), currUser, toUser);
                            boolean success = currUser.deleteMessage(m); //potentially send back so as to display successful JOP?
                            pw.println(success);
                            pw.flush();
                        } else if (chatAct.equals("send")) {
                            Message m = new TextMessage(br.readLine(), currUser, toUser);
                            boolean success = currUser.senDmessage(m);
                            pw.println(success);
                            pw.flush();
                        } else { //refresh
                            //reinitializing reader so that we start from beginning
                            if (chatAction.equals("Chat not found")) {
                                reader = new BufferedReader(new FileReader(currUser.getDmFiles().getLast()));
                            } else {
                                reader = new BufferedReader(new FileReader(chatAction));
                            }
                            //sending messages to client
                            String mess2 = reader.readLine();
                            while (mess2 != null) {
                                pw.println(mess2);
                                pw.flush();
                                mess2 = reader.readLine();
                            }
                            reader.close();
                            pw.println("END");
                            pw.flush();
                        }
                        chatAct = br.readLine();
                    }


//                    if (chatAction.equals("message existing user")) { //change phrase to actual phrase
//                        currUser = userDatabase.findUser(br.readLine());
//                        ArrayList<User> chattingWith = currUser.getPeopleDming();
//                        for (User s : chattingWith) {
//                            pw.println(s.getUsername());
//                        }
//                        pw.println("END");
//                        pw.flush();
//
//                        if (br.readLine().equals("chat with")) {
//                            String user = br.readLine();
//                            System.out.println(user);
//                            User otherUser = userDatabase.findUser(user);
//                            int dmIndex = -1;
//                            for (int i = 0; i < chattingWith.size(); i++) {
//                                if (chattingWith.get(i).getUsername().equals(otherUser.getUsername())) {
//                                    dmIndex = i;
//                                }
//                            }
//                            File DmFile = currUser.getDmFiles().get(dmIndex);
//                            try(BufferedReader bfr = new BufferedReader(new FileReader(DmFile))) {
//                                String message = bfr.readLine();
//                                while(message != null){
//                                    pw.println(message);
//                                    pw.flush();
//                                    message = bfr.readLine();
//                                }
//                                pw.println("END");
//                                pw.flush();
//
//                            } catch (Exception e) {
//                                e.printStackTrace();
//                            }
//                            String msgAction = br.readLine();
//                            if (msgAction.equals("send")) {
//                                System.out.println("send");
//                                String msg = br.readLine();
//                                System.out.println(msg);
//                                TextMessage newMess = new TextMessage(msg, currUser, otherUser);
//                                currUser.senDmessage(newMess);
//                                //pw.println(DmFile);
//                            } else if (msgAction.equals("delete")) {
//                                String msg = br.readLine();
//                                currUser.deleteMessage(new TextMessage(msg, currUser, otherUser));
//                                //pw.println(DmFile);
//                            }
//                        }
//                    } else {
////                            System.out.println(chatAction);
//                        boolean messageSent = false;
//                        while (!messageSent) {
//                            currUser = userDatabase.findUser(br.readLine()); //clears the current user sent
//                            // by client bc we already have it
//                            String otherUsername = br.readLine();
//                            User toUser = userDatabase.findUser(otherUsername);
//                            TextMessage startMess = new TextMessage("Welcome to your chat with " +
//                                    otherUsername, currUser, toUser);
//                            messageSent = currUser.senDmessage(startMess);
//
//                            if (messageSent) {
//                                userDatabase.replaceUser(currUser.getUsername(), currUser);
//                                userDatabase.replaceUser(otherUsername, toUser);
//                                pw.println("true");
//                                pw.flush();
//                            } else {
//                                pw.println("false - message failed to send"); //can add more
//                                // variations with try catches?
//                                pw.flush();
//                            }
//                        }
//                    }
                }
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

    }
}