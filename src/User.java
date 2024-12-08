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

public class User implements UserInterface, Serializable {
    private final ArrayList<User> friends; // an arraylist of friended Users
    private final ArrayList<User> friendRequests;
    private final ArrayList<User> blocked; // an arraylist of blocked Users
    private final ArrayList<User> peopleDming; // an arraylist of Users with whom the current User has Dm'd with
    private final ArrayList<File> dmFiles; // a parallel arraylist of file names that correspond with Users the
    // the current User has previously Dm'd
    private String username; // username of the User
    private String password; // password of the User
    private String pfpLocation; // holds location to where photo for profile photo is stored
    private boolean verified; // a boolean stating whether a user is verified - true means verified, false means
    // unverified
    private boolean messageRestriction; // a boolean stating whether the user restricts messages to only friends or
    // allows all users to exchange Dms with current user. true means restricted to friends, false means everyone

    //default constructor
    public User() {
        this.username = "";
        this.password = "";
        //these are not null to prevent NullPointerExceptions from throwing
        this.friends = new ArrayList<User>();
        this.blocked = new ArrayList<User>();
        this.peopleDming = new ArrayList<User>();
        this.dmFiles = new ArrayList<File>();
        this.friendRequests = new ArrayList<>();
        this.verified = false;
        this.messageRestriction = false;
        this.pfpLocation = null;
    }

    // contructor
    // @parameters String username is username of User, String password is password of user, 
    // boolean verified is whether or not user is verified, boolean messageRestriction is 
    // whether or not user has a messageRestriction
    public User(String username, String password, boolean verified, boolean messageRestriction) {
        this.username = username;
        this.password = password;
        this.verified = verified;
        this.messageRestriction = messageRestriction;
        this.friends = new ArrayList<User>();
        this.blocked = new ArrayList<User>();
        this.peopleDming = new ArrayList<User>();
        this.dmFiles = new ArrayList<File>();
        this.friendRequests = new ArrayList<>();
        this.pfpLocation = null;
    }

    // constructor
    // @parameters String username is username of User, String password is password of user
    // everything else is set to default value
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.verified = false;
        this.messageRestriction = false;
        this.friends = new ArrayList<User>();
        this.blocked = new ArrayList<User>();
        this.peopleDming = new ArrayList<User>();
        this.dmFiles = new ArrayList<File>();
        this.friendRequests = new ArrayList<>();
        this.pfpLocation = null;
    }

    // returns username
    public String getUsername() {
        return this.username;
    }

    // sets username to String parameter
    public void setUsername(String username) {
        this.username = username;
    }

    // returns password
    public String getPassword() {
        return this.password;
    }

    // sets password to String parameter
    public void setPassword(String password) {
        this.password = password;
    }

    // returns verification status
    public boolean getVerified() {
        return verified;
    }

    // sets verification status
    public void setVerified(boolean verified) {
        this.verified = verified;
    }

    // returns messageRestriction
    public boolean getMessageRestriction() {
        return messageRestriction;
    }

    // sets messageRestriction to boolean parameter
    public void setMessageRestriction(boolean messageRestriction) {
        this.messageRestriction = messageRestriction;
    }

    // returns pfpLocation
    public String getPfpLocation() {
        return pfpLocation;
    }

    // sets pfpLocation
    public void setPfpLocation(String pfpLocation) {
        this.pfpLocation = pfpLocation;
    }

    public ArrayList<User> getFriendRequests() {
        return this.friendRequests;
    }

    public boolean addFriendRequest(User user) {
        if (!this.friendRequests.contains(user) && !this.friends.contains(user)) {
            this.friendRequests.add(user);
            blocked.remove(user);
            return true;
        } else {
            return false;
        }
    }

    public boolean sendFriendRequest(User user) {
        return user.addFriendRequest(this);
    }

    // adds User f to current user's friends list, and adds current user to User f's friends list automatically
    // returns boolean based on whether method was successful or not, will return false if user f has been blocked
    // repeat parameter is utilized to prevent users constantly being added back and forth
    public boolean addFriend(User f, boolean repeat) {
        if (blocked.contains(f)) {
            return false;
        }
        if (!friends.contains(f) && !repeat) {
            friends.add(f);
            this.removeFriendRequest(f.username);
            f.addFriend(this, true);
            return true;
        } else if (!friends.contains(f) && repeat) {
            friends.add(f); // stops from adding repeat friends, prevents constant loop
            this.removeFriendRequest(f.username);
            return true;
        } else {
            return false;
        }
    }

    // overloaded method that simplifies usage of method so that programmers don't have to worry about the boolean
    public boolean addFriend(User f) {
        if (!friends.contains(f)) {
            friends.add(f);
            this.removeFriendRequest(f.username);
            return f.addFriend(this, true);
        } else {
            return false;
        }
    }

    // removes User f from friends ArrayList
    public boolean removeFriend(User f) { //Do I need to remove friend from other person too?
        return friends.remove(f);
    }

    // returns friends ArrayList
    public ArrayList<User> getFriends() {
        return friends;
    }

    // returns blockedUsers ArrayList
    public ArrayList<User> getBlocked() {
        return blocked;
    }

    // adds User u to the blocked ArrayList. returns true if successful, false otherwise. Automatically removes
    // User u from friends list if friends list contains user U
    public boolean addBlockedUser(User u) {
        if (friends != null) {
            friends.remove(u);
        }
        if (!blocked.contains(u)) {
            blocked.add(u);
            return true;
        } else {
            return false; // already blocked
        }
    }

    // removes user from blocked ArrayList. returns true if successful
    public boolean removeBlockedUser(User u) {
        return blocked.remove(u);
    }

    public boolean removeFriendRequest(String friendUsername) {
        for (int i = 0; i < friendRequests.size(); i++) {
            if (friendRequests.get(i).getUsername().equals(friendUsername)) {
                friendRequests.remove(i);
                return true;
            }
        }
        return false;
    }

    // this sends Message message parameter to the toUser and writes it into the Dm File. returns true if successful
    public boolean senDmessage(Message message) {
        int index = -1;
        File f;
        User toUser = message.getToUser();
        // checking based on messageRestriction if users can even send messages to each other
        if (toUser.getMessageRestriction() && !toUser.isFriend(this) ||
                this.getMessageRestriction() && !this.isFriend(toUser)) {
            return false;
        }
        // checking if the users are blocked
        if (toUser.getBlocked().contains(this) || this.getBlocked().contains(toUser)) {
            return false;
        }
        //checking if a filename already exists for these users (so if they've previously Dm'd)
        if (peopleDming.isEmpty() || !peopleDming.contains(toUser)) {
            String filename = this.username + "&" + toUser.getUsername() + "-DmFile.txt";
            this.addPeopleDming(toUser, filename);
            index = this.peopleDming.size() - 1;
        } else {
            index = peopleDming.indexOf(toUser);
        }
        // sets the Dm file
        f = dmFiles.get(index);
        System.out.println(f.getAbsolutePath());
        //Now, we print the message toString to the filename
        try (PrintWriter pw = new PrintWriter(new FileOutputStream(f, true))) {
            pw.println(message);
            pw.flush();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    // removes a message from the Dm File. returns true if successful
    public boolean deleteMessage(Message message) {
        ArrayList<Message> messages = new ArrayList<Message>();
        File f;
        User toUser = message.getToUser();
        // if they have never Dm'd before (so message is non-existent), return false
        if (peopleDming.isEmpty() || !peopleDming.contains(toUser)) {
            return false;
        } else {
            f = dmFiles.get(peopleDming.indexOf(toUser));
        }
        // reading messages from Dm file
        try (BufferedReader bfr = new BufferedReader(new FileReader(f))) {
            while (true) {
                String line = bfr.readLine();
                Message mess;
                if (line == null) {
                    break;
                }
                mess = Message.convertToMessage(line); //converts from toString to Message object
                messages.add(mess);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
        //if there was nothing in the file, return false
        if (messages.isEmpty()) {
            return false;
        }
        //if the ArrayList doesn't have the message (so if the message never existed in the file) return false
        if (!messages.contains(message)) {
            return false;
        } else {
            messages.remove(message);
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(f))) { // overwrites what is already in the file
            for (Message m : messages) {
                pw.println(m);
                pw.flush();
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
        return true;

    }

    // returns ArrayList of who current user is Dming
    public ArrayList<User> getPeopleDming() {
        return peopleDming;
    }

    // returns ArrayList of the user files
    public ArrayList<File> getDmFiles() {
        return dmFiles;
    }

    // adds User u to the peopleDming ArrayList. Additionally, adds the filename to the parallel ArrayList DmFiles.
    // returns true if successful. The repeat parameter is to break any constant loops of adding users repeatedly
    // into the respective friends ArrayLists
    public boolean addPeopleDming(User u, String filename, boolean repeat) {
        if (u.getMessageRestriction() && (u.getFriends() == null || !u.isFriend(this)) ||
                this.getMessageRestriction() && (this.friends == null || !this.isFriend(u))) {
            //if they have a message restriction and aren't friends, return false
            return false;
        }
        // if they have never Dmed before, add this user
        if ((peopleDming.isEmpty() || !peopleDming.contains(u)) && !repeat) {
            peopleDming.add(u);
            File f = new File(filename);
            dmFiles.add(f);
            u.addPeopleDming(this, filename, true);
        } else if (peopleDming.isEmpty() || !peopleDming.contains(u)) {
            peopleDming.add(u);
            File f = new File(filename);
            dmFiles.add(f);
        }
        return true;
    }

    //overloaded method for the addPeopleDming, decreases complexity for the programmer so that they do not need to
    // remember whether this is a repeat addition or not
    public void addPeopleDming(User u, String filename) {
        try {
            if (peopleDming.isEmpty() || !peopleDming.contains(u)) {
                peopleDming.add(u);
                File f = new File(filename);
                boolean isFileCreated = f.createNewFile();
                System.out.println(f.getAbsolutePath());
                dmFiles.add(f);
                u.addPeopleDming(this, filename, true);
            }
        } catch (IOException e) {
            System.out.println("file creation failed");
            e.printStackTrace();
        }
    }

    // returns whether User u and current user are friends
    public boolean isFriend(User u) {
        return friends.contains(u);
    }

    // 2 users are equal if the username, pass, verified, & messageRestriction are equal. Doesn't check any arrayLists
    // returns true if they are equal
    public boolean equals(User u) {
        return this.username.equals(u.getUsername()) && this.password.equals(u.getPassword()) &&
                this.verified == u.getVerified() && this.messageRestriction == u.getMessageRestriction();
    }

    // returns toString of a User
    public String toString() {
        return "User: " + this.username + ", " + this.password + ", verified = " + this.verified +
                ", messageRestriction = " + this.messageRestriction;
    }

    //returns information about the user but privately
    public String toStringPrivate() {
        String give = "User: " + this.username + ", verified = " + this.verified +
                "Friends: ";
        for (User u : friends) {
            give += u.getUsername() + ", ";
        }
        if (give.endsWith(", ")) {
            give = give.substring(0, give.length() - 2);
        }
        return give;
    }
}
