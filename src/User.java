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

public class User implements UserInterface {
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
        this.friends = null;
        this.blocked = null;
        this.peopleDMing = null;
        this.DMFiles = null;
        this.verified = false;
        this.messageRestriction = false;
    }

    public User(String username, String password, boolean verified, boolean messageRestriction) {
        this.username = username;
        this.password = password;
        this.verified = verified;
        this.messageRestriction = messageRestriction;
        ArrayList<User> friends = new ArrayList<User>();
        ArrayList<User> blocked = new ArrayList<User>();
        ArrayList<User> peopleDMing = new ArrayList<User>();
        ArrayList<File> DMFiles = new ArrayList<File>();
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
        if (!friends.contains(f) && !repeat) {
            friends.add(f);
            f.addFriend(this, true); // ASK: will this work?
            return true;
        } else if (!friends.contains(f) && repeat) {
            friends.add(f); // stops from adding repeat friends, prevents constant loop
            return true;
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
        if (!blocked.contains(u)) {
            blocked.add(u);
            return true;
        } else {
            return false; // already blocked
        }
    }

    public boolean removeBlockedUser(User u) {
        return blocked.remove(u);
    }

    public boolean sendMessage(String message, User toUser) { // TODO: Switch String to Message class
        // check first if filename is alr created. If not, create one.
        int index = -1;
        File f;
        if(!peopleDMing.contains(toUser)) {
            String filename = this.username + "-" + toUser.getUsername();
            this.addPeopleDMing(toUser, filename);
            index = this.peopleDMing.size() -1;
        } else {
            index = peopleDMing.indexOf(toUser);
        }
        f = DMFiles.get(index);
        //Now, we print the message to the filename
        try(PrintWriter pw = new PrintWriter(new FileOutputStream(f, true))) {
            pw.write(message);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteMessage(String message, User toUser) {
        //TODO: FINISH THIS!
        ArrayList<String> messages = new ArrayList<String>(); //TODO: change to message class
        File f;
        if(!peopleDMing.contains(toUser)) {
            return false;
        } else {
            f = DMFiles.get(peopleDMing.indexOf(toUser));
        }
        try(BufferedReader bfr = new BufferedReader(new FileReader(f))){
            while(true) {
                String line = bfr.readLine();
                if(line == null) {
                    break;
                }
                messages.add(line);
            }
        } catch (IOException e) {
            return false;
        }
        if(messages.isEmpty()) {
            return false;
        }
        if(!messages.contains(message)) {
            return false;
        } else {
            messages.remove(message);
        }
        try(PrintWriter pw = new PrintWriter(new FileWriter(f))){ // I want this to overwrite
            for(String s : messages) {
                pw.write(s);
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

    public void addPeopleDMing(User u, String filename, boolean repeat) {
        if (!peopleDMing.contains(u) && !repeat) {
            peopleDMing.add(u);
            File f = new File(filename);
            DMFiles.add(f);
            u.addPeopleDMing(this, filename, true);
        } else if (!peopleDMing.contains(u)) {
            peopleDMing.add(u);
            File f = new File(filename);
            DMFiles.add(f);
        }
    }

    //overloading
    public void addPeopleDMing(User u, String filename) {
        if (!peopleDMing.contains(u)) {
            peopleDMing.add(u);
            File f = new File(filename);
            DMFiles.add(f);
            u.addPeopleDMing(this, filename, true);
        }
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
}