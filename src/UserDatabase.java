import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.io.*;

/**
 * Team Project CS 180 - Direct Messaging
 * <p>
 * This is the UserDatabase file, this is the
 * class that initializes the main database that
 * clients feed into in a thread-safe manner
 *
 * @author Venkata Chelliboyina, CS 180
 * @version November 1, 2024
 */

public class UserDatabase implements UserDatabaseInterface {
    //ArrayList of all the users in the database
    public static ArrayList<User> allUsers;

    public static Object mainLock = new Object(); //Used for making all methods that modify 'allUsers' thread-safe

    public static File file;

    public static Object fileLock = new Object();

    //Initializes the allUsers arrayList
    public UserDatabase() {
        setFile("mainUserDatabase.txt");
        allUsers = new ArrayList<>();
        updateArrayList();
    }

    /*
    Reads all users in a file, formatted by Strings in each line in the file, in the same format as the String in a user
     constructor!
    Reads them into the ArrayList instance field allUsers
     */

    public static void main(String[] args) {

    }

    /*
    rewrites file, must call after every modification to arrayList allUsers
     */

    public void rewriteFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file, false))) {
            synchronized (fileLock) {
                pw.write(getAllUsersString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void updateArrayList() {
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            while (br.readLine() != null) {
                count++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (BufferedReader br2 = new BufferedReader(new FileReader(file))) {
            while (count > 0) {
                String[] currUserInfo = br2.readLine().split(",");
                User currUser = new User(currUserInfo[0], currUserInfo[1], Boolean.valueOf(currUserInfo[2]),
                        Boolean.valueOf(currUserInfo[3]));
                if (!allUsers.contains((User) currUser)) {
                    allUsers.add(currUser);
                }
                count--;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }


    public void readUsers(String filename) {

        ArrayList<User> readingUsers = new ArrayList<>(); //Makes an ArrayList of users that we read from a file,
        // eventually assigns it to our instance field 'allUsers'

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) { //try with resources automatically
            // closes Buffered Reader br
            int count = 0;
            while (br.readLine() != null)
                count++;
            BufferedReader br2 = new BufferedReader(new FileReader(filename));
            for (int i = 0; i < count; i++) {
                String[] newUserData = br2.readLine().split(",");
                readingUsers.add(new User(newUserData[0], newUserData[1], Boolean.valueOf(newUserData[2]),
                        Boolean.valueOf(newUserData[3]))); //Assuming users are made with a string input for their
                // constructor
                // Users in filename are formatted as username,password,verified,messageRestriction\n
            }

            allUsers = readingUsers;
            rewriteFile();

        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Same method as above, but it takes an ArrayList of users instead of a fileName
    public void readUsers(ArrayList<User> givenUsers) {
        try {
            for (User u : givenUsers) {
                allUsers.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        rewriteFile();
    }

    /*
    initializes the file, called in constructor
     */
    public void setFile(String filename) {
        this.file = new File(filename);
    }

    //Returns a string with the information of a user, returns "user not found" if username isn't in ArrayList
    public String viewUser(String username) {
        for (User s : allUsers) {
            if (s.getUsername().equals(username)) //assuming getUsername is coded in User class
                return s.toString();
        }
        return "user not found";
    }

    //Adds the given User to static field ArrayList allUsers
    public void addUser(User newUser) {
        try {
            synchronized (mainLock) {
                allUsers.add(newUser);
            }
            rewriteFile();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Adds given Users to static field ArrayList allUsers (PLURAL version of previous methods)
    public void addUsers(ArrayList<User> usersToAdd) {
        try {
            synchronized (mainLock) {
                for (User u : usersToAdd)
                    allUsers.add(u);
            }
            rewriteFile();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Adds given Users to static field ArrayList allUsers (overloaded method, this one takes a file of formatted User
    // data, made Thread-Safe
    public void addUsers(String filename) {
        ArrayList<User> readingUsers = new ArrayList<>(); //makes an ArrayList of users that we read from a file,
        // eventually assigns it to our instance field 'allUsers'

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            int count = 0;
            while (br.readLine() != null)
                count++;
            BufferedReader br2 = new BufferedReader(new FileReader(filename));

            for (int i = 0; i < count; i++) {

                String[] newUserData = br2.readLine().split(",");
                readingUsers.add(new User(newUserData[0], newUserData[1], Boolean.valueOf(newUserData[2]),
                        Boolean.valueOf(newUserData[3]))); //Assuming users are made with a string input for their
                // constructor
                // Users in filename are formatted as username,password,verified,messageRestriction\n

            }

            //adds users from given file to ArrayList allUsers
            synchronized (mainLock) {
                for (User s : readingUsers) {
                    allUsers.add(s);
                }
            }

            rewriteFile();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    //Creates and returns a nw ArrayList filled only with users from "allUsers" that are verified
    public ArrayList<User> getVerifiedOnly() {
        ArrayList<User> verifiedList = new ArrayList<>();
        for (User s : allUsers) {
            if (s.getVerified()) //assuming the user class has a isVerified method
                verifiedList.add(s);
        }
        return verifiedList;
    }

    //Returns User from allUsers with given username
    public User findUser(String username) {
        for (User s : allUsers) {
            if (s.getUsername().equals(username)) //assuming the user class has a getUsername method
                return s;
        }
        return null; //CHANGE THIS
    }

    //Returns a String containing formatted user data for every user in allUsers
    public String getAllUsersString() {
        String res = "";
        for (int i = 0; i < allUsers.size(); i++) {
            res += allUsers.get(i).toString() + "\n";
        }
        return res;
    }

    //Returns the ArrayList allUsers directly
    public ArrayList<User> getAllUsers() {
        return allUsers;
    }

    //removes the FIRST user from allUsers with the given username
    public boolean removeUser(String username) {
        for (int i = 0; i < allUsers.size(); i++) {
            if (allUsers.get(i).getUsername().equals(username)) {
                allUsers.remove(i);
                rewriteFile();
                return true;
            }
        }
        return false;
    }

}