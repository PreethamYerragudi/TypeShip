import java.io.*;
import java.util.ArrayList;

/**
 * MessageDatabase.java
 * Class that contains chats and
 * message functions for all chats
 *
 * @author Colleen Li
 * @version October 30, 2024
 */

//implements MessageDatabaseInterface
public class MessageDatabase implements
        MessageDatabaseInterface {

    //ArrayList containing every user
    static ArrayList<String> userArrayList = new ArrayList<>();
    //ArrayList containing txt file names corresponding to chat
    static ArrayList<String> chatArrayList = new ArrayList<>();
    /***** Instantiates variables *****/
    //text file of every user
    private static String fileOfUsersIn;
    //text file of txt file names corresponding to a chat
    private static String filesPerUserChatIn;
    //file to output into
    private static String outputOfChat;

    Object gatekeeper = new Object();


    /***** Constructor *****/

    public MessageDatabase(String fileOfUsersIn,
                           String filesPerUserChatIn, String outputOfChat) {
        MessageDatabase.fileOfUsersIn = fileOfUsersIn;
        MessageDatabase.filesPerUserChatIn = filesPerUserChatIn;
        MessageDatabase.outputOfChat = outputOfChat;
        userArrayList = new ArrayList<>();
        chatArrayList = new ArrayList<>();
    }

    /***** METHODS *****/

    public static ArrayList<String> getUserArrayList() {
        return userArrayList;
    }

    public static ArrayList<String> getChatArrayList() {
        return chatArrayList;
    }

    //reads fileOfUsers text file
    public boolean readAllUsers() {
        try {
            //reading files
            File file = new File(fileOfUsersIn);
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            //reading next line of the users file
            String line = br.readLine();

            //while there is another user in the file of Users
            while (line != null) {
                //adds user to ArrayList
                userArrayList.add(line);
                line = br.readLine();
            }

            br.close();

        } catch (Exception e) {
            //catches exception if user is not found in file
            //catches exception if file of users does not exist
            System.out.println("User not found");
            return false;
        }

        //if all users are added into the ArrayList
        return true;
    }

    //reads text file names corresponding to chats
    public boolean readFilesPerUserChat() {
        try {
            //reading files
            File file = new File(filesPerUserChatIn);
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            //reading next line of the chat files
            String line = br.readLine();

            //while there is another chat in the file of txt files
            while (line != null) {
                //adds chatInfo to ArrayList
                chatArrayList.add(line);
                line = br.readLine();
            }

            br.close();

        } catch (Exception e) {
            //catches exception if chat is not found in file
            //catches exception if file of chats does not exist
            System.out.println("Chat not found");
            return false;
        }

        //if all chats are added into ArrayList
        return true;
    }

    //sends a String message to users only
    //blocked users are skipped
    public boolean sendToUsersOnly(String message) {
        //traverse through user ArrayList
        for (int i = 0; i < userArrayList.size(); i++) {
            String[] userArray = userArrayList.get(i).split(",");
            String status = userArray[1];
            String relationship = userArray[2];

            //finds all users who are active (not blocked)
            if (status.equals("active") && relationship.equals("user")) {
                //goes through chat ArrayList to access each txtFile of chat
                String[] chatArray = chatArrayList.get(i - 1).split(",");
                String txtFile = chatArray[2];

                try {
                    //writes message into the txtFile of chat
                    File file = new File(txtFile);
                    FileWriter fw = new FileWriter(file);
                    BufferedWriter bw = new BufferedWriter(fw);

                    synchronized (gatekeeper) {
                        bw.write(message + "\n");
                    }
                    //closes writer
                    bw.close();
                } catch (Exception e) {
                    //if exception is caught and message can't be sent
                    System.out.println("Message Send Failure");
                    return false;
                }
            }
        }
        return true;
    }

    //sends a String message to friends only
    //friends are never blocked
    public boolean sendToFriendsOnly(String message) {
        //traverse through user ArrayList
        for (int i = 0; i < userArrayList.size(); i++) {
            String[] userArray = userArrayList.get(i).split(",");
            String status = userArray[1];
            String relationship = userArray[2];

            //finds all friends
            if (status.equals("active") && relationship.equals("friend")) {
                //goes through chat ArrayList to access each txtFile of chat
                String[] chatArray = chatArrayList.get(i - 1).split(",");
                String txtFile = chatArray[2];

                try {
                    //writes message into txtFile of chat
                    File file = new File(txtFile);
                    FileWriter fw = new FileWriter(file);
                    BufferedWriter bw = new BufferedWriter(fw);
                    synchronized (gatekeeper) {
                        bw.write(message + "\n");
                    }
                    //closes writer
                    bw.close();
                } catch (Exception e) {
                    //if exception is caught and message can't be sent
                    System.out.println("Message Send Failure");
                    return false;
                }

            }
        }
        return true;
    }

    //sends String message to all users and friends
    //skips blocked users
    public boolean sendToAll(String message) {
        //traverse through user ArrayList
        for (int i = 0; i < userArrayList.size(); i++) {
            String[] userArray = userArrayList.get(i).split(",");
            String status = userArray[1];

            //finds all not blocked users
            if (status.equals("active")) {
                //goes through chat ArrayList to access each txtFile of chat
                String[] chatArray = chatArrayList.get(i - 1).split(",");
                String txtFile = chatArray[2];

                try {
                    //writes message into txtFile of chat
                    File file = new File(txtFile);
                    FileWriter fw = new FileWriter(file);
                    BufferedWriter bw = new BufferedWriter(fw);

                    synchronized (gatekeeper) {
                        bw.write(message + "\n");
                    }
                    //closes writer
                    bw.close();
                } catch (Exception e) {
                    //if exception is caught and message can't be sent
                    System.out.println("Message Send Failure");
                    return false;
                }
            }
        }
        return true;
    }

    //finds the user's chat with User user
    public String findChat(User user) {
        //traverse through chat ArrayList
        for (int i = 0; i < chatArrayList.size(); i++) {
            String[] chatArray = chatArrayList.get(i).split(",");
            String toUser = chatArray[1];
            String txtFile = chatArray[2];

            //checks if toUser is username
            if (toUser.equals(user.getUsername())) {
                return txtFile;
            }
        }
        return "Chat not found";
    }

    public static String findChat(User fromUser, User toUser) {
        //traverse through chat ArrayList
        ArrayList<User> currMessages = fromUser.getPeopleDming();
        File f = null;
        for (int i = 0; i < currMessages.size(); i++) {
            if (currMessages.get(i).getUsername().equals(toUser.getUsername())) {
                f = fromUser.getDmFiles().get(i);
                break;
            }
        }
        if (f != null) {
            return f.getName();
        }
        return "Chat not found";
    }

    //creates and starts a new chat with User user
    public boolean createChat(User user) {
        //traverse through chat ArrayList
        for (int i = 0; i < chatArrayList.size(); i++) {
            String[] chatArray = chatArrayList.get(i).split(",");
            String toUser = chatArray[1];

            //checks if the chat with user already exists
            if (toUser.equals(user.getUsername())) {
                System.out.println("Chat already exists");
                return false;
            }
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(filesPerUserChatIn, true))) {
            //continues if chat with User username does not already exist
            String[] chatArray = chatArrayList.get(0).split(","); //chatArrayList.getFirst().split(",");
            String currentUser = chatArray[0];

            //writes new chat info into chats txt
            String newChattxt = currentUser + "&" + user.getUsername() + "-DMFile.txt";

            synchronized (gatekeeper) {
                pw.append(currentUser + "," + user.getUsername() + "," + newChattxt);
            }

            //adds to ArrayList
            chatArrayList.add(currentUser + "," + user.getUsername() + "," + newChattxt);
        } catch (Exception e) {
            System.out.println("Failed to Create Chat");
            return false;
        }
        return true;
    }

    //deletes the chat with User user
    public boolean deleteChat(User user) {
        //traverse through chat ArrayList
        for (int i = 0; i < chatArrayList.size(); i++) {
            String[] chatArray = chatArrayList.get(i).split(",");
            String toUser = chatArray[1];

            //removes User username from chat ArrayList
            // and user ArrayList if it exists
            if (toUser.equals(user.getUsername())) {
                chatArrayList.remove(i);
                userArrayList.remove(i);
                i--;
            }
        }

        //deleting user from user txt file
        try {
            //make copy of user txt file
            BufferedWriter bw = new BufferedWriter(
                    new FileWriter("copyOfUsersTxt.txt"));
            BufferedReader br = new BufferedReader(
                    new FileReader(fileOfUsersIn));

            String line = br.readLine();
            synchronized (gatekeeper) {
                while (line != null) {
                    String[] arrOfLine = line.split(",");
                    String toUser2 = arrOfLine[0];
                    if (!(toUser2.equals(user.getUsername()))) {
                        bw.write(line + "\n");
                    }
                    line = br.readLine();
                }
            }

            bw.close();
            br.close();

            //clearing original file
            PrintWriter writer = new PrintWriter(fileOfUsersIn);
            writer.print("");
            writer.close();

            //writing new content without user into original file
            BufferedWriter bw2 = new BufferedWriter(
                    new FileWriter(fileOfUsersIn));
            BufferedReader br2 = new BufferedReader(
                    new FileReader("copyOfUsersTxt.txt"));

            synchronized (gatekeeper) {
                String line2 = br2.readLine();
                while (line2 != null) {
                    bw2.write(line2 + "\n");
                    line2 = br2.readLine();
                }
            }

            bw2.close();
            br2.close();

        } catch (Exception e) {
            System.out.println("Failed to Delete Chat");
            return false;
        }

        //deleting user from chat txt file
        try {
            //make copy of chat txt file
            BufferedWriter bw = new BufferedWriter(
                    new FileWriter("copyOfChatTxt.txt"));
            BufferedReader br = new BufferedReader(
                    new FileReader(filesPerUserChatIn));

            String line = br.readLine();

            synchronized (gatekeeper) {
                while (line != null) {
                    String[] arrOfLine = line.split(",");
                    String toUser2 = arrOfLine[1];
                    if (!toUser2.equals(user.getUsername())) {
                        bw.write(line + "\n");
                    }
                    line = br.readLine();
                }
            }

            bw.close();
            br.close();

            //clearing original file
            PrintWriter writer = new PrintWriter(filesPerUserChatIn);
            writer.print("");
            writer.close();

            //writing new content without user into original file
            BufferedWriter bw2 = new BufferedWriter(
                    new FileWriter(filesPerUserChatIn));
            BufferedReader br2 = new BufferedReader(
                    new FileReader("copyOfChatTxt.txt"));
            synchronized (gatekeeper) {
                String line2 = br2.readLine();

                while (line2 != null) {
                    bw2.write(line2 + "\n");
                    line2 = br2.readLine();
                }
            }

            bw2.close();
            br2.close();

        } catch (Exception e) {
            System.out.println("Failed to Delete Chat");
            return false;
        }

        return true;
    }

    //reads the chat with a specific user
    public boolean readChat(User user) {
        try {
            //read the chat
            String txtFile = findChat(user);
            File file = new File(txtFile);
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            FileWriter fw = new FileWriter(outputOfChat);
            BufferedWriter bw = new BufferedWriter(fw);

            synchronized (gatekeeper) {
                String line = br.readLine();

                //write the chat into outputOfChat
                while (line != null) {
                    bw.write(line + "\n");
                    line = br.readLine();
                }
            }

            br.close();
            bw.close();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to Read Chat");
            return false;
        }

        return true;
    }
}