import javax.swing.*;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Server implements Runnable {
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
                boolean logIn = Boolean.parseBoolean(br.readLine());
                if (logIn) {
                    System.out.println("Logging in");
                    while (true) {
                        String username = br.readLine();
                        String password = br.readLine();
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
                        break;
                    }
                } else {
                    System.out.println("Creating new account");
                    while (true) {
                        String username = br.readLine();
                        if (userDatabase.findUser(username) != null) {
                            pw.println("false");
                            pw.flush();
                        } else {
                            pw.println("true");
                            pw.flush();
                            break;
                        }
                    }
                    String username = br.readLine();
                    String password = br.readLine();
                    user = new User(username, password);
                    userDatabase.addUser(user);
                    System.out.println("Created" + user);
                }
                while(true) {
                    String action = br.readLine();
                    if (action.equals("friend request")) {
                        String toUsername = br.readLine();
                        String fromUsername = br.readLine();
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
                        User user = userDatabase.findUser(br.readLine());
                        if (user == null) {
                            pw.println("user not found");
                            pw.flush();
                        } else {
                            pw.println("true");
                            pw.println(user);
                            pw.flush();
                        }
                    } else if (action.equals("see friend requests")) {
                        User currUser = userDatabase.findUser(br.readLine());
                        System.out.println("See friend requests" + currUser);
                        ArrayList<User> friendReqs = currUser.getFriendRequests();
                        ArrayList<String> friendReqUsernames = new ArrayList<>();
                        for (User s : friendReqs) {
                            friendReqUsernames.add(s.getUsername());
                        }
                        for (String s : friendReqUsernames) {
                            pw.println(s);
                            pw.flush();
                        }
                        pw.println("END");
                        pw.flush();
                        if (!br.readLine().equals("empty")) {
                            User friend = userDatabase.findUser(br.readLine());
                            currUser.addFriend(friend);
                            userDatabase.replaceUser(currUser.getUsername(), currUser);
                            userDatabase.replaceUser(friend.getUsername(), friend);
                        }
                    } else if (action.equals("see friends")) {
                        String username = br.readLine();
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
                        User block = userDatabase.findUser(br.readLine());
                        User currUser = userDatabase.findUser(br.readLine());
                        if (block == null) {
                            pw.println("false-User does not exist");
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
                    } else if (action.equals("chat with users")) {
                        User currUser = new User();
                        String chatAction = br.readLine();
                        System.out.println(chatAction);
                        if (chatAction.equals("message existing user")) { //change phrase to actual phrase
                            currUser = userDatabase.findUser(br.readLine());
                            ArrayList<User> chattingWith = currUser.getPeopleDMing();
                            for (User s : chattingWith) {
                                pw.println(s.getUsername());
                            }
                            pw.println("END");
                            pw.flush();

                            if (br.readLine().equals("chat with")) {
                                String user = br.readLine();
                                System.out.println(user);
                                User otherUser = userDatabase.findUser(user);
                                int DMIndex = -1;
                                for (int i = 0; i < chattingWith.size(); i++) {
                                    if (chattingWith.get(i).getUsername().equals(otherUser.getUsername())) {
                                        DMIndex = i;
                                    }
                                }
                                File DMFile = currUser.getDMFiles().get(DMIndex);
                                pw.println(DMFile);
                                pw.flush();
                                String msgAction = br.readLine();
                                if (msgAction.equals("send")) {
                                    System.out.println("send");
                                    String msg = br.readLine();
                                    System.out.println(msg);
                                    TextMessage newMess = new TextMessage(msg, currUser, otherUser);
                                    currUser.sendMessage(newMess);
                                    //pw.println(DMFile);
                                } else if (msgAction.equals("delete")) {
                                    String msg = br.readLine();
                                    currUser.deleteMessage(new TextMessage(msg, currUser, otherUser));
                                    //pw.println(DMFile);
                                }
                            }
                        } else {
//                            System.out.println(chatAction);
                                boolean messageSent = false;
                                while(!messageSent) {
                                    currUser = userDatabase.findUser(br.readLine()); //clears the current user sent by client bc we already have it
                                    String otherUsername = br.readLine();
                                    User toUser = userDatabase.findUser(otherUsername);
                                    TextMessage startMess = new TextMessage("Welcome to your chat with " + otherUsername, currUser, toUser);
                                    messageSent = currUser.sendMessage(startMess);

                                    if (messageSent) {
                                        userDatabase.replaceUser(currUser.getUsername(), currUser);
                                        userDatabase.replaceUser(otherUsername, toUser);
                                        pw.println("true");
                                        pw.flush();
                                    } else {
                                        pw.println("false - message failed to send"); //can add more variations with try catches?
                                        pw.flush();
                                    }
                                }
                        }
                    }
                }

            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }

    }
}
