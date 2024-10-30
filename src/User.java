import java.util.ArrayList;

public class User implements UserInterface {
    private ArrayList<User> friends; // an arraylist of friended Users
    private ArrayList<User> blocked; // an arraylist of blocked Users
    private ArrayList<User> peopleDMing; // an arraylist of Users with whom the current User has DM'd with
    private ArrayList<String> DMFileNames; // a parallel arraylist of file names that correspond with Users the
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
        this.DMFileNames = null;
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
        ArrayList<String> DMFileNames = new ArrayList<String>();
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

    public boolean addFriend(User f, boolean repeat) {
        if (!friends.contains(f) && !repeat) {
            friends.add(f);
            f.add(this, true); // ASK: will this work?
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
        if(friends.contains(u)) {
            friends.remove(u);
        }
        if(!blocked.contains(u)){
            blocked.add(u);
            return true;
        } else {
            return false; // already blocked
        }
    }

    public boolean removeBlockedUser(User u) {
        return blocked.remove(u);
    }

    public boolean sendMessage(String message, User toUser) {
        //help
    }

    public ArrayList<User> getPeopleDMing() {
        return peopleDMing;
    }

    public ArrayList<String> getDMFileNames() {
        return DMFileNames;
    }

    public void addPeopleDMing(User u, String filename) {
        if(!peopleDMing.contains(u)){
            peopleDMing.add(u);
            DMFileNames.add(filename);
        }
    }

    public

    // 2 users are equal if everything is equal?
    public boolean equals(User u) {
        return this.username.equals(this.password) &&
    }
}