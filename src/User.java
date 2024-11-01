import java.util.ArrayList;
import java.io.*;

/**
 * User.java
 * <p>
 * A User class extending UserInterface.java that contains all the information that defines a user, along with the
 * ability for a user to send and delete messages
 * <p>
 * Purdue University - CS180 - Fall 2024
 *
 * @author Sabine Kanz
 * @version 10/31/2024
 */

public class User implements UserInterface{
    private ArrayList<User> friends; // an arraylist of friended Users
    private ArrayList<User> blocked; // an arraylist of blocked Users
    private ArrayList<User> peopleDMing; // an arraylist of Users with whom the current User has DM'd with
    private ArrayList<File> DMFiles; // a parallel arraylist of file names that correspond with Users the
    // the current User has previously DM'd
    private String username; // username of the User
    private String password; // password of the User
    //    private String pfpURL;
    private boolean verified; // a boolean stating whether a user is verified - true means verified, false means
    // unverified
    private boolean messageRestriction; //a boolean stating whether the user restricts messages to only friends or
    // allows all users to exchange DMs with current user. true means restricted to friends, false means everyone

    //default
    public User() {
        this.username = "";
        this.password = "";
        //these are not null to prevent NullPointerExceptions from throwing
        this.friends = new ArrayList<User>();
        this.blocked = new ArrayList<User>();
        this.peopleDMing = new ArrayList<User>();
        this.DMFiles = new ArrayList<File>();
        this.verified = false;
        this.messageRestriction = false;
    }

    public User(String username, String password, boolean verified, boolean messageRestriction) {
        this.username = username;
        this.password = password;
        this.verified = verified;
        this.messageRestriction = messageRestriction;
        this.friends = new ArrayList<User>();
        this.blocked = new ArrayList<User>();
        this.peopleDMing = new ArrayList<User>();
        this.DMFiles = new ArrayList<File>();
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean getVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }

    public boolean getMessageRestriction() {
        return messageRestriction;
    }

    public void setMessageRestriction(boolean messageRestriction) {
        this.messageRestriction = messageRestriction;
    }

    public boolean addFriend(User f, boolean repeat) {
        if ((friends == null || !friends.contains(f)) && !repeat) {
            friends.add(f);
            f.addFriend(this, true); // ASK: will this work?
            return true;
        } else if ((friends == null || !friends.contains(f)) && repeat) {
            friends.add(f); // stops from adding repeat friends, prevents constant loop
            return true;
        } else {
            return false;
        }
    }

    public boolean addFriend(User f) {
        if(friends == null || !friends.contains(f)) {
            friends.add(f);
            return f.addFriend(this, true);
        } else {
            return false;
        }
    }

    public boolean removeFriend(User f) { //Do I need to remove friend from other person too?
        return friends.remove(f);
    }

    public ArrayList<User> getFriends() {
        return friends;
    }

    public ArrayList<User> getBlocked() {
        return blocked;
    }

    public boolean addBlockedUser(User u) {
        friends.remove(u);
        if (blocked == null || !blocked.contains(u)) {
            blocked.add(u);
            return true;
        } else {
            return false; // already blocked
        }
    }

    public boolean removeBlockedUser(User u) {
        return blocked.remove(u);
    }

    public boolean sendMessage(Message message) { // TODO: Switch String to Message class
        //TODO: change so that I'm passing String version of method into txt file
        // check first if filename is alr created. If not, create one.
        int index = -1;
        File f;
        User toUser = message.getToUser();
        if(toUser.getMessageRestriction() && !toUser.isFriend(this) ||
                this.getMessageRestriction() && !this.isFriend(toUser)) {
            return false;
        }
        if(toUser.getBlocked().contains(this) || this.getBlocked().contains(toUser)) {
            return false;
        }
        if (peopleDMing.isEmpty() || !peopleDMing.contains(toUser)) {
            String filename = this.username + "&" + toUser.getUsername() + "-DMFile.txt";
            this.addPeopleDMing(toUser, filename);
            index = this.peopleDMing.size() - 1;
        } else {
            index = peopleDMing.indexOf(toUser);
        }
        f = DMFiles.get(index);
        //Now, we print the message toString to the filename
        try (PrintWriter pw = new PrintWriter(new FileOutputStream(f, true))) {
            pw.print(message);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteMessage(Message message) { //write in toString version, and then when you take it back, use String to Object method to check which Message is what
//        TODO: SWITCH STRING TO MESSAGE
//        ArrayList<Message> messages = new ArrayList<Message>();
        ArrayList<String> strMessages = new ArrayList<String>();
        File f;
        User toUser = message.getToUser();
        if (peopleDMing.isEmpty() || !peopleDMing.contains(toUser)) {
            return false;
        } else {
            f = DMFiles.get(peopleDMing.indexOf(toUser));
        }
        try (BufferedReader bfr = new BufferedReader(new FileReader(f))) {
            while (true) {
                String line = bfr.readLine();
                Message mess = null;

//                mess = mess.convertToMessage(line);
                //TODO: INSERT METHOD HERE FROM MESSAGE CLASS THAT CONVERTS toString TO MESSAGE OBJECT

                if (line == null) {
                    break;
                }
                strMessages.add(line);
            }
        } catch (IOException e) {
            System.out.println("IO exception");
            e.printStackTrace();
            return false;
        }
        if (strMessages.isEmpty()) {
            return false;
        }
        if (!strMessages.contains(message.toString())) {
            return false;
        } else {
            strMessages.remove(message.toString());
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(f))) { // I want this to overwrite
            for (String s : strMessages) {
                pw.print(s);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
        return true;

    }

    public ArrayList<User> getPeopleDMing() {
        return peopleDMing;
    }

    public ArrayList<File> getDMFiles() {
        return DMFiles;
    }

    public boolean addPeopleDMing(User u, String filename, boolean repeat) {
        if (u.getMessageRestriction() && (u.getFriends() == null || !u.isFriend(this)) ||
                this.getMessageRestriction() && (this.friends == null || !this.isFriend(u))) {
            //if they have a message restriction and aren't friends, return false
            return false;
        }
        if ((peopleDMing.isEmpty() || !peopleDMing.contains(u)) && !repeat) {
            peopleDMing.add(u);
            File f = new File(filename);
            DMFiles.add(f);
            u.addPeopleDMing(this, filename, true);
        } else if (peopleDMing.isEmpty() || !peopleDMing.contains(u)) {
            peopleDMing.add(u);
            File f = new File(filename);
            DMFiles.add(f);
        }
        return true;
    }

    //overloading
    public void addPeopleDMing(User u, String filename) {
        if (peopleDMing.isEmpty() || !peopleDMing.contains(u)) {
            peopleDMing.add(u);
            File f = new File(filename);
            DMFiles.add(f);
            u.addPeopleDMing(this, filename, true);
        }
    }

    public boolean isFriend(User u) {
        return friends.contains(u);
    }

    // 2 users are equal username, pass, verified, & messageRestriction are equal. Doesn't check any arrayLists
    public boolean equals(User u) {
        return this.username.equals(u.getUsername()) && this.password.equals(u.getPassword()) &&
                this.verified == u.getVerified() && this.messageRestriction == u.getMessageRestriction();
    }

    public String toString() { //TODO: What else should I add to display?
        return "User: " + this.username + ", " + this.password + ", verified = " + this.verified +
                ", messageRestriction = " + this.messageRestriction;
    }

    public static void main(String[] args) {
        User sam = new User("Samantha22", "12345", false, true);
        User steve = new User("stevarino", "password", true, false);
        User evil = new User("MotherGothel", "motherKnowsBest", true, false);
        User basic = new User();
        Message one = new TextMessage("wanna be friends??", evil, steve);
        System.out.println(evil.sendMessage(one));
        Message two = new TextMessage("YES", steve, evil);
        System.out.println(steve.sendMessage(two));
        System.out.println(evil.addFriend(steve));
        System.out.println("Evil friends: " + evil.getFriends());
        System.out.println(steve.getFriends());
        Message three = new TextMessage("you stink!", evil, steve);
        System.out.println(evil.sendMessage(three));
        System.out.println(evil.deleteMessage(three)); //not working, why
        Message four = new TextMessage("hello devil child", evil, sam);
        System.out.println(evil.sendMessage(four));
        System.out.println(sam.addBlockedUser(evil));
        System.out.println("Sam blocked: " + sam.getBlocked());
        System.out.println("Sam DM files: " + sam.getDMFiles());
    }
}