import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.*;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * MessageDatabaseTests.java
 * <p>
 * Runs test cases for MessageDatabaseTests.java
 * </p>
 *
 * <p>Purdue University -- CS18000 -- Fall 2024</p>
 *
 * @author Colleen Li
 * @version November 2, 2024
 */
public class MessageDatabaseTests {

    //instance variable of MessageDatabase class
    private MessageDatabase db;

    @Before
    public void setUp() throws Exception {
        try {
            //sets up userTextFile.txt with prewritten users
            File users = new File("userTestFile.txt");
            BufferedWriter writer =
                    new BufferedWriter(new FileWriter(users));
            writer.write("hungryPanda,blocked,user\n");
            writer.write("joyfulCaterpillar,active,friend\n");
            writer.write("sereneSong,active,user\n");
            writer.write("bassMusician,active,friend\n");
            writer.write("rainbowHedgehog,blocked,user\n");
            writer.write("wildflowers,active,friend\n");
            writer.write("tinyComputer,active,user\n");
            writer.close();

            //sets up chatTestFile.txt with prewritten chats
            File chats = new File("chatTestFile.txt");
            BufferedWriter writerTwo =
                    new BufferedWriter(new FileWriter(chats));
            writerTwo.write("hungryPanda,joyfulCaterpillar," +
                    "hungryPanda&joyfulCaterpillar-DMFile.txt\n");
            writerTwo.write("hungryPanda,sereneSong," +
                    "hungryPanda&sereneSong-DMFile.txt\n");
            writerTwo.write("hungryPanda,bassMusician," +
                    "hungryPanda&bassMusician-DMFile.txt\n");
            writerTwo.write("hungryPanda,rainbowHedgehog," +
                    "hungryPanda&rainbowHedgehog-DMFile.txt\n");
            writerTwo.write("hungryPanda,wildflowers," +
                    "hungryPanda&wildflowers-DMFile.txt\n");
            writerTwo.write("hungryPanda,tinyComputer," +
                    "hungryPanda&tinyComputer-DMFile.txt\n");
            writerTwo.close();

            File outputTestFile = new File
                    ("outputTestFile.txt");
        } catch (Exception e) {
            //if the [fileOfUsersIn] and [filesPerUserChatIn]
            // files were unable to be created
            System.out.println("set up failed");
        }

        //creates MessageDatabase object
        db = new MessageDatabase("userTestFile.txt",
                "chatTestFile.txt", "outputTestFile.txt");
    }

    //checks to see if readAllUsers() works
    // correctly through "userTestFile.txt"
    @Test(timeout = 1000)
    public void testReadAllUsers() {
        boolean res = db.readAllUsers();
        assertTrue(res);
    }

    //checks to see if readAllFilesPerUserChat() works
    // correctly through "chatTestFile.txt"
    @Test(timeout = 1000)
    public void testReadAllFilesPerUserChat() {
        boolean res = db.readFilesPerUserChat();
        assertTrue(res);
    }


    //tests sendToUserOnly() sends message to
    //users only who are not blocked
    @Test(timeout = 1000)
    public void testSendToUsersOnly() {
        //reads users and chats from the files passed through constructor
        boolean users = db.readAllUsers();
        boolean chats = db.readFilesPerUserChat();
        boolean res = db.sendToUsersOnly("hello");
        String output = "";

        //checks that the output into chat txt file is correct
        try {
            FileReader fr = new FileReader
                    ("hungryPanda&sereneSong-DMFile.txt");
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while (line != null) {
                output += line;
                line = br.readLine();
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        //checks the boolean is correct
        //checks that the text output into txt file is correct
        assertEquals("hello", output);
        assertTrue(res);
    }

    //tests that message is sent to friends only
    @Test(timeout = 1000)
    public void testSendToFriendsOnly() {
        //reads users and chats from the files passed through constructor
        boolean users = db.readAllUsers();
        boolean chats = db.readFilesPerUserChat();
        boolean res = db.sendToFriendsOnly("you're the best");
        String output = "";

        //checks that the output into chat txt file is correct
        try {
            FileReader fr = new FileReader
                    ("hungryPanda&wildflowers-DMFile.txt");
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while (line != null) {
                output += line;
                line = br.readLine();
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        //checks the boolean is correct
        //checks that the text output into txt file is correct
        assertEquals("you're the best", output);
        assertTrue(res);
    }

    //tests that the message is sent to all that are not blocked
    @Test(timeout = 1000)
    public void testSendToAll() {
        //reads users and chats from the files passed through constructor
        boolean users = db.readAllUsers();
        boolean chats = db.readFilesPerUserChat();
        boolean res = db.sendToAll("tomorrow is a great day");
        String output = "";

        //checks that the output into chat txt file is correct
        try {
            FileReader fr = new FileReader
                    ("hungryPanda&bassMusician-DMFile.txt");
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            while (line != null) {
                output += line;
                line = br.readLine();
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        //checks the boolean is correct
        //checks that the text output into txt file is correct
        assertEquals("tomorrow is a great day", output);
        assertTrue(res);
    }

    //tests if findChat(User user) returns the right txt file with User user
    @Test(timeout = 1000)
    public void testFindChat() {
        //reads users and chats from the files passed through constructor
        boolean users = db.readAllUsers();
        boolean chats = db.readFilesPerUserChat();
        String res = db.findChat(new User("wildflowers",
                "flowersAreAwesome", false, false));

        //checks that the correct file is found
        assertEquals("hungryPanda&wildflowers-DMFile.txt", res);
    }

    //tests that chat with User user is created
    @Test(timeout = 1000)
    public void testCreateChat() {
        //reads users and chats from the files passed through constructor
        boolean users = db.readAllUsers();
        boolean chats = db.readFilesPerUserChat();
        String output = "";

        boolean res = db.createChat(new User("bennyfankie",
                "benfrankkite", true, false));

        try {
            FileReader fr = new FileReader("chatTestFile.txt");
            BufferedReader br = new BufferedReader(fr);

            String line = br.readLine();
            while (line != null) {
                output += line + "\n";
                line = br.readLine();
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Failed to Create Chat");
        }

        //checks that the correct chat file txt was created
        //checks boolean returned from method
        assertEquals("hungryPanda,joyfulCaterpillar," +
                        "hungryPanda&joyfulCaterpillar-DMFile.txt\n" +
                        "hungryPanda,sereneSong," +
                        "hungryPanda&sereneSong-DMFile.txt\n" +
                        "hungryPanda,bassMusician," +
                        "hungryPanda&bassMusician-DMFile.txt\n" +
                        "hungryPanda,rainbowHedgehog," +
                        "hungryPanda&rainbowHedgehog-DMFile.txt\n" +
                        "hungryPanda,wildflowers," +
                        "hungryPanda&wildflowers-DMFile.txt\n" +
                        "hungryPanda,tinyComputer," +
                        "hungryPanda&tinyComputer-DMFile.txt\n" +
                        "hungryPanda,bennyfankie," +
                        "hungryPanda&bennyfankie-DMFile.txt\n",
                output);
        assertTrue(res);
    }

    //tests that the chat with User user is deleted
    @Test(timeout = 1000)
    public void testDeleteChat() {
        //reads users and chats from the files passed through constructor
        boolean users = db.readAllUsers();
        boolean chats = db.readFilesPerUserChat();
        boolean res = db.deleteChat(new User("wildflowers",
                "flowersAreAwesome", false, false));

        //checks boolean from method
        assertTrue(res);
    }

    //tests that readChat reads the correct chat and contains the right msgs
    @Test(timeout = 1000)
    public void testReadChat() {
        //reads users and chats from the files passed through constructor
        boolean users = db.readAllUsers();
        boolean chats = db.readFilesPerUserChat();
        boolean res = db.readChat(new User("wildflowers",
                "flowersAreAwesome", false, false));
        String output = "";

        //reads outputTestFile.txt to read the chat between the two users
        try {
            FileReader fr = new FileReader("outputTestFile.txt");
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();

            while (line != null) {
                output += line;
                line = br.readLine();
            }

            br.close();
        } catch (Exception e) {
            System.out.println("Failed to Read Chat");
        }

        //checks that the output read from txt file is correct
        //checks boolean from method is correct
        assertEquals("tomorrow is a great day", output);
        assertTrue(res);

    }

}
