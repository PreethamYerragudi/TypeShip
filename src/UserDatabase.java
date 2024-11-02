import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class UserDatabase implements UserDatabaseInterface {

    public ArrayList<User> allUsers; //ArrayList of all the users in the database

    public UserDatabase() {
        allUsers = new ArrayList<>();
    }

    //Reads all users in a file, formatted by Strings in each line in the file, in the same format as the String
    //in a user constructor!
    //Reads them into the ArrayList instance field allUsers
    public void readUsers(String filename) {

        ArrayList<User> readingUsers = new ArrayList<>(); //makes an ArrayList of users that we read from a file, eventually assigns it to our instance field 'allUsers'

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            int count = 0;
            while (br.readLine() != null)
                count++;
            BufferedReader br2 = new BufferedReader(new FileReader(filename));
            for (int i = 0; i < count; i++) {
                String[] newUserData = br2.readLine().split(",");
                readingUsers.add(new User(newUserData[0], newUserData[1], Boolean.valueOf(newUserData[2]), Boolean.valueOf(newUserData[3]))); //Assuming users are made with a string input for their constructor
                // Users in filename are formatted as username,password,verified,messageRestriction\n
            }

            allUsers = readingUsers;

        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Same method as above, but it takes an ArrayList of users instead of a fileName
    public void readUsers(ArrayList<User> givenUsers) {
        for (User u : givenUsers) {
            allUsers.add(u);
        }
    }

    //returns a string with the information of a user
    public String viewUser(String username) {
        for (User s : allUsers) {
            if (s.getUsername().equals(username)) //assuming getUsername is coded in User class
                return s.toString();
        }
        return "user not found";
    }

    public void addUser(User newUser) {
        allUsers.add(newUser);
    }

    public void addUsers(ArrayList<User> usersToAdd) {
        for (User u : usersToAdd)
            allUsers.add(u);
    }

    public void addUsers(String filename) {

        ArrayList<User> readingUsers = new ArrayList<>(); //makes an ArrayList of users that we read from a file, eventually assigns it to our instance field 'allUsers'

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            int count = 0;
            while (br.readLine() != null)
                count++;
            BufferedReader br2 = new BufferedReader(new FileReader(filename));

            for (int i = 0; i < count; i++) {

                String[] newUserData = br2.readLine().split(",");
                readingUsers.add(new User(newUserData[0], newUserData[1], Boolean.valueOf(newUserData[2]), Boolean.valueOf(newUserData[3]))); //Assuming users are made with a string input for their constructor
                // Users in filename are formatted as username,password,verified,messageRestriction\n

            }

            for (User s : readingUsers) {
                allUsers.add(s);
            }

        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public ArrayList<User> getVerifiedOnly() {
        ArrayList<User> verifiedList = new ArrayList<>();
        for (User s : allUsers) {
            if (s.getVerified()) //assuming the user class has a isVerified method
                verifiedList.add(s);
        }
        return verifiedList;
    }

    public User findUser(String username) {
        for (User s : allUsers) {
            if (s.getUsername().equals(username)) //assuming the user class has a getUsername method
                return s;
        }
        return null; //CHANGE THIS
    }

    public String getAllUsersString() {
        String res = "";
        for (User s : allUsers) {
            res += s.toString() + "\n";
        }
        return res;
    }

    public ArrayList<User> getAllUsers() {
        return allUsers;
    }

    public static void main (String[] args) {

        UserDatabase mainUserDatabase = new UserDatabase();
        mainUserDatabase.readUsers("usersSample.txt");


    }

}
