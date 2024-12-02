import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ClientGUI {
    static JButton delete; // a button to signal that the user wishes to delete the message
    static JButton send; // a button to signal that the user wishes to send a message
    static JTextField messageText; // a text field where the user enters text for a message
    public static void messagingGUI() {
        /*JPANEL CREATION FOR MESSAGING*/
        JFrame msgFrame = new JFrame();

        msgFrame.setTitle("Messaging");

        msgFrame.setSize(393, 852);
        msgFrame.setLocationRelativeTo(null);
        msgFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        msgFrame.setVisible(true);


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

        msgFrame.add(footer, BorderLayout.SOUTH);

        delete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String message = messageText.getText();
                System.out.println("delete");
//                pw.flush();
                System.out.println(message);
//                pw.flush();
                messageText.setText("");
            }
        });

        send.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String message = messageText.getText();
                System.out.println("send");
//                pw.flush();
                System.out.println(message);
//                pw.flush();
                messageText.setText("");
            }
        });
    }
}
