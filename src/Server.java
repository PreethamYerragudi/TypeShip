import javax.swing.*;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server implements Runnable {
    static UserDatabase userDatabase = new UserDatabase();
    Socket client;

    public Server(Socket client) {
        this.client = client;
    }

    public static void main(String[] args) {
        userDatabase.readUsers("usersSample1.txt");
        ServerSocket serverSocket = null;
        Socket socket = null;
        try {
            serverSocket = new ServerSocket(5000);
        } catch (Exception e) {
            e.printStackTrace();
        }
        while (true) {
            try {
                socket = serverSocket.accept();
                JOptionPane.showMessageDialog(null, "Client Connected", "Info", JOptionPane.INFORMATION_MESSAGE);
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
                while (true) {
                    String username = JOptionPane.showInputDialog(null, "Enter Username", "Info", JOptionPane.INFORMATION_MESSAGE);
                    String password = JOptionPane.showInputDialog(null, "Enter Password", "Info", JOptionPane.INFORMATION_MESSAGE);
                    User user = userDatabase.findUser(username);
                    if (user == null) {
                        pw.println("User not found");
                        continue;
                    } else {
                        if (!user.getPassword().equals(password)) {
                            pw.println("Wrong Password");
                            continue;
                        }
                    }
                    pw.println(username);
                    break;
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
