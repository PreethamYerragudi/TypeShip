import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.*;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/**
 * Team Project CS 180 - Direct Messaging
 * <p>
 * This is the JUnit Test File for UserDatabase
 *
 * @author Venkata Chelliboyina, CS 180
 * @version November 1, 2024
 */

public class RunUserDatabaseTest {

    private final PrintStream originalOutput = System.out;
    private final InputStream originalSysin = System.in;
    @SuppressWarnings("FieldCanBeLocal")
    private ByteArrayInputStream testIn;
    @SuppressWarnings("FieldCanBeLocal")
    private ByteArrayOutputStream testOut;

    @Before
    public void outputStart() {
        testOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(testOut));
    }

    @After
    public void restoreInputAndOutput() {
        System.setIn(originalSysin);
        System.setOut(originalOutput);
    }

    private String getOutput() {
        return testOut.toString();
    }

    @SuppressWarnings("SameParameterValue")
    private void receiveInput(String str) {
        testIn = new ByteArrayInputStream(str.getBytes());
        System.setIn(testIn);
    }

    @Test(timeout = 1000)
    public void classDeclarationTestOne() {
        Class<?> testedClass;
        int modifiers;
        Class<?> superclass;
        Class<?>[] superinterfaces;
        Field[] fields;

        // Set the class being tested
        testedClass = User.class;

        // Perform tests

        modifiers = testedClass.getModifiers();

        superclass = testedClass.getSuperclass();

        superinterfaces = testedClass.getInterfaces();

        fields = testedClass.getFields();

        Assert.assertTrue("Ensure that `UserDatabase` is `public`!", Modifier.isPublic(modifiers));

        Assert.assertFalse("Ensure that `UserDatabase` is NOT `abstract`!", Modifier.isAbstract(modifiers));

        Assert.assertEquals("Ensure that `UserDatabase` extends `Object`!", Object.class, superclass);

        Assert.assertEquals("Ensure that `UserDatabase` implements an interface!", 2,
                superinterfaces.length);

        Assert.assertEquals("Ensure that 'UserDatabase' fields are private!", 0, Field.PUBLIC);
    }

    /*
    tests constructor is being created properly
     */
    @Test
    public void testConstructor() {
        final UserDatabase mainDatabase = new UserDatabase();
        Assert.assertEquals("Ensure constructor initializes allUsers"
                , mainDatabase.getAllUsers(), new ArrayList<String>());
        Assert.assertEquals("Ensure constructor sets file"
                , mainDatabase.getFile().getName(), "mainUserDatabase.txt");
    }

    /*
    tests getFile()
     */

    @Test
    public void testGetFile() {
        final UserDatabase mainDatabase = new UserDatabase();
        Assert.assertEquals("Ensure getFile() returns the file field"
                , mainDatabase.getFile().getName(), "mainUserDatabase.txt");
    }

    /*
    tests converting the object file to a readable String
     */

    @Test
    public void testFileToString() {
        final UserDatabase mainDatabase = new UserDatabase();
        mainDatabase.readUsers("usersSample1.txt");
        String usersSample1 = "User: Arnav, ilikecheese24, verified = true, messageRestriction = false\n" +
                "User: Vivek, vivektheman, verified = true, messageRestriction = false\n" +
                "User: Tanay, nasislike, verified = true, messageRestriction = false\n" +
                "User: Bob, bobthebuilder, verified = false, messageRestriction = false\n" +
                "User: George, curious123, verified = false, messageRestriction = false\n" +
                "User: Harold, wonderful101, verified = false, messageRestriction = false\n";
        Assert.assertEquals("Ensure fileToString() correctly converts the file to string representation"
                , mainDatabase.fileToString(mainDatabase.getFile()), usersSample1);
    }

    /*
    tests rewriting the file after the arrayList allusers is updated
     */

    @Test
    public void testRewriteFile() {
        final UserDatabase mainDatabase = new UserDatabase();
        mainDatabase.readUsers("usersSample1.txt");
        mainDatabase.addUser(new User("Manny", "Man123", true, false));
        //addUser should automatically rewrite file
        String usersSample1 = "User: Arnav, ilikecheese24, verified = true, messageRestriction = false\n" +
                "User: Vivek, vivektheman, verified = true, messageRestriction = false\n" +
                "User: Tanay, nasislike, verified = true, messageRestriction = false\n" +
                "User: Bob, bobthebuilder, verified = false, messageRestriction = false\n" +
                "User: George, curious123, verified = false, messageRestriction = false\n" +
                "User: Harold, wonderful101, verified = false, messageRestriction = false\n" +
                "User: Manny, Man123, verified = true, messageRestriction = false\n";
        Assert.assertEquals("Ensure rewriteFile() rewrites the file"
                , mainDatabase.fileToString(mainDatabase.getFile()), usersSample1);
    }


    /*

   Unused method, commented out

     @Test
    public void testUpdateArrayList() {

        final UserDatabase mainDatabase = new UserDatabase();
        mainDatabase.readUsers("usersSample2.txt");
        ArrayList<User> newUsers = new ArrayList<User>();
        newUsers.add(new User("Manny", "Man123", true, false));
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(mainDatabase.getFile()))) {
            oos.writeObject(new User("Manny", "Man123", true, false));
        } catch (IOException e) {
            e.printStackTrace();
        }
        mainDatabase.updateArrayList();


        Assert.assertEquals("Ensure updateArrayList() properly updates the array list"
                , mainDatabase.getAllUsers(), newUsers);
    }
     */


    /*
    tests reading users from file into the arrayList
     */
    @Test
    public void testReadUsersFromFile() {
        final UserDatabase mainDatabase = new UserDatabase();
        mainDatabase.readUsers("usersSample1.txt");
        String usersSample1 = "User: Arnav, ilikecheese24, verified = true, messageRestriction = false\n" +
                "User: Vivek, vivektheman, verified = true, messageRestriction = false\n" +
                "User: Tanay, nasislike, verified = true, messageRestriction = false\n" +
                "User: Bob, bobthebuilder, verified = false, messageRestriction = false\n" +
                "User: George, curious123, verified = false, messageRestriction = false\n" +
                "User: Harold, wonderful101, verified = false, messageRestriction = false\n";
        Assert.assertEquals("Ensure that readUsers works!", usersSample1,
                mainDatabase.fileToString(mainDatabase.getFile()));
    }

    /*
    tests reading users from an ArrayList into the main database ArrayList
     */
    @Test
    public void testReadUsersFromArrayList() {
        final UserDatabase mainDatabase = new UserDatabase();
        ArrayList<User> newUsers = new ArrayList<User>();
        newUsers.add(new User("Travis", "Scott123", true, false));
        newUsers.add(new User("Kendrick", "Lamar123", true, false));
        newUsers.add(new User("Karthik", "Karthik123", false, false));
        mainDatabase.readUsers(newUsers);
        String usersSample1 =
                "User: Travis, Scott123, verified = true, messageRestriction = false\n" +
                        "User: Kendrick, Lamar123, verified = true, messageRestriction = false\n" +
                        "User: Karthik, Karthik123, verified = false, messageRestriction = false\n";
        Assert.assertEquals("Ensure that readUsers works!", usersSample1,
                mainDatabase.fileToString(mainDatabase.getFile()));
    }

    /*
    tests adding users from an ArrayList into the database arrayList
     */
    @Test
    public void testAddUsersFromArrayList() {
        final UserDatabase mainDatabase = new UserDatabase();
        ArrayList<User> newUsers = new ArrayList<User>();
        newUsers.add(new User("Travis", "Scott123", true, false));
        newUsers.add(new User("Kendrick", "Lamar123", true, false));
        newUsers.add(new User("Karthik", "Karthik123", false, false));
        mainDatabase.readUsers("usersSample1.txt");
        mainDatabase.addUsers(newUsers);
        String usersSample1 = "User: Arnav, ilikecheese24, verified = true, messageRestriction = false\n" +
                "User: Vivek, vivektheman, verified = true, messageRestriction = false\n" +
                "User: Tanay, nasislike, verified = true, messageRestriction = false\n" +
                "User: Bob, bobthebuilder, verified = false, messageRestriction = false\n" +
                "User: George, curious123, verified = false, messageRestriction = false\n" +
                "User: Harold, wonderful101, verified = false, messageRestriction = false\n" +
                "User: Travis, Scott123, verified = true, messageRestriction = false\n" +
                "User: Kendrick, Lamar123, verified = true, messageRestriction = false\n" +
                "User: Karthik, Karthik123, verified = false, messageRestriction = false\n";
        Assert.assertEquals("Ensure that addUsers works!", usersSample1,
                mainDatabase.fileToString(mainDatabase.getFile()));
    }

    /*
    tests adding users from a File, formatted in the proper way according to the readMe, into the
    main database of users
     */
    @Test
    public void testAddUsersFromFile() {
        final UserDatabase mainDatabase = new UserDatabase();
        ArrayList<User> newUsers = new ArrayList<User>();
        newUsers.add(new User("Travis", "Scott123"
                , true, false));
        newUsers.add(new User("Kendrick", "Lamar123"
                , true, false));
        newUsers.add(new User("Karthik", "Karthik123"
                , false, false));
        mainDatabase.readUsers("usersSample1.txt");
        mainDatabase.addUsers("usersSample2.txt");
        String usersSample1 = "User: Arnav, ilikecheese24, verified = true, messageRestriction = false\n" +
                "User: Vivek, vivektheman, verified = true, messageRestriction = false\n" +
                "User: Tanay, nasislike, verified = true, messageRestriction = false\n" +
                "User: Bob, bobthebuilder, verified = false, messageRestriction = false\n" +
                "User: George, curious123, verified = false, messageRestriction = false\n" +
                "User: Harold, wonderful101, verified = false, messageRestriction = false\n" +
                "User: Travis, Scott123, verified = true, messageRestriction = false\n" +
                "User: Kendrick, Lamar123, verified = true, messageRestriction = false\n" +
                "User: Karthik, Karthik123, verified = false, messageRestriction = false\n";
        Assert.assertEquals("Ensure that addUsers works!", usersSample1,
                mainDatabase.fileToString(mainDatabase.getFile()));
    }

    /*
    tests adding a single user into main user database
     */
    @Test
    public void testAddUser() {
        final UserDatabase mainDatabase = new UserDatabase();
        User newUser = new User("Travis"
                , "Scott123", true, false);
        mainDatabase.readUsers("usersSample1.txt");
        mainDatabase.addUser(newUser);
        String usersSample1 = "User: Arnav, ilikecheese24, verified = true, messageRestriction = false\n" +
                "User: Vivek, vivektheman, verified = true, messageRestriction = false\n" +
                "User: Tanay, nasislike, verified = true, messageRestriction = false\n" +
                "User: Bob, bobthebuilder, verified = false, messageRestriction = false\n" +
                "User: George, curious123, verified = false, messageRestriction = false\n" +
                "User: Harold, wonderful101, verified = false, messageRestriction = false\n" +
                "User: Travis, Scott123, verified = true, messageRestriction = false\n";
        Assert.assertEquals("Ensure that addUser works!", usersSample1,
                mainDatabase.fileToString(mainDatabase.getFile()));
    }

    /*
    tests initializing the file with setFile()
     */

    @Test
    public void testSetFile() {
        final UserDatabase mainDatabase = new UserDatabase();
        //constructor sets file
        Assert.assertEquals("Ensure that setting the file using setFile() works",
                mainDatabase.getFile().toString(), "mainUserDatabase.txt");
    }

    /*
    tests viewing a user with username that isn't in the ArrayList of all users
     */
    @Test
    public void testViewUserUserNotFound() {
        final UserDatabase mainDatabase = new UserDatabase();
        User newUser = new User("Travis"
                , "Scott123", true, false);
        mainDatabase.readUsers("usersSample1.txt");
        String usersSample1 =
                "user not found";
        Assert.assertEquals("Ensure that viewUser exception  works!"
                , usersSample1, mainDatabase.viewUser(newUser.getUsername()));
    }

    /*
    tests viewing a user with a given username that exists in allUsers arrayList
     */

    @Test
    public void testViewUser() {
        final UserDatabase mainDatabase = new UserDatabase();
        mainDatabase.readUsers("usersSample1.txt");
        String usersSample1 =
                "User: Tanay, nasislike, verified = true, messageRestriction = false";
        Assert.assertEquals("Ensure that viewUser works!"
                , usersSample1, mainDatabase.viewUser("Tanay"));
    }

    /*
    tests creating a new arrayList filled with only verified users
     */
    @Test
    public void getVerifiedOnlyTest() {
        final UserDatabase mainDatabase = new UserDatabase();
        mainDatabase.readUsers("usersSample1.txt");
        ArrayList<User> verifiedList = mainDatabase.getVerifiedOnly();
        String usersSample1 =
                "[User: Arnav, ilikecheese24, verified = true, messageRestriction = false, " +
                        "User: Vivek, vivektheman, verified = true, messageRestriction = false, " +
                        "User: Tanay, nasislike, verified = true, messageRestriction = false]";
        Assert.assertEquals("Ensure that getVerifiedOnly works!"
                , usersSample1, mainDatabase.getVerifiedOnly().toString());

    }

    /*
    tests finding a user in arrayList all users with a given username
     */
    @Test
    public void findUserTest() {
        final UserDatabase mainDatabase = new UserDatabase();
        mainDatabase.readUsers("usersSample1.txt");
        User foundUser = mainDatabase.findUser("Arnav");
        String usersSample1 =
                "User: Arnav, ilikecheese24, verified = true, messageRestriction = false";
        Assert.assertEquals("Ensure that findUser works!"
                , usersSample1, foundUser.toString());
    }

    /*
    tests returning a string with the user data of all users formatted according to the readMe
     */
    @Test
    public void getAllUsersStringTest() {
        final UserDatabase mainDatabase = new UserDatabase();
        mainDatabase.readUsers("usersSample1.txt");
        String usersSample1 = "User: Arnav, ilikecheese24, verified = true, messageRestriction = false\n" +
                "User: Vivek, vivektheman, verified = true, messageRestriction = false\n" +
                "User: Tanay, nasislike, verified = true, messageRestriction = false\n" +
                "User: Bob, bobthebuilder, verified = false, messageRestriction = false\n" +
                "User: George, curious123, verified = false, messageRestriction = false\n" +
                "User: Harold, wonderful101, verified = false, messageRestriction = false\n";
        Assert.assertEquals("Ensure that getAllUsers works!"
                , usersSample1, mainDatabase.fileToString(mainDatabase.getFile()));
    }

    /*
    tests getting the ArrayList allUsers, this is just a getter method
     */
    @Test
    public void getAllUsersArrayListTest() {
        final UserDatabase mainDatabase = new UserDatabase();
        mainDatabase.readUsers("usersSample2.txt");
        ArrayList<User> testDatabase = new ArrayList<>();
        testDatabase.add(new User("Travis", "Scott123"
                , true, false));
        testDatabase.add(new User("Kendrick", "Lamar123"
                , true, false));
        testDatabase.add(new User("Karthik", "Karthik123"
                , false, false));
        Assert.assertEquals("Ensure that getAllUsers works!"
                , testDatabase.toString(), mainDatabase.getAllUsers().toString());

    }

    /*
    tests removing a user from the arrayList allUsers
     */
    @Test
    public void removeUserTest() {
        final UserDatabase mainDatabase = new UserDatabase();
        mainDatabase.readUsers("usersSample1.txt");
        mainDatabase.removeUser("Tanay");
        mainDatabase.removeUser("Bob");
        mainDatabase.removeUser("George");
        mainDatabase.removeUser("Harold");
        String usersSample1 = "User: Arnav, ilikecheese24, verified = true, messageRestriction = false\n" +
                "User: Vivek, vivektheman, verified = true, messageRestriction = false\n";
        Assert.assertEquals("Ensure that removeUser works!"
                , usersSample1, mainDatabase.fileToString(mainDatabase.getFile()));
    }


}