import javax.swing.*;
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
    private static String currentUser;
    private static PrintWriter pw; // printWriter used to send info to the server
    private static BufferedReader bfr; // bufferedReader used to read info from the server
    private static File DMFile; // current file of the messaging user
    private static JFrame frame;
    static String searchedString = "";
    static boolean refreshButton = false;
    static boolean stopSearch = false;
    static JPanel searchRes;
    private static JScrollPane scrPane;
    private static String globalUsername;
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


    private static void send(String message) {
        pw.println(message);
        pw.flush();
    }


    private static String get() {
        try {
            return bfr.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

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
                send("true");
                frame.dispose();
                logInPage();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });
        createAccountButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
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
        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Courier New", Font.PLAIN, 24));
        loginButton.setBackground(new Color(0xD9D9D9));
        loginButton.setForeground(Color.BLACK);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setOpaque(true);
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                send(username.getText());
                send(password.getText());
                if (Boolean.parseBoolean(get())) {
                    frame.dispose();
                    homepage();
                    frame.getContentPane().revalidate();
                    frame.getContentPane().repaint();
                    globalUsername = username.getText();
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
                send(username.getText());
                send(password.getText());
                if(Boolean.parseBoolean(get())){
                    frame.dispose();
                    homepage();
                    frame.getContentPane().revalidate();
                    frame.getContentPane().repaint();
                    globalUsername = username.getText();
                }else{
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


        JPanel existingChats = new JPanel();
        existingChats.setLayout(new BoxLayout(existingChats, BoxLayout.Y_AXIS));
        existingChats.setPreferredSize(new Dimension(380, 500));
        existingChats.setBackground(new Color(0x667580));
        JScrollPane scrollPane = new JScrollPane(existingChats);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setViewportView(existingChats);
        scrollPane.setBackground(new Color(0x445369));


        JPanel buttonContainer = new JPanel();
        buttonContainer.setBorder(BorderFactory.createEmptyBorder(28, 0, 28, 0));
        buttonContainer.setPreferredSize(new Dimension(380, 150));
        JButton search = new JButton("Search");
        search.setFont(new Font("Courier New", Font.PLAIN, 20));
        search.setBackground(new Color(0xD1AD82));
        search.setFocusPainted(false);
        search.setBorderPainted(false);
        search.setForeground(Color.WHITE);
        search.setOpaque(true);
        search.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                send("search user");
                friendOrBlockUsersGUI();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });
        JButton seeFriends = new JButton("See Friends");
        seeFriends.setFont(new Font("Courier New", Font.PLAIN, 20));
        seeFriends.setBackground(new Color(0xD1AD82));
        seeFriends.setFocusPainted(false);
        seeFriends.setBorderPainted(false);
        seeFriends.setForeground(Color.WHITE);
        seeFriends.setOpaque(true);
        seeFriends.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                send("see friends");
                frame.dispose();
                createFriendsListGUI();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();

            }
        });

        JButton seeBlocked = new JButton("See Blocked");
        seeBlocked.setFont(new Font("Courier New", Font.PLAIN, 20));
        seeBlocked.setBackground(new Color(0xD1AD82));
        seeBlocked.setFocusPainted(false);
        seeBlocked.setBorderPainted(false);
        seeBlocked.setForeground(Color.WHITE);
        seeBlocked.setOpaque(true);
        seeBlocked.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                send("see blocked");
                frame.dispose();
                createBlockedUsersListGUI();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });
        JButton friendReqs = new JButton("Friend Requests");
        friendReqs.setFont(new Font("Courier New", Font.PLAIN, 20));
        friendReqs.setBackground(new Color(0xD1AD82));
        friendReqs.setFocusPainted(false);
        friendReqs.setBorderPainted(false);
        friendReqs.setForeground(Color.WHITE);
        friendReqs.setOpaque(true);
        friendReqs.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                send("see friend requests");
                send(globalUsername);
                createFriendRequestsGUI();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });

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


    public static void createFriendRequestsGUI() {


        JFrame frame = new JFrame("Friend Requests");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(393, 852);
        frame.setLayout(new BorderLayout()); // One column, multiple rows
        frame.getContentPane().setBackground(Color.decode("#6A9490"));




        JLabel titleLabel = new JLabel("Incoming Friend Requests");
        titleLabel.setOpaque(true);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(100, 80, 20, 5));
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        titleLabel.setBackground(Color.decode("#6A9490"));


        frame.add(titleLabel, BorderLayout.NORTH);


        JPanel emptySpace = new JPanel();
        emptySpace.setSize(frame.getWidth(), 350);
        emptySpace.setBackground(Color.decode("#6A9490"));


        frame.getContentPane().add(emptySpace);


        //frame.getContentPane().add();




        //NEED TO ENSURE NUMFRIENDREQS IS SAME AS LENGTH OF REQUESTNAMES ARRAY


        ArrayList<String> requestNames = new ArrayList<>(); //usernames of all friend requests NEED TO GET SOMEHOW
        String requestUsername = get();
        while(!requestUsername.equals("END")) {
            requestNames.add(requestUsername);
            requestUsername = get();
        }
        JPanel reqs = new JPanel();


        reqs.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.weighty = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        int numFriendReqs = requestNames.size(); //NUMBER OF FRIEND REQS NEED TO GET SOMEHOW

        ArrayList<JPanel> requests = new ArrayList<>();


        for (int i = 0; i < numFriendReqs; i++) {


            JPanel currReq = new JPanel();
            currReq.setPreferredSize(new Dimension(frame.getContentPane().getWidth(), 30));
            currReq.setLayout(new BorderLayout());
            currReq.setBackground(Color.decode("#D9D9D9"));
            currReq.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 40));


            JLabel friendName = new JLabel(requestNames.get(i));
            friendName.setBackground(Color.decode("#6A9490"));


            JButton accept = new JButton();
            accept.setText("Accept");
            accept.setBackground(Color.decode("#6A9490"));
            accept.setPreferredSize(new Dimension(80, 20));
            accept.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    acceptRequest(friendName.getText());
                }
            });


            JButton reject = new JButton();
            reject.setText("Reject");
            reject.setBackground(Color.decode("#FF6961"));
            reject.setPreferredSize(new Dimension(80, 20));
            reject.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    rejectRequest(friendName.getText());
                }
            });


            JPanel buttons = new JPanel();
            buttons.setLayout(new BorderLayout());
            buttons.setBackground(Color.decode("#6A9490"));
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

        JButton back = new JButton();
        back.setText("Back");
        back.setBackground(Color.decode("#FF6961"));
        back.setPreferredSize(new Dimension(80, 20));
        back.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                send("empty");
                frame.dispose();
                homepage();
                frame.getContentPane().revalidate();
                frame.getContentPane().repaint();
            }
        });
        JPanel backButtons = new JPanel();
        backButtons.add(back);
        frame.add(reqs, BorderLayout.NORTH);
        frame.add(backButtons, BorderLayout.SOUTH);
        frame.setVisible(true);


    }




    public static void acceptRequest(String friendName) {
        send("accept");
        send(friendName);
        JOptionPane.showMessageDialog(frame, friendName+" Accepted", "Accepted", JOptionPane.INFORMATION_MESSAGE);
        frame.dispose();
        homepage();
        frame.getContentPane().revalidate();
        frame.getContentPane().repaint();
    }


    public static void rejectRequest(String friendName) {
        send("reject");
        send(friendName);
        JOptionPane.showMessageDialog(frame, friendName+" Rejected", "Rejected", JOptionPane.ERROR_MESSAGE);
        frame.dispose();
        homepage();
        frame.getContentPane().revalidate();
        frame.getContentPane().repaint();
    }




    public static void createFriendsListGUI() {



        send(globalUsername);
        frame = new JFrame("Friends List");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(393, 852);
        frame.setLayout(new BorderLayout()); // One column, multiple rows
        frame.getContentPane().setBackground(Color.decode("#6A9490"));




        JLabel titleLabel = new JLabel("Your Friends");
        titleLabel.setOpaque(true);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(100, 80, 20, 5));
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        titleLabel.setBackground(Color.decode("#6A9490"));


        frame.add(titleLabel, BorderLayout.NORTH);


        JPanel emptySpace = new JPanel();
        emptySpace.setSize(frame.getWidth(), 350);
        emptySpace.setBackground(Color.decode("#6A9490"));


        frame.getContentPane().add(emptySpace);


        //frame.getContentPane().add();




        //NEED TO ENSURE NUMFRIENDREQS IS SAME AS LENGTH OF REQUESTNAMES ARRAY


        ArrayList<String> requestNames = new ArrayList<>(); //usernames of all friend requests NEED TO GET SOMEHOW
        String friend = get();
        while(!friend.equals("END")) {
            requestNames.add(friend);
            friend = get();
        }
        JPanel reqs = new JPanel();


        reqs.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.weighty = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int numFriendReqs = requestNames.size(); //NUMBER OF FRIEND REQS NEED TO GET SOMEHOW


        ArrayList<JPanel> requests = new ArrayList<>();


        for (int i = 0; i < numFriendReqs; i++) {


            JPanel currReq = new JPanel();
            currReq.setPreferredSize(new Dimension(frame.getContentPane().getWidth(), 30));
            currReq.setLayout(new BorderLayout());
            currReq.setBackground(Color.decode("#D9D9D9"));
            currReq.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 40));


            JLabel friendName = new JLabel(requestNames.get(i));


            JButton accept = new JButton();
            accept.setText("View User");
            accept.setBackground(Color.decode("#6A9490"));
            accept.setPreferredSize(new Dimension(140, 20));
            accept.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    viewUser();
                }
            });




            JPanel buttons = new JPanel();
            buttons.setLayout(new BorderLayout());
            buttons.setBackground(Color.decode("#6A9490"));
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


        frame.add(reqs, BorderLayout.SOUTH);
        frame.setVisible(true);




    }


    public static void viewUser() {
        System.out.println("View Profile button clicked");
    }




    public static void createBlockedUsersListGUI() {
        JFrame frame = new JFrame("Blocked List");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(393, 852);
        frame.setLayout(new BorderLayout()); // One column, multiple rows
        frame.getContentPane().setBackground(Color.decode("#6A9490"));




        JLabel titleLabel = new JLabel("Blocked Users");
        titleLabel.setOpaque(true);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(100, 80, 20, 5));
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        titleLabel.setBackground(Color.decode("#6A9490"));


        frame.add(titleLabel, BorderLayout.NORTH);


        JPanel emptySpace = new JPanel();
        emptySpace.setSize(frame.getWidth(), 350);
        emptySpace.setBackground(Color.decode("#6A9490"));


        frame.getContentPane().add(emptySpace);


        //frame.getContentPane().add();




        //NEED TO ENSURE NUMFRIENDREQS IS SAME AS LENGTH OF REQUESTNAMES ARRAY


        ArrayList<String> blockedNames = new ArrayList<>(); //usernames of all friend requests NEED TO GET SOMEHOW
        String blockedName = get();
        while(!blockedName.equals("END")) {
            blockedNames.add(blockedName);
            blockedName = get();
        }

        JPanel blockedList = new JPanel();


        blockedList.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.weighty = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;


        int numFriendReqs = blockedNames.size(); //NUMBER OF FRIEND REQS NEED TO GET SOMEHOW


        ArrayList<JPanel> blockedPanels = new ArrayList<>();


        for (int i = 0; i < numFriendReqs; i++) {


            JPanel currBlocked = new JPanel();
            currBlocked.setPreferredSize(new Dimension(frame.getContentPane().getWidth(), 30));
            currBlocked.setLayout(new BorderLayout());
            currBlocked.setBackground(Color.decode("#D9D9D9"));
            currBlocked.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 40));


            JLabel friendName = new JLabel(blockedNames.get(i));


            JButton accept = new JButton();
            accept.setText("Unblock User");
            accept.setBackground(Color.decode("#6A9490"));
            accept.setPreferredSize(new Dimension(140, 20));
            accept.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    unblockUser();
                }
            });




            JPanel buttons = new JPanel();
            buttons.setLayout(new BorderLayout());
            buttons.setBackground(Color.decode("#6A9490"));
            buttons.add(accept, BorderLayout.WEST);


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


        frame.add(blockedList, BorderLayout.SOUTH);
        frame.setVisible(true);




    }




    public static void unblockUser() {
        System.out.println("unblock user pressed");
    }




    public static void friendOrBlockUsersGUI() {


        frame = new JFrame("User Search");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(393, 852);
        frame.setLayout(new BorderLayout()); // One column, multiple rows
        frame.getContentPane().setBackground(Color.decode("#6A9490"));


        JPanel header = new JPanel();
        header.setPreferredSize(new Dimension(frame.getContentPane().getWidth(), 150));
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(Color.decode("#6A9490"));


        JLabel titleLabel = new JLabel("Search For User");
        titleLabel.setOpaque(true);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(50, 75, 50, 0));
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 30));
        titleLabel.setBackground(Color.decode("#6A9490"));


        header.add(titleLabel);
        header.add(Box.createVerticalStrut(10));


        frame.add(header, BorderLayout.NORTH);

        ArrayList<String> searchedUsers = new ArrayList<>();//usernames of all friend requests NEED TO GET SOMEHOW
        JPanel buttons = new JPanel();
        buttons.setPreferredSize(new Dimension(200, 20));
        buttons.setLayout(new BoxLayout(buttons, BoxLayout.Y_AXIS));


        JTextField searchUsers = new JTextField();
        searchUsers.setMaximumSize(new Dimension(300, 30));
        searchUsers.setAlignmentX(Component.CENTER_ALIGNMENT);


        JButton enterSearch = new JButton("Search");
        enterSearch.setPreferredSize(new Dimension(150, 30));
        enterSearch.setMaximumSize(new Dimension(150, 30));
        enterSearch.setAlignmentX(Component.CENTER_ALIGNMENT);


        JButton cancelSearch = new JButton("Cancel Search");
        cancelSearch.setPreferredSize(new Dimension(150, 30));
        cancelSearch.setMaximumSize(new Dimension(150, 30));
        cancelSearch.setAlignmentX(Component.CENTER_ALIGNMENT);


        buttons.add(Box.createVerticalStrut(10));
        buttons.add(searchUsers);
        buttons.add(Box.createVerticalStrut(10));
        buttons.add(enterSearch);
        buttons.add(Box.createVerticalStrut(10));
        buttons.add(cancelSearch);


        frame.add(buttons, BorderLayout.CENTER);


        searchRes = refreshSearches("");


        scrPane = new JScrollPane(searchRes);
        scrPane.setPreferredSize(new Dimension(393, 500));
        frame.add(scrPane, BorderLayout.SOUTH);


        frame.setVisible(true);




        enterSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                send("search user");
                searchedString = searchUsers.getText();
                frame.remove(scrPane);
                searchRes = refreshSearches(searchedString);
                scrPane = new JScrollPane(searchRes);
                scrPane.setPreferredSize(new Dimension(393, 500));
                frame.add(scrPane, BorderLayout.SOUTH);
                frame.setVisible(true);
                refreshButton = false;
            }
        });

        cancelSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopSearch = true;
            }
        });
    }






    public static JPanel refreshSearches(String user) {
        ArrayList<String> searchedUsers = new ArrayList<>();
        System.out.println(user);
        send(user);
        String potentialUsers = get();
        while(!potentialUsers.equals("END")) {
            System.out.println(potentialUsers);
            searchedUsers.add(potentialUsers);
            potentialUsers = get();
        }

        ArrayList<JPanel> searchedResultsPanels = new ArrayList<>(); //NEED TO SET


        for (int i = 0; i < searchedUsers.size(); i++) {


            JLabel userName = new JLabel(searchedUsers.get(i));


            JButton addFriend = new JButton();
            addFriend.setText("Add Friend");
            addFriend.setBackground(Color.decode("#6A9490"));
            addFriend.setPreferredSize(new Dimension(100, 20));
            addFriend.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    addFriend(userName.getText());
                }
            });




            JButton blockUser = new JButton();
            blockUser.setText("Block");
            blockUser.setBackground(Color.decode("#FF6961"));
            blockUser.setPreferredSize(new Dimension(100, 20));
            blockUser.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    blockUser(userName.getText());
                }
            });


            JPanel currUserPanel = new JPanel();
            currUserPanel.setPreferredSize(new Dimension(393, 30));
            currUserPanel.setLayout(new BorderLayout());
            currUserPanel.setBackground(Color.decode("#D9D9D9"));
            currUserPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 40));


            JPanel buttons = new JPanel();
            buttons.setLayout(new BorderLayout());
            buttons.setBackground(Color.decode("#6A9490"));
            buttons.add(addFriend, BorderLayout.WEST);
            buttons.add(blockUser, BorderLayout.EAST);


            currUserPanel.add(userName, BorderLayout.WEST);
            currUserPanel.add(buttons, BorderLayout.EAST);
            searchedResultsPanels.add(currUserPanel);


        }


        JPanel searchResults = new JPanel();
        searchResults.setLayout(new GridBagLayout());


        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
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




    public static void addFriend(String toUsername) {
        send("friend request");
        send(globalUsername);
        send(toUsername);
        String reaction = get();
        if(reaction.equals("true")) {
            JOptionPane.showMessageDialog(null, "Friend Request Sent to " + toUsername);
        }else {
            JOptionPane.showMessageDialog(null, "Friend Request Failed");
        }
    }




    public static void searchEntered(String x) {
        System.out.println("Searched " + x);
    }


    public static void blockUser(String toUsername) {
        send("blocking user");
        send(globalUsername);
        send(toUsername);
        String reaction = get();
        if(reaction.equals("true")) {
            JOptionPane.showMessageDialog(null, "Friend Request Sent to " + toUsername);
        }else {
            JOptionPane.showMessageDialog(null, reaction);
        }
    }


    public static void messagingGUI(PrintWriter pw, BufferedReader bfr) {
        /*JFrame CREATION FOR MESSAGING*/

        //JFrame
        JFrame msgFrame = new JFrame();
        msgFrame.setTitle("Messaging");
        msgFrame.setSize(393, 852);
        msgFrame.setResizable(false);
        msgFrame.setLocationRelativeTo(null);
        msgFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        msgFrame.getContentPane().setBackground(new Color(0x667580));

        //HEADER JPanel
        msgHeader(msgFrame);

        //CONTENT/TXT MSG JPanel
        JPanel msgPanel = new JPanel();
        msgPanel.setSize(msgFrame.getContentPane().getSize());
        BoxLayout boxLayout = new BoxLayout(msgPanel, BoxLayout.Y_AXIS);
        msgPanel.setLayout(boxLayout);
        msgPanel.setBackground(new Color(0x667580));

        JLabel begin = new JLabel("Welcome to chat!");
        begin.setFont(new Font("Courier New", Font.PLAIN, 12));
        begin.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        begin.setAlignmentX(Component.CENTER_ALIGNMENT);
        begin.setForeground(Color.white);
        msgPanel.add(begin);

        JScrollPane scrollPane = new JScrollPane(msgPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setBackground(new Color(0x445369));

        msgFrame.getContentPane().add(scrollPane, BorderLayout.CENTER);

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
        msgFrame.getContentPane().add(footer, BorderLayout.SOUTH);
        msgFrame.setVisible(true);

        menuButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("menu");
                msgFrame.dispose();
            }
        });

        delete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String message = messageText.getText();
                pw.println("delete");
                pw.flush();
                pw.println(message);
                pw.flush();
                messageText.setText("");
            }
        });

        send.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String message = messageText.getText();
                //adds stuff to screen
                JLabel txt = new JLabel();
                txt.setText("<html> <div style=\"width: 280px;\">" + "Me: " + message + "<hr></div></html>");
                txt.setFont(new Font("Courier New", Font.PLAIN, 12));
                txt.setAlignmentX(Component.CENTER_ALIGNMENT);
                txt.setBackground(new Color(0x6A9490));
                txt.setForeground(Color.WHITE);
                txt.setOpaque(true);
                msgPanel.add(txt);

                scrollPane.updateUI();

                pw.println("send");
                pw.flush();
                pw.println(message);
                pw.flush();
                messageText.setText("");
            }
        });
    }

    public static void msgHeader(JFrame frame) {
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
        JLabel nameLabel = new JLabel("username");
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

        refresh.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //add code to reset the messaging file
                /*
                 * BufferedReader reader = new BufferedReader(new FileReader(DMFile));
                 * ArrayList<String> messages = new ArrayList<String>();
                 * String mess = reader.nextLine();
                 * while(mess != null) {
                 * messages.add(mess);
                 * mess = reader.nextLine();
                 * }
                 * //add editing to message in here so that sensitive information is removed and
                 * message can be displayed
                 *
                 * msgPanel.removeAll();
                 * msgPanel.revalidate(); //unsure what this does
                 *
                 * for(String m : messages) {
                 * JPanel lab = new JPanel();
                 * JLabel txt = new JLabel(m);
                 *
                 * }
                 * */
            }
        });

        //HEADING JPanel
        heading.setPreferredSize(new Dimension(383, 50));
        heading.setBackground(new Color(0x445369));
        /*END HEADING*/

        frame.getContentPane().add(heading, BorderLayout.NORTH);
    }

}