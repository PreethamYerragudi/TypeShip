import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.net.Socket;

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
                    System.out.println("works");
                    frame.dispose();
                    messagingGUI(pw, bfr);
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
                if (Boolean.parseBoolean(get())) {
                    System.out.println("works");
                    frame.dispose();
                    logInPage();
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
