import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

/**
 * CS180-Team Project - ClientGUI.java
 * <p>
 * A Client class - separate from Client.java - that builds and presents the GUI for all portions of the messaging
 * application to the user. This functions in conjunction with the Server.java class.
 * </p>
 * Purdue University - CS180 - Fall 2024
 *
 * @author Sabine Kanz
 * @author Colleen Li
 * @author Preetham Yerragudi
 * @author Venkata Chelliboyina
 * @version December 2, 2024
 */

public class ClientGUI implements ClientGUIInterface {

    static JButton menuButton;
    static JButton refresh; // a button for the user to request a refresh of the page and display messages
    static JButton delete; // a button to signal that the user wishes to delete the message
    static JButton send; // a button to signal that the user wishes to send a message
    static JTextField messageText; // a text field where the user enters text for a message
    private static PrintWriter pw; // printWriter used to send info to the server
    private static BufferedReader bfr; // bufferedReader used to read info from the server
    private static JFrame frame;
    static String searchedString = "";
    static boolean refreshButton = false;
    static JPanel searchRes;
    private static JScrollPane scrPane;
    private static JScrollPane scrPane2;
    private static String globalUsername;
    private static JPanel msgPanel;
    private static JScrollPane messScrollPane;

    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 4000)) {

            JOptionPane.showMessageDialog(null, "Connected to server");
            bfr = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            pw = new PrintWriter(socket.getOutputStream());
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    openMenu();
                }
            });
            while (true) {
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Host or port do not exist!", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    //method to send a message to Server.java
    private static void send(String message) {
        pw.println(message);
        pw.flush();
    }

    //method to read message sent from Server.java
    private static String get() {
        try {
            return bfr.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    //starting page prompting user to log in or create account
    public static void openMenu() {
        frame = new JFrame("Type Ship");
        frame.setSize(393, 852);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(0x667580));
        JLabel title = new JLabel("TYPE SHIP");
        title.setFont(new Font("Courier New", Font.PLAIN, 50));
        title.setForeground(Color.WHITE);
        JButton logInButton = new JButton("Log In");
        logInButton.setFont(new Font("Courier New", Font.PLAIN, 24));
        logInButton.setBackground(new Color(0xDBD1B4));
        logInButton.setBorderPainted(false);
        logInButton.setFocusPainted(false);
        logInButton.setForeground(Color.BLACK);
        logInButton.setOpaque(true);
        JButton createAccountButton = new JButton("Create Account");
        createAccountButton.setFont(new Font("Courier New", Font.PLAIN, 24));
        createAccountButton.setBackground(new Color(0xDBD1B4));
        createAccountButton.setForeground(Color.BLACK);
        createAccountButton.setFocusPainted(false);
        createAccountButton.setBorderPainted(false);
        createAccountButton.setOpaque(true);
        logInButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //opens log in screen
                send("true");
                frame.dispose();
                logInPage();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });
        createAccountButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //opens create user screen
                send("false");
                frame.dispose();
                createUser();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(title, gbc);
        JPanel buttonsPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        buttonsPanel.setBackground(new Color(0x667580));
        buttonsPanel.add(logInButton);
        buttonsPanel.add(createAccountButton);
        gbc.gridy = 1;
        panel.add(buttonsPanel, gbc);
        frame.add(panel);
        frame.setVisible(true);
    }

    //log in screen prompting for username and password
    public static void logInPage() {
        frame = new JFrame("Log In");
        frame.setSize(393, 852);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(0x667580));
        JLabel title = new JLabel("LOG IN");
        title.setFont(new Font("Courier New", Font.PLAIN, 50));
        title.setForeground(Color.WHITE);
        JTextField username = new JTextField();
        username.setText("Username");
        username.setFont(new Font("Courier New", Font.PLAIN, 24));
        username.setBackground(new Color(0xDBD1B4));
        username.setForeground(Color.BLACK);
        JTextField password = new JTextField();
        password.setText("Password");
        password.setFont(new Font("Courier New", Font.PLAIN, 24));
        password.setBackground(new Color(0xDBD1B4));
        password.setForeground(Color.BLACK);
        JButton loginButton = new JButton("Log in");
        loginButton.setFont(new Font("Courier New", Font.PLAIN, 24));
        loginButton.setBackground(new Color(0xD9D9D9));
        loginButton.setForeground(Color.BLACK);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setOpaque(true);
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //sends inputted username and password
                //server checks if the username and password is correct
                send(username.getText());
                send(password.getText());
                if (Boolean.parseBoolean(get())) {
                    //if log in is successful, user is sent to homepage screen
                    globalUsername = username.getText();
                    frame.dispose();
                    homepage();
                    frame.getContentPane().revalidate();
                    frame.getContentPane().repaint();
                } else {
                    JOptionPane.showMessageDialog(frame, "Wrong Credentials");
                }
            }
        });
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(title, gbc);
        JPanel buttonsPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        buttonsPanel.setBackground(new Color(0x667580));
        buttonsPanel.add(username);
        buttonsPanel.add(password);
        buttonsPanel.add(loginButton);
        gbc.gridy = 1;
        panel.add(buttonsPanel, gbc);
        frame.add(panel);
        frame.setVisible(true);
    }

    //create account screen prompting for username and password
    //requires a re-entry of password to check that created password is the same
    public static void createUser() {
        frame = new JFrame("Create User");
        frame.setSize(393, 852);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(0x667580));
        JLabel title = new JLabel("CREATE USER");
        title.setFont(new Font("Courier New", Font.PLAIN, 50));
        title.setForeground(Color.WHITE);
        JTextField username = new JTextField();
        username.setText("Username");
        username.setFont(new Font("Courier New", Font.PLAIN, 24));
        username.setBackground(new Color(0xDBD1B4));
        username.setForeground(Color.BLACK);
        JTextField password = new JTextField();
        password.setText("Password");
        password.setFont(new Font("Courier New", Font.PLAIN, 24));
        password.setBackground(new Color(0xDBD1B4));
        password.setForeground(Color.BLACK);
        JButton loginButton = new JButton("Create User");
        loginButton.setFont(new Font("Courier New", Font.PLAIN, 24));
        loginButton.setBackground(new Color(0xD9D9D9));
        loginButton.setForeground(Color.BLACK);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setOpaque(true);
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //sends inputted username and password
                //server checks if the username is already taken or not
                //if the username is taken, a JOptionPane appears
                send(username.getText());
                send(password.getText());
                if (Boolean.parseBoolean(get())) {
                    //if account creation is successful, user is sent to homepage screen
                    globalUsername = username.getText();
                    frame.dispose();
                    homepage();
                    frame.getContentPane().revalidate();
                    frame.getContentPane().repaint();
                } else {
                    JOptionPane.showMessageDialog(frame, "Username Taken");
                }
            }
        });
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(title, gbc);
        JPanel buttonsPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        buttonsPanel.setBackground(new Color(0x667580));
        buttonsPanel.add(username);
        buttonsPanel.add(password);
        buttonsPanel.add(loginButton);
        gbc.gridy = 1;
        panel.add(buttonsPanel, gbc);
        frame.add(panel);
        frame.setVisible(true);
    }

    //homepage consisting of multiple functions
    //functionalities include: existing chats, see friends, see blocked, search, see friend requests
    //user is taken to this screen upon successful log in
    public static void homepage() {
        frame = new JFrame();
        frame.setTitle("Homepage");
        frame.setSize(393, 852);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel content = new JPanel();
        content.setSize(frame.getContentPane().getSize());
        content.setBackground(new Color(0x667580));

        JLabel title = new JLabel("TYPE SHIP");
        title.setBackground(new Color(0x667580));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 25, 0));
        title.setFont(new Font("Courier New", Font.PLAIN, 50));
        title.setForeground(Color.WHITE);

        JLabel existingChatsLabel = new JLabel("Existing Chats");
        existingChatsLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        existingChatsLabel.setFont(new Font("Courier New", Font.PLAIN, 22));
        existingChatsLabel.setForeground(Color.WHITE);


        JScrollPane scrollPane = getCurrentChats();


        JPanel buttonContainer = new JPanel();
        buttonContainer.setBorder(BorderFactory.createEmptyBorder(28, 0, 28, 0));
        buttonContainer.setPreferredSize(new Dimension(380, 150));
        JButton search = new JButton("Search");
        search.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //tells server that user is searching for user
                //calls the friendOrBlockUsersGUI which includes search functionality
                send("search user");
                frame.dispose();
                friendOrBlockUsersGUI();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });
        search.setFont(new Font("Courier New", Font.PLAIN, 20));
        search.setBackground(new Color(0xD1AD82));
        search.setFocusPainted(false);
        search.setBorderPainted(false);
        search.setForeground(Color.WHITE);
        search.setOpaque(true);
        JButton seeFriends = new JButton("See Friends");
        seeFriends.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //tells server that user wants to see friends
                //calls the FriendsListGUI
                send("see friends");
                frame.dispose();
                createFriendsListGUI();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });
        seeFriends.setFont(new Font("Courier New", Font.PLAIN, 20));
        seeFriends.setBackground(new Color(0xD1AD82));
        seeFriends.setFocusPainted(false);
        seeFriends.setBorderPainted(false);
        seeFriends.setForeground(Color.WHITE);
        seeFriends.setOpaque(true);
        JButton seeBlocked = new JButton("See Blocked");
        seeBlocked.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //tells server that user wants to see blocked users
                //calls the BlockedUsersListGUI
                send("see blocked");
                frame.dispose();
                createBlockedUsersListGUI();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });
        seeBlocked.setFont(new Font("Courier New", Font.PLAIN, 20));
        seeBlocked.setBackground(new Color(0xD1AD82));
        seeBlocked.setFocusPainted(false);
        seeBlocked.setBorderPainted(false);
        seeBlocked.setForeground(Color.WHITE);
        seeBlocked.setOpaque(true);
        JButton friendReqs = new JButton("Friend Requests");
        friendReqs.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //tells server that user wants to see friend requests they have
                //calls the friendRequestsGUI
                send("see friend requests");
                frame.dispose();
                createFriendRequestsGUI();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });
        friendReqs.setFont(new Font("Courier New", Font.PLAIN, 20));
        friendReqs.setBackground(new Color(0xD1AD82));
        friendReqs.setFocusPainted(false);
        friendReqs.setBorderPainted(false);
        friendReqs.setForeground(Color.WHITE);
        friendReqs.setOpaque(true);

        buttonContainer.add(seeFriends);
        buttonContainer.add(seeBlocked);
        buttonContainer.add(friendReqs);
        buttonContainer.add(search);
        buttonContainer.setBackground(new Color(0x445369));
        content.add(title);
        content.add(existingChatsLabel);
        content.add(scrollPane);
        content.add(buttonContainer);


        frame.add(content);
        frame.setVisible(true);
    }

    //shows the friends requests of the current user
    //client sends over the username of the current user
    public static void createFriendRequestsGUI() {
        send(globalUsername);
        frame = new JFrame("Friend Requests");
        frame.setSize(393, 852);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout()); // One column, multiple rows
        frame.getContentPane().setBackground(Color.decode("#667580"));

        JPanel header = new JPanel();
        header.setBackground(Color.decode("#667580"));

        ImageIcon menuIcon = new ImageIcon("icons/menu.png");
        Image menuImage = menuIcon.getImage();
        Image newMenuImage = menuImage.getScaledInstance(20, 40, java.awt.Image.SCALE_SMOOTH);
        menuIcon = new ImageIcon(newMenuImage);
        menuButton = new JButton(menuIcon);
        menuButton.setBackground(new Color(0xD1AD82));
        menuButton.setForeground(Color.WHITE);
        menuButton.setFocusPainted(false);
        menuButton.setFont(new Font("Courier New", Font.BOLD, 21));
        menuButton.setBorderPainted(false);
        menuButton.setOpaque(true);

        //returns to homepage
        menuButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                send("empty");
                frame.dispose();
                send("empty");
                homepage();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });
        JLabel titleLabel = new JLabel("Friend Requests");
        titleLabel.setOpaque(true);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(50, 20, 20, 5));
        titleLabel.setFont(new Font("Courier New", Font.PLAIN, 30));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBackground(Color.decode("#667580"));

        header.add(menuButton);
        header.add(titleLabel);
        frame.add(header, BorderLayout.NORTH);


        JPanel emptySpace = new JPanel();
        emptySpace.setSize(frame.getWidth(), 10);
        emptySpace.setBackground(Color.decode("#667580"));


        frame.getContentPane().add(emptySpace);

        ArrayList<String> requestNames = new ArrayList<>(); //usernames of all friend requests NEED TO GET SOMEHOW

        //receives from server all the present friend requests
        String friendReqName = get();
        while (friendReqName != null && !friendReqName.equals("END")) {
            requestNames.add(friendReqName);
            friendReqName = get();
        }
        JPanel reqs = new JPanel();
        reqs.setBackground(Color.decode("#667580"));

        reqs.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.weighty = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        int numFriendReqs = requestNames.size();

        ArrayList<JPanel> requests = new ArrayList<>();

        //displays all friend requests
        for (int i = 0; i < numFriendReqs; i++) {


            JPanel currReq = new JPanel();
            currReq.setPreferredSize(new Dimension(frame.getContentPane().getWidth(), 30));
            currReq.setLayout(new BorderLayout());
            currReq.setBackground(Color.decode("#D9D9D9"));
            currReq.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 40));


            JLabel friendName = new JLabel(requestNames.get(i));
            friendName.setFont(new Font("Courier New", Font.PLAIN, 16));
            friendName.setForeground(Color.black);


            JButton accept = new JButton();
            accept.setText("Accept");
            accept.setFont(new Font("Courier New", Font.PLAIN, 12));
            accept.setBorderPainted(false);
            accept.setFocusPainted(false);
            accept.setForeground(Color.black);
            accept.setBackground(Color.decode("#90EE90"));
            accept.setPreferredSize(new Dimension(80, 20));
            accept.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    //accepts the friend request
                    acceptRequest(friendName.getText());
                }
            });


            JButton reject = new JButton();
            reject.setText("Reject");
            reject.setFont(new Font("Courier New", Font.PLAIN, 12));
            reject.setBorderPainted(false);
            reject.setFocusPainted(false);
            reject.setForeground(Color.black);
            reject.setBackground(Color.decode("#FF474D"));
            reject.setPreferredSize(new Dimension(80, 20));
            reject.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    //rejects the friend request
                    rejectRequest(friendName.getText());
                }
            });


            JPanel buttons = new JPanel();
            buttons.setLayout(new BorderLayout());
            buttons.setBackground(Color.decode("#D1AD82"));
            buttons.add(accept, BorderLayout.WEST);
            buttons.add(reject, BorderLayout.EAST);

            currReq.add(friendName, BorderLayout.WEST);
            currReq.add(buttons, BorderLayout.EAST);


            requests.add(currReq);


        }


        for (int i = 0; i < requests.size(); i++) {
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.weightx = 1.0;
            reqs.add(requests.get(i), gbc);
            gbc.gridy++;
        }

        frame.add(reqs, BorderLayout.CENTER);
        frame.setVisible(true);


    }

    //tells the server that the friend request was accepted
    //JOptionPane shows user that the request was accepted
    public static void acceptRequest(String friendName) {
        send("accept");
        send(friendName);
        JOptionPane.showMessageDialog(frame, friendName + " Accepted", "Accepted",
                JOptionPane.INFORMATION_MESSAGE);
        frame.dispose();
        homepage();
        frame.getContentPane().revalidate();
        frame.getContentPane().repaint();
    }

    //tells the server that the friend request was rejected
    //JOptionPane shows user that the request was rejected
    public static void rejectRequest(String friendName) {
        send("reject");
        send(friendName);
        JOptionPane.showMessageDialog(frame, friendName + " Rejected", "Rejected", JOptionPane.ERROR_MESSAGE);
        frame.dispose();
        homepage();
        frame.getContentPane().revalidate();
        frame.getContentPane().repaint();
    }

    //shows the friends of the current user
    //client sends over the username of the current user
    public static void createFriendsListGUI() {
        send(globalUsername);
        frame = new JFrame("Friends List");
        frame.setSize(393, 852);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout()); // One column, multiple rows
        frame.getContentPane().setBackground(Color.decode("#667580"));
        JPanel header = new JPanel();
        header.setBackground(Color.decode("#667580"));

        ImageIcon menuIcon = new ImageIcon("icons/menu.png");
        Image menuImage = menuIcon.getImage();
        Image newMenuImage = menuImage.getScaledInstance(20, 40, java.awt.Image.SCALE_SMOOTH);
        menuIcon = new ImageIcon(newMenuImage);
        menuButton = new JButton(menuIcon);
        menuButton.setBackground(new Color(0xD1AD82));
        menuButton.setForeground(Color.WHITE);
        menuButton.setFocusPainted(false);
        menuButton.setFont(new Font("Courier New", Font.BOLD, 21));
        menuButton.setBorderPainted(false);
        menuButton.setOpaque(true);

        //returns to homepage
        menuButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                send("empty");
                frame.dispose();
                homepage();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });

        JLabel titleLabel = new JLabel("Your Friends");
        titleLabel.setOpaque(true);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(50, 20, 20, 5));
        titleLabel.setFont(new Font("Courier New", Font.PLAIN, 30));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBackground(Color.decode("#667580"));

        header.add(menuButton);
        header.add(titleLabel);
        frame.add(header, BorderLayout.NORTH);


        JPanel emptySpace = new JPanel();
        emptySpace.setSize(frame.getWidth(), 10);
        emptySpace.setBackground(Color.decode("#667580"));


        frame.getContentPane().add(emptySpace);

        ArrayList<String> requestNames = new ArrayList<>();

        //receives all the user's friends from the server
        String friend = get();
        while (friend != null && !friend.equals("END")) {
            requestNames.add(friend);
            friend = get();
        }
        JPanel reqs = new JPanel();
        reqs.setBackground(Color.decode("#667580"));
        reqs.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.weighty = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        int numFriendReqs = requestNames.size();
        ArrayList<JPanel> requests = new ArrayList<>();

        //displays all the user's friends
        for (int i = 0; i < numFriendReqs; i++) {
            JPanel currReq = new JPanel();
            currReq.setPreferredSize(new Dimension(frame.getContentPane().getWidth(), 30));
            currReq.setLayout(new BorderLayout());
            currReq.setBackground(Color.decode("#D9D9D9"));
            currReq.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 40));

            JLabel friendName = new JLabel(requestNames.get(i));
            friendName.setFont(new Font("Courier New", Font.PLAIN, 16));
            friendName.setForeground(Color.black);

            JButton accept = new JButton();
            accept.setText("View User");
            accept.setFont(new Font("Courier New", Font.PLAIN, 16));
            accept.setBorderPainted(false);
            accept.setFocusPainted(false);
            accept.setForeground(Color.black);
            accept.setPreferredSize(new Dimension(140, 20));

            int finalI = i;
            accept.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    //takes user to the screen of the user's profile
                    viewUser();
                    frame.dispose();
                    profile(requestNames.get(finalI));
                    frame.getContentPane().revalidate();
                    frame.getContentPane().repaint();
                }
            });


            JPanel buttons = new JPanel();
            buttons.setLayout(new BorderLayout());
            buttons.setBackground(Color.decode("#D1AD82"));
            buttons.add(accept, BorderLayout.WEST);


            currReq.add(friendName, BorderLayout.WEST);
            currReq.add(buttons, BorderLayout.EAST);
            requests.add(currReq);


        }

        for (int i = 0; i < requests.size(); i++) {
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.weightx = 1.0;
            reqs.add(requests.get(i), gbc);
            gbc.gridy++;
        }


        frame.add(reqs, BorderLayout.CENTER);
        frame.setVisible(true);


    }

    public static void viewUser() {
        System.out.println("View Profile button clicked");
    }

    //shows the blocked users for the current user
    //client sends over the username of the current user
    public static void createBlockedUsersListGUI() {
        send(globalUsername);
        frame = new JFrame("Blocked List");
        frame.setSize(393, 852);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout()); // One column, multiple rows
        frame.getContentPane().setBackground(Color.decode("#667580"));

        JPanel header = new JPanel();
        header.setBackground(Color.decode("#667580"));

        ImageIcon menuIcon = new ImageIcon("icons/menu.png");
        Image menuImage = menuIcon.getImage();
        Image newMenuImage = menuImage.getScaledInstance(20, 40, java.awt.Image.SCALE_SMOOTH);
        menuIcon = new ImageIcon(newMenuImage);
        menuButton = new JButton(menuIcon);
        menuButton.setBackground(new Color(0xD1AD82));
        menuButton.setForeground(Color.WHITE);
        menuButton.setFocusPainted(false);
        menuButton.setFont(new Font("Courier New", Font.BOLD, 21));
        menuButton.setBorderPainted(false);
        menuButton.setOpaque(true);

        //returns to homepage
        menuButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                send("empty");
                frame.dispose();
                homepage();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });

        JLabel titleLabel = new JLabel("Blocked Users");
        titleLabel.setOpaque(true);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(50, 20, 20, 5));
        titleLabel.setFont(new Font("Courier New", Font.PLAIN, 30));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBackground(Color.decode("#667580"));

        header.add(menuButton);
        header.add(titleLabel);
        frame.add(header, BorderLayout.NORTH);


        JPanel emptySpace = new JPanel();
        emptySpace.setSize(frame.getWidth(), 10);
        emptySpace.setBackground(Color.decode("#667580"));


        frame.getContentPane().add(emptySpace);

        ArrayList<String> blockedNames = new ArrayList<>();

        //receives from the server the blocked users
        String blockedName = get();
        while (blockedName != null && !blockedName.equals("END")) {
            blockedNames.add(blockedName);
            blockedName = get();
        }

        JPanel blockedList = new JPanel();
        blockedList.setBackground(Color.decode("#667580"));

        blockedList.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.weighty = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int totalBlocked = blockedNames.size();


        ArrayList<JPanel> blockedPanels = new ArrayList<>();

        //displays the blockedUsers
        for (int i = 0; i < totalBlocked; i++) {


            JPanel currBlocked = new JPanel();
            currBlocked.setPreferredSize(new Dimension(frame.getContentPane().getWidth(), 30));
            currBlocked.setLayout(new BorderLayout());
            currBlocked.setBackground(Color.decode("#D9D9D9"));
            currBlocked.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 40));


            JLabel friendName = new JLabel(blockedNames.get(i));
            friendName.setFont(new Font("Courier New", Font.PLAIN, 16));
            friendName.setForeground(Color.black);


            JButton unblock = new JButton();
            unblock.setText("Unblock");
            unblock.setFont(new Font("Courier New", Font.PLAIN, 16));
            unblock.setBorderPainted(false);
            unblock.setFocusPainted(false);
            unblock.setForeground(Color.black);
            unblock.setPreferredSize(new Dimension(140, 20));
            unblock.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    //unblocks the blocked user
                    unblockUser(friendName.getText());
                }
            });


            JPanel buttons = new JPanel();
            buttons.setLayout(new BorderLayout());
            buttons.setBackground(Color.decode("#D1AD82"));
            buttons.add(unblock, BorderLayout.WEST);


            currBlocked.add(friendName, BorderLayout.WEST);
            currBlocked.add(buttons, BorderLayout.EAST);
            blockedPanels.add(currBlocked);


        }


        for (int i = 0; i < blockedPanels.size(); i++) {
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.weightx = 1.0;
            blockedList.add(blockedPanels.get(i), gbc);
            gbc.gridy++;
        }


        frame.add(blockedList, BorderLayout.CENTER);
        frame.setVisible(true);


    }

    //tells server to unblock the user
    //shows JOptionPane to signal unblocked and returns user to homepage
    public static void unblockUser(String blockedName) {
        System.out.println("unblock user pressed");
        send("unblock");
        send(blockedName);
        JOptionPane.showMessageDialog(frame, blockedName + " was unblocked!",
                "Unblocked!", JOptionPane.INFORMATION_MESSAGE);
        frame.dispose();
        homepage();
        frame.getContentPane().revalidate();
        frame.getContentPane().repaint();
    }

    //screen for users to search for users
    //allows for user to friend, block, and/or view a profile for searched user
    public static void friendOrBlockUsersGUI() {
        frame = new JFrame("User Search");
        frame.setSize(393, 852);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout()); // One column, multiple rows


        JPanel header = new JPanel();
        header.setPreferredSize(new Dimension(frame.getContentPane().getWidth(), 150));
        header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));
        header.setBackground(Color.decode("#667580"));

        ImageIcon menuIcon = new ImageIcon("icons/menu.png");
        Image menuImage = menuIcon.getImage();
        Image newMenuImage = menuImage.getScaledInstance(20, 40, java.awt.Image.SCALE_SMOOTH);
        menuIcon = new ImageIcon(newMenuImage);
        menuButton = new JButton(menuIcon);
        menuButton.setBackground(new Color(0xD1AD82));
        menuButton.setForeground(Color.WHITE);
        menuButton.setFocusPainted(false);
        menuButton.setFont(new Font("Courier New", Font.BOLD, 21));
        menuButton.setBorderPainted(false);
        menuButton.setOpaque(true);

        //returns to homepage
        menuButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                homepage();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });

        JLabel titleLabel = new JLabel("Search For User");
        titleLabel.setOpaque(true);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(50, 20, 50, 0));
        titleLabel.setFont(new Font("Courier New", Font.PLAIN, 30));
        titleLabel.setBackground(Color.decode("#667580"));
        titleLabel.setForeground(Color.white);

        header.add(menuButton);
        header.add(titleLabel);


        frame.add(header, BorderLayout.NORTH);
        JPanel buttons = new JPanel();
        buttons.setBackground(Color.decode("#667580"));
        buttons.setPreferredSize(new Dimension(200, 20));
        buttons.setLayout(new BoxLayout(buttons, BoxLayout.Y_AXIS));


        JTextField searchUsers = new JTextField();
        searchUsers.setMaximumSize(new Dimension(300, 30));
        searchUsers.setFont(new Font("Courier New", Font.PLAIN, 14));
        searchUsers.setAlignmentX(Component.CENTER_ALIGNMENT);


        JButton enterSearch = new JButton("Search");
        enterSearch.setPreferredSize(new Dimension(150, 30));
        enterSearch.setMaximumSize(new Dimension(150, 30));
        enterSearch.setFont(new Font("Courier New", Font.PLAIN, 14));
        enterSearch.setBackground(Color.decode("#D1AD82"));
        enterSearch.setForeground(Color.black);
        enterSearch.setOpaque(true);
        enterSearch.setFocusPainted(false);
        enterSearch.setBorderPainted(false);
        enterSearch.setAlignmentX(Component.CENTER_ALIGNMENT);


        JButton cancelSearch = new JButton("Cancel Search");
        cancelSearch.setFont(new Font("Courier New", Font.PLAIN, 14));
        cancelSearch.setPreferredSize(new Dimension(150, 30));
        cancelSearch.setMaximumSize(new Dimension(150, 30));
        cancelSearch.setBackground(Color.decode("#D1AD82"));
        cancelSearch.setForeground(Color.black);
        cancelSearch.setOpaque(true);
        cancelSearch.setFocusPainted(false);
        cancelSearch.setBorderPainted(false);
        cancelSearch.setAlignmentX(Component.CENTER_ALIGNMENT);


        buttons.add(Box.createVerticalStrut(10));
        buttons.add(searchUsers);
        buttons.add(Box.createVerticalStrut(10));
        buttons.add(enterSearch);
        buttons.add(Box.createVerticalStrut(10));
        buttons.add(cancelSearch);


        frame.add(buttons, BorderLayout.CENTER);

        searchRes = refreshSearches("");
        searchRes.setBackground(Color.decode("#667580"));

        scrPane = new JScrollPane(searchRes);
        scrPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrPane.setBackground(Color.decode("#667580"));
        scrPane.setPreferredSize(new Dimension(393, 500));
        frame.add(scrPane, BorderLayout.SOUTH);


        frame.setVisible(true);


        enterSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //searches for the user with the username
                //updates the JScrollPane
                searchedString = searchUsers.getText();
                frame.remove(scrPane);
                searchRes = refreshSearches(searchedString);
                scrPane = new JScrollPane(searchRes);
                searchRes.setBackground(Color.decode("#667580"));
                scrPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
                scrPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
                scrPane.setPreferredSize(new Dimension(393, 500));
                frame.add(scrPane, BorderLayout.SOUTH);
                frame.setVisible(true);
                refreshButton = false;
            }
        });

        cancelSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //cancels the search and shows all users of the program in the JScrollPane
                searchUsers.setText("");
                searchedString = searchUsers.getText();
                frame.remove(scrPane);
                searchRes = refreshSearches(searchedString);
                scrPane = new JScrollPane(searchRes);
                searchRes.setBackground(Color.decode("#667580"));
                scrPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
                scrPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
                scrPane.setPreferredSize(new Dimension(393, 500));
                frame.add(scrPane, BorderLayout.SOUTH);
                frame.setVisible(true);
                refreshButton = false;
            }
        });
    }

    //tells the server to search for a user
    //sends the name of the user being searched for
    public static JPanel refreshSearches(String user) {
        send("search user");
        send(user);

        //receives all potential users from the server
        ArrayList<String> searchedUsers = new ArrayList<>();
        System.out.println("refresh Search");
        String potentialUsers = get();
        while (potentialUsers != null && !potentialUsers.equals("END")) {
            System.out.println(potentialUsers);
            searchedUsers.add(potentialUsers);
            potentialUsers = get();
        }


        ArrayList<JPanel> searchedResultsPanels = new ArrayList<>();

        //displays search results
        for (int i = 0; i < searchedUsers.size(); i++) {


            JLabel userName = new JLabel(searchedUsers.get(i));
            userName.setFont(new Font("Courier New", Font.PLAIN, 14));


            JButton addFriend = new JButton();
            addFriend.setText("Friend");
            addFriend.setFont(new Font("Courier New", Font.PLAIN, 10));
            addFriend.setBackground(Color.decode("#D1AD82"));
            addFriend.setForeground(Color.black);
            addFriend.setOpaque(true);
            addFriend.setFocusPainted(false);
            addFriend.setBorderPainted(false);
            addFriend.setPreferredSize(new Dimension(70, 20));
            addFriend.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    //sends a friend request to the selected user
                    addFriend(userName.getText());
                }
            });


            JButton blockUser = new JButton();
            blockUser.setText("Block");
            blockUser.setFont(new Font("Courier New", Font.PLAIN, 10));
            blockUser.setBackground(Color.decode("#D1AD82"));
            blockUser.setForeground(Color.black);
            blockUser.setOpaque(true);
            blockUser.setFocusPainted(false);
            blockUser.setBorderPainted(false);
            blockUser.setPreferredSize(new Dimension(70, 20));
            blockUser.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    //blocks the user
                    blockUser(userName.getText());
                }
            });


            JButton viewProfile = new JButton();
            viewProfile.setText("View");
            viewProfile.setFont(new Font("Courier New", Font.PLAIN, 10));
            viewProfile.setBackground(Color.decode("#D1AD82"));
            viewProfile.setForeground(Color.black);
            viewProfile.setOpaque(true);
            viewProfile.setFocusPainted(false);
            viewProfile.setBorderPainted(false);
            viewProfile.setPreferredSize(new Dimension(70, 20));
            int finalI = i;
            viewProfile.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    //sends the user to the selected user's profile
                    frame.dispose();
                    profile(searchedUsers.get(finalI));
                    frame.getContentPane().revalidate();
                    frame.getContentPane().repaint();

                }
            });

            JPanel currUserPanel = new JPanel();
            currUserPanel.setPreferredSize(new Dimension(393, 30));
            currUserPanel.setLayout(new BorderLayout());
            currUserPanel.setBackground(Color.decode("#D9D9D9"));
            currUserPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 40));


            JPanel buttons = new JPanel();
            buttons.add(addFriend, BorderLayout.WEST);
            buttons.add(blockUser, BorderLayout.EAST);
            buttons.add(viewProfile);


            currUserPanel.add(userName, BorderLayout.WEST);
            currUserPanel.add(buttons, BorderLayout.EAST);
            searchedResultsPanels.add(currUserPanel);


        }


        JPanel searchResults = new JPanel();
        searchResults.setLayout(new GridBagLayout());


        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.weighty = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;


        for (int i = 0; i < searchedResultsPanels.size(); i++) {
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.weightx = 1.0;
            searchResults.add(searchedResultsPanels.get(i), gbc);
            gbc.gridy++;
        }


        return searchResults;
    }

    //shows the existing chats on the homepage
    public static JScrollPane getCurrentChats() {
        send("get current chats");
        send(globalUsername);

        ArrayList<String> allCurrChats = new ArrayList<>(); //LIST OF ALL CURRENT CHAT USERNAMES

        //receives all existing chats from the server
        String chat = get();
        while (chat != null && !chat.equals("END")) {
            allCurrChats.add(chat);
            chat = get();
        }


        ArrayList<JPanel> currChatsPanels = new ArrayList<>(); //NEED TO SET

        //displays the existing chats
        for (int i = 0; i < allCurrChats.size(); i++) {


            JLabel userName = new JLabel(allCurrChats.get(i));
            userName.setFont(new Font("Courier New", Font.PLAIN, 14));


            JButton enterChat = new JButton();
            enterChat.setText("Open Chat");
            enterChat.setFont(new Font("Courier New", Font.PLAIN, 14));
            enterChat.setBackground(Color.decode("#D1AD82"));
            enterChat.setForeground(Color.black);
            enterChat.setOpaque(true);
            enterChat.setFocusPainted(false);
            enterChat.setBorderPainted(false);
            enterChat.setPreferredSize(new Dimension(130, 20));
            enterChat.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    //opens the chat with the specified user
                    frame.dispose();
                    send("chat with users");
                    send(globalUsername);
                    send(userName.getText());
                    messagingGUI(userName.getText());
                    frame.getContentPane().revalidate();
                    frame.getContentPane().repaint();
                }
            });


            JPanel currUserPanel = new JPanel();
            currUserPanel.setPreferredSize(new Dimension(393, 30));
            currUserPanel.setLayout(new BorderLayout());
            currUserPanel.setBackground(Color.decode("#D9D9D9"));
            currUserPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 40));


            currUserPanel.add(userName, BorderLayout.WEST);
            currUserPanel.add(enterChat, BorderLayout.EAST);
            currChatsPanels.add(currUserPanel);


        }


        JPanel currChats = new JPanel();
        currChats.setLayout(new GridBagLayout());
        currChats.setLayout(new BoxLayout(currChats, BoxLayout.Y_AXIS));
        currChats.setPreferredSize(new Dimension(380, 500));
        currChats.setBackground(new Color(0x445369));


        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.weighty = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;


        for (int i = 0; i < currChatsPanels.size(); i++) {
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.weightx = 1.0;
            currChats.add(currChatsPanels.get(i), gbc);
            gbc.gridy++;
        }


        scrPane2 = new JScrollPane(currChats);
        scrPane2.setPreferredSize(new Dimension(393, 500));
        scrPane2.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrPane2.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrPane2.setViewportView(currChats);
        scrPane2.setBackground(new Color(0x445369));
        return scrPane2;


    }

    //sends a friend request to a specified user
    //JOptionPane for failure or success in sending request
    public static void addFriend(String toUsername) {
        send("friend request");
        send(globalUsername);
        send(toUsername);
        String reaction = get();
        if (reaction.equals("true")) {
            JOptionPane.showMessageDialog(null, "Friend Request Sent to " +
                    toUsername);
        } else {
            JOptionPane.showMessageDialog(null, "Friend Request Failed");
        }
    }

    //blocks the specified user
    //send over information to the server to block the user
    //JOptionPane for failure or success in blocking
    public static void blockUser(String toUsername) {
        send("blocking user");
        send(globalUsername);
        send(toUsername);
        String reaction = get();
        if (reaction.equals("true")) {
            JOptionPane.showMessageDialog(null, "Blocked " + toUsername);
        } else {
            JOptionPane.showMessageDialog(null, reaction);
        }
        System.out.println("user blocked");
    }

    //displays the profile of a user with default profile pic and the user's username
    //buttons for messaging the user, blocking, and friending
    public static void profile(String usernameLocal) {
        frame = new JFrame("Profile");
        frame.setSize(393, 852);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        ImageIcon menuIcon = new ImageIcon("icons/menu.png");
        Image menuImage = menuIcon.getImage();
        Image newMenuImage = menuImage.getScaledInstance(20, 40, java.awt.Image.SCALE_SMOOTH);
        menuIcon = new ImageIcon(newMenuImage);
        menuButton = new JButton(menuIcon);
        menuButton.setBackground(new Color(0xD1AD82));
        menuButton.setForeground(Color.WHITE);
        menuButton.setFocusPainted(false);
        menuButton.setFont(new Font("Courier New", Font.BOLD, 21));
        menuButton.setBorderPainted(false);
        menuButton.setOpaque(true);

        //returns to homepage
        menuButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                homepage();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });

        JPanel content = new JPanel();
        content.setSize(frame.getContentPane().getSize());
        content.setBackground(new Color(0x667580));

        content.add(menuButton, BorderLayout.WEST);


        ImageIcon pfp = new ImageIcon("pfp/default.png");
        Image pfpImage = pfp.getImage();
        Image newProfileImage = pfpImage.getScaledInstance(300, 300, java.awt.Image.SCALE_SMOOTH);
        pfp = new ImageIcon(newProfileImage);
        JLabel iconLabel = new JLabel(pfp);
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel usernameLabel = new JLabel(usernameLocal);
        usernameLabel.setBackground(new Color(0x667580));
        usernameLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 25, 0));
        usernameLabel.setFont(new Font("Courier New", Font.PLAIN, 32));
        usernameLabel.setForeground(Color.WHITE);


        JPanel buttonContainer = new JPanel();
        buttonContainer.setBorder(BorderFactory.createEmptyBorder(28, 0, 28, 0));
        buttonContainer.setPreferredSize(new Dimension(380, 150));
        JButton message = new JButton("Message");
        message.setFont(new Font("Courier New", Font.PLAIN, 20));
        message.setBackground(new Color(0xD1AD82));
        message.setFocusPainted(false);
        message.setBorderPainted(false);
        message.setForeground(Color.WHITE);
        message.setOpaque(true);
        JButton block = new JButton("Block");
        block.setFont(new Font("Courier New", Font.PLAIN, 20));
        block.setBackground(new Color(0xD1AD82));
        block.setFocusPainted(false);
        block.setBorderPainted(false);
        block.setForeground(Color.WHITE);
        block.setOpaque(true);
        JButton sendFriendRequest = new JButton("Send Friend Request");
        sendFriendRequest.setFont(new Font("Courier New", Font.PLAIN, 20));
        sendFriendRequest.setBackground(new Color(0xD1AD82));
        sendFriendRequest.setFocusPainted(false);
        sendFriendRequest.setBorderPainted(false);
        sendFriendRequest.setForeground(Color.WHITE);
        sendFriendRequest.setOpaque(true);
        buttonContainer.add(message);
        buttonContainer.add(block);
        buttonContainer.add(sendFriendRequest);
        buttonContainer.setBackground(new Color(0x445369));

        sendFriendRequest.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //sends a friend request to the user
                //returns user to the homepage
                frame.dispose();
                addFriend(usernameLabel.getText());
                homepage();
                frame.revalidate();
                frame.repaint();
            }
        });

        message.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //opens the chat with the specific user
                frame.dispose();
                send("chat with users");
                send(globalUsername);
                send(usernameLocal);
                messagingGUI(usernameLocal);
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });

        block.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //blocks the user and sends over information to the server
                //returns the user to the homepage
                frame.dispose();
                blockUser(usernameLabel.getText());
                homepage();
                frame.revalidate();
                frame.repaint();
            }
        });


        content.add(iconLabel);
        content.add(usernameLabel);
        content.add(buttonContainer);
        frame.add(content);
        frame.setVisible(true);
    }

    //chat and messaging
    //displays the chat
    //allows users to send and delete messages
    //refresh button to receive new/incoming messages
    public static void messagingGUI(String localUsername) {
        /*JFrame CREATION FOR MESSAGING*/

        //JFrame
        frame = new JFrame();
        frame.setTitle("Messaging");
        frame.setSize(393, 852);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setBackground(new Color(0x667580));

        //HEADER JPanel
        msgHeader(frame, localUsername);

        //CONTENT/TXT MSG JPanel
        msgPanel = new JPanel();
        msgPanel.setSize(frame.getContentPane().getSize());
        BoxLayout boxLayout = new BoxLayout(msgPanel, BoxLayout.Y_AXIS);
        msgPanel.setLayout(boxLayout);
        msgPanel.setBackground(new Color(0x667580));

        JLabel begin = new JLabel("Welcome to chat!");
        begin.setFont(new Font("Courier New", Font.PLAIN, 12));
        begin.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        begin.setAlignmentX(Component.CENTER_ALIGNMENT);
        begin.setForeground(Color.white);
        msgPanel.add(begin);

        //populates chat (JScrollPane) with the existing messages between the users
        String mess = get();
        while (mess != null && !mess.equals("END")) {
            Message m = Message.convertToMessage(mess);
            String holder = m.getFromUser().getUsername();
            if (holder.equals(globalUsername)) {
                holder = "Me";
            }
            holder += ": " + m.getMessage();
            JLabel next = new JLabel("<html> <div style=\"width: 280px; text-align: center\">" +
                    holder + "</div></html>");
            next.setFont(new Font("Courier New", Font.PLAIN, 12));
            next.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
            next.setAlignmentX(Component.CENTER_ALIGNMENT);
            if (m.getFromUser().getUsername().equals(globalUsername)) {
                next.setBackground(new Color(0x6A9490));
                next.setForeground(Color.white);
                next.setOpaque(true);
            } else {
                next.setBackground(new Color(0x98A681));
                next.setForeground(Color.white);
                next.setOpaque(true);
            }
            msgPanel.add(next);
            mess = get();
        }

        messScrollPane = new JScrollPane(msgPanel);
        messScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        messScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        messScrollPane.setBackground(new Color(0x445369));

        frame.getContentPane().add(messScrollPane, BorderLayout.CENTER);

        //FOOTER JPanel
        JPanel footer = new JPanel();
        messageText = new JTextField("", 20);
        messageText.setBackground(Color.decode("#6A9490"));
        messageText.setForeground(Color.white);
        footer.add(messageText);

        delete = new JButton("Delete");
        delete.setBackground(Color.decode("#D1AD82"));
        delete.setBorder(null);
        delete.setPreferredSize(new Dimension(50, 25));
        footer.add(delete);

        send = new JButton("Send");
        send.setBackground(Color.decode("#D1AD82"));
        send.setBorder(null);
        send.setPreferredSize(new Dimension(40, 25));
        footer.add(send);


        //JFrame
        frame.getContentPane().add(footer, BorderLayout.SOUTH);
        frame.setVisible(true);

        //returns to homepage
        menuButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                pw.println("empty");
                frame.dispose();
                homepage();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });

        //deletes first message corresponding to the message that the user typed in the textbox
        delete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String message = messageText.getText();
                pw.println("delete");
                pw.flush();
                pw.println(message);
                pw.flush();
                messageText.setText("");
                boolean success = Boolean.parseBoolean(get());
                if (success) {
                    JOptionPane.showMessageDialog(null, "Message deleted successfully!",
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Error encountered when deleting message",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        //sends the message that user typed in the textbox
        send.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String message = messageText.getText();
                //adds stuff to screen
                JLabel txt = new JLabel();
                txt.setText("<html> <div style=\"width: 280px; text-align: center\">" + "Me: " + message + "</div></html>");
                txt.setFont(new Font("Courier New", Font.PLAIN, 12));
                txt.setAlignmentX(Component.CENTER_ALIGNMENT);
                txt.setBackground(new Color(0x6A9490));
                txt.setForeground(Color.WHITE);
                txt.setOpaque(true);
                msgPanel.add(txt);

                messScrollPane.updateUI();

                pw.println("send");
                pw.flush();
                pw.println(message);
                pw.flush();
                messageText.setText("");
                boolean success = Boolean.parseBoolean(get());
                if (success) {
                    JOptionPane.showMessageDialog(null, "Message sent successfully!",
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Error encountered when sending message",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    //header for the messaging/chat GUI
    public static void msgHeader(JFrame frame, String localUsername) {
        /*HEADING*/

        //HEADER JPanel
        JPanel heading = new JPanel();
        heading.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();

        c.fill = GridBagConstraints.HORIZONTAL;

        c.weightx = 0.05;
        c.insets = new Insets(5, 5, 5, 5);
        c.gridx = 0;
        c.gridy = 0;

        //menuBtn
        ImageIcon menuIcon = new ImageIcon("icons/menu.png");
        Image menuImage = menuIcon.getImage();
        Image newMenuImage = menuImage.getScaledInstance(20, 20, java.awt.Image.SCALE_SMOOTH);
        menuIcon = new ImageIcon(newMenuImage);
        menuButton = new JButton(menuIcon);
        menuButton.setBackground(new Color(0xD1AD82));
        menuButton.setForeground(Color.WHITE);
        menuButton.setFocusPainted(false);
        menuButton.setFont(new Font("Courier New", Font.BOLD, 21));
        menuButton.setBorderPainted(false);
        menuButton.setOpaque(true);

        heading.add(menuButton, c);

        c.weightx = 0.05;
        c.insets = new Insets(5, 25, 5, 5);
        c.gridx = 1;
        c.gridy = 0;

        //pfp
        ImageIcon pfp = new ImageIcon("pfp/default.png");
        Image pfpImage = pfp.getImage();
        Image newProfileImage = pfpImage.getScaledInstance(40, 40, java.awt.Image.SCALE_SMOOTH);
        pfp = new ImageIcon(newProfileImage);
        JLabel iconLabel = new JLabel(pfp);
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);

        heading.add(iconLabel, c);

        c.insets = new Insets(5, 5, 5, 5);
        c.weightx = 0.85;
        c.gridx = 2;
        c.gridy = 0;

        //username
        JLabel nameLabel = new JLabel(localUsername);
        nameLabel.setFont(new Font("Courier New", Font.PLAIN, 21));
        nameLabel.setForeground(Color.WHITE);

        heading.add(nameLabel, c);

        //refresh button
        ImageIcon refreshIcon = new ImageIcon("icons/refresh.png");
        Image refreshImage = refreshIcon.getImage();
        Image newRefreshImage = refreshImage.getScaledInstance(20, 20, java.awt.Image.SCALE_SMOOTH);
        refreshIcon = new ImageIcon(newRefreshImage);
        refresh = new JButton(refreshIcon);
        refresh.setBackground(new Color(0xD1AD82));
        refresh.setForeground(Color.WHITE);
        refresh.setFocusPainted(false);
        refresh.setFont(new Font("Courier New", Font.BOLD, 14));
        refresh.setBorderPainted(false);
        refresh.setOpaque(true);

        c.gridx = 3;
        c.gridy = 0;
        c.weightx = 0.05;
        heading.add(refresh, c);

        //refreshes the chat to show the updated chat log
        refresh.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //add code to reset the messaging file
                pw.println("refresh");
                pw.flush();
                ArrayList<Message> messages = new ArrayList<Message>();
                String mess = get();
                while (mess != null && !mess.equals("END")) {
                    Message m = Message.convertToMessage(mess);
                    messages.add(m);
                    mess = get();
                }

                msgPanel.removeAll(); //clear message panel

                JLabel begin = new JLabel("Welcome to chat!");
                begin.setFont(new Font("Courier New", Font.PLAIN, 12));
                begin.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
                begin.setAlignmentX(Component.CENTER_ALIGNMENT);
                begin.setForeground(Color.white);
                msgPanel.add(begin);

                for (Message m : messages) {
                    String text = m.getFromUser().getUsername();
                    if (text.equals(globalUsername)) {
                        text = "Me";
                    }
                    text += ": " + m.getMessage();
                    JLabel txt = new JLabel("<html> <div style=\"width: 280px; text-align: center\">" +
                            text + "</div></html>");
                    txt.setFont(new Font("Courier New", Font.PLAIN, 12));
                    txt.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
                    txt.setAlignmentX(Component.CENTER_ALIGNMENT);
                    if (m.getFromUser().getUsername().equals(globalUsername)) {
                        txt.setBackground(new Color(0x6A9490));
                        txt.setForeground(Color.white);
                        txt.setOpaque(true);
                    } else {
                        txt.setBackground(new Color(0x98A681));
                        txt.setForeground(Color.white);
                        txt.setOpaque(true);
                    }
                    msgPanel.add(txt);
                }

                messScrollPane.updateUI();
            }
        });

        //HEADING JPanel
        heading.setPreferredSize(new Dimension(383, 50));
        heading.setBackground(new Color(0x445369));
        /*END HEADING*/

        frame.getContentPane().add(heading, BorderLayout.NORTH);
    }

}