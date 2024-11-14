import javax.swing.*;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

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
        System.out.println("Started");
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
            }else{
                System.out.println("Creating new account");
                while (true) {
                    String username = br.readLine();
                    if(userDatabase.findUser(username) != null){
                        pw.println("false");
                        pw.flush();
                    }else{
                        pw.println("true");
                        pw.flush();
                        break;
                    }
                }
                String username = br.readLine();
                String password = br.readLine();
                user = new User(username,password);
                userDatabase.addUser(user);
                System.out.println("Created" + user);
            }
            String action = br.readLine();
            if(action.equals("friend request,")){
                String toUsername = br.readLine();
                String fromUsername = br.readLine();
                User fromUser = userDatabase.findUser(fromUsername);
                User toUser = userDatabase.findUser(toUsername);
                if(toUser == null){
                    pw.println("user not found");
                }else if(!fromUser.sendFriendRequest(toUser)){
                    pw.println("friend request failed");
                }else{
                    pw.println("true");
                }

            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
