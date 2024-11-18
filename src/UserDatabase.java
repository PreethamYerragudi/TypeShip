import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.FieldPosition;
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

public class UserDatabase implements UserDatabaseInterface, Serializable {

    //ArrayList of all the users in the database
    public static ArrayList<User> allUsers = new ArrayList<>();

    public static Object mainLock = new Object();
    //Used for making all methods that modify 'allUsers' thread-safe

    public static File file;

    public static Object fileLock = new Object();

    //Initializes the allUsers arrayList
    public UserDatabase() {
        setFile("mainUserDatabase.txt");
        //rewriteFile();
        allUsers = new ArrayList<>();
        //updateArrayList();
    }

    /*
    Reads all users in a file, formatted by Strings in each
    line in the file, in the same format as the String in a user
     constructor!
    Reads them into the ArrayList instance field allUsers
     */

    public static void main(String[] args) {

        /*
        UserDatabase main = new UserDatabase();
        main.addUsers("usersSample1.txt");
        System.out.println(main.fileToString(file));
         */


    }

    /*
    returns file
     */

    public File getFile() {
        return file;
    }

    /*
    returns file in String form
     */

    public String fileToString(File filename) {

        String x = "";


        try (ObjectInputStream or = new
                ObjectInputStream(
                new FileInputStream(filename.getName()))) {

            while (true) {
                try {
                    x += ((User) or.readObject()).toString()
                            + "\n";
                } catch (EOFException e) {
                    break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
            return "Can't convert file to " +
                    "string because exception occured";
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return "Can't convert file to " +
                    "string because exception occured";
        }
        return x;
    }


    /*
    rewrites file, must call after every modification to arrayList allUsers
     */

    public void rewriteFile() {
        try (ObjectOutputStream pw = new
                ObjectOutputStream(
                new FileOutputStream(file, false))) {
            synchronized (fileLock) {
                for (User user : allUsers) {
                    pw.writeObject(user);
                    pw.flush();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /*

    unused method, commented out

    public void updateArrayList() {
        if (file.length() == 0) { // Check if file is empty
            return; // Exit the method if file is empty
        }
        try (ObjectInputStream br = new
        ObjectInputStream(new FileInputStream(file.getName()))) {
            allUsers.clear();
            synchronized (fileLock) {
                User user;
                while (true) {
                    try {
                        user = (User) br.readObject();
                        allUsers.add(user);
                    } catch (EOFException e) {
                        break;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

     */



    public void readUsers(String filename) {

        ArrayList<User> readingUsers = new ArrayList<>();
        //Makes an ArrayList of users that we read from a file,
        // eventually assigns it to our instance field 'allUsers'

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(filename))) {
            //try with resources automatically
            // closes Buffered Reader br
            int count = 0;
            while (br.readLine() != null)
                count++;
            BufferedReader br2 =
                    new BufferedReader(
                            new FileReader(filename));
            for (int i = 0; i < count; i++) {
                String[] newUserData =
                        br2.readLine().split(",");
                readingUsers.add(
                        new User(newUserData[0], newUserData[1],
                                Boolean.valueOf(newUserData[2]),
                                Boolean.valueOf(newUserData[3])));
                //Assuming users are made with a string input for their
                // constructor
                // Users in filename are formatted as
                // username,password,verified,messageRestriction\n
            }

            allUsers = readingUsers;
            rewriteFile();
            br2.close();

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

    //Returns a string with the information of a user,
    // returns "user not found" if username isn't in ArrayList
    public String viewUser(String username) {
        for (User s : allUsers) {
            if (s.getUsername().equals(username))
                //assuming getUsername is coded in User class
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

    //Adds given Users to static field ArrayList
    // allUsers (PLURAL version of previous methods)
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

    //Adds given Users to static field ArrayList
    // allUsers (overloaded method, this one takes a file of formatted User
    // data, made Thread-Safe
    public void addUsers(String filename) {
        ArrayList<User> readingUsers = new ArrayList<>();
        //makes an ArrayList of users that we read from a file,
        // eventually assigns it to our instance field 'allUsers'

        try (BufferedReader br = new
                BufferedReader(new FileReader(filename))) {
            int count = 0;
            while (br.readLine() != null)
                count++;
            BufferedReader br2 = new
                    BufferedReader(new FileReader(filename));

            for (int i = 0; i < count; i++) {

                String[] newUserData =
                        br2.readLine().split(",");
                readingUsers.add(
                        new User(newUserData[0], newUserData[1],
                                Boolean.valueOf(newUserData[2]),
                                Boolean.valueOf(newUserData[3])));
                //Assuming users are made with a string input for their
                // constructor
                // Users in filename are formatted as
                // username,password,verified,messageRestriction\n

            }
            ObjectOutputStream oos = new
                    ObjectOutputStream(new FileOutputStream(file));
            //adds users from given file to ArrayList allUsers
            synchronized (mainLock) {
                for (User s : readingUsers) {
                    allUsers.add(s);
                    oos.writeObject(s);
                }
            }
            rewriteFile();
            br2.close();
            oos.close();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    //Creates and returns a nw ArrayList filled only with users from "allUsers" that are verified
    public ArrayList<User> getVerifiedOnly() {
        ArrayList<User> verifiedList = new ArrayList<>();
        synchronized (mainLock) {
            for (User s : allUsers) {
                if (s.getVerified())
                    //assuming the user class has a isVerified method
                    verifiedList.add(s);
            }
            return verifiedList;
        }
    }

    //Returns User from allUsers with given username
    public User findUser(String username) {
        synchronized (mainLock) {
            for (User s : allUsers) {
                if (s.getUsername().equals(username))
                    //assuming the user class has a getUsername method
                    return s;
            }
            return null; //CHANGE THIS
        }
    }

    //Returns the ArrayList allUsers directly
    public ArrayList<User> getAllUsers() {
        synchronized (mainLock) {
            return allUsers;
        }
    }

    //removes the FIRST user from allUsers with the given username
    public boolean removeUser(String username) {
        synchronized (mainLock) {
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

    public boolean replaceUser(String username, User user){
        synchronized (mainLock) {
            for (int i = 0; i < allUsers.size(); i++) {
                if (allUsers.get(i).getUsername().equals(username)) {
                    allUsers.set(i, user);
                    rewriteFile();
                    return true;
                }
            }
        }
        return false;
    }

}