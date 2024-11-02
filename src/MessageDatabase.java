import java.io.*;
import java.util.ArrayList;

/**
 * MessageDatabase.java
 * Class that contains chats and message functions for all chats
 *
 * @author Colleen Li
 * @version October 30, 2024
 *
 */

//implements MessageDatabaseInterace
public abstract class MessageDatabase implements MessageDatabaseInterface { //REMOVE ABSTRACT, JUST PUT THERE CAUSE CODE WASNT WORKING

    /***** Instantiates variables *****/
    //text file of every user
    private String fileOfUsersIn;
    //ArrayList containing every user
    ArrayList<String> userArrayList;
    //text file of txt file names corresponding to a chat
    private String filesPerUserChatIn;
    //ArrayList containing txt file names corresponding to chat
    ArrayList<String> chatArrayList;
    //file to output into
    private String outputOfChat;

    /***** Constructor *****/

    public MessageDatabase(String fileOfUsersIn, String filesPerUserChatIn, String outputOfChat) {
        this.fileOfUsersIn = fileOfUsersIn;
        this.filesPerUserChatIn = filesPerUserChatIn;
        this.outputOfChat = outputOfChat;
    }

    /***** METHODS *****/

    //reads fileOfUsers text file
    public boolean readAllUsers(){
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
            }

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
                chatArrayList.add(line);
            }

        } catch (Exception e) {
            //catches exception if chat is not found in file
            //catches exception if file of chats does not exist
            System.out.println("Chat not found");
            return false;
        }

        //if all chats are added into ArrayList
        return true;
    }

}