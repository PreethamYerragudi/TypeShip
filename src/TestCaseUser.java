
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.*;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

import static org.junit.Assert.assertEquals;


/**
 * TestCaseUser.java
 * <p>
 * A class with test cases for the User.java class
 * <p>
 * Purdue University - CS180 - Fall 2024
 *
 * @author Sabine Kanz
 * @version 11/03/2024
 */

public class TestCaseUser {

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

    // Test case checks general class requirements, so if the class is public, if it's
    // abstract, if it extends Object, if it implements 1 interface, and 
    // if the fields are private
    @Test(timeout = 1000)
    public void classDeclarationTestOne() {
        Class<?> clazz;
        int modifiers;
        Class<?> superclass;
        Class<?>[] superinterfaces;
        Field[] fields;

        // Set the class being tested
        clazz = User.class;

        // Perform tests

        modifiers = clazz.getModifiers();

        superclass = clazz.getSuperclass();

        superinterfaces = clazz.getInterfaces();

        fields = clazz.getFields();

        Assert.assertTrue("Ensure that `User` is `public`!", Modifier.isPublic(modifiers));

        Assert.assertFalse("Ensure that `User` is NOT `abstract`!", Modifier.isAbstract(modifiers));

        Assert.assertEquals("Ensure that `User` extends `Object`!", Object.class, superclass);

        Assert.assertEquals("Ensure that `User` implements an interface!", 1, superinterfaces.length);

        Assert.assertEquals("Ensure that 'User' fields are private!", 0, Field.PUBLIC);
    }

    // this test checks if the non-default contructor, along with the getter methods,
    // function accordingly and can create a default constructor, while also returning
    // the correct values
    @Test
    public void testUserConstructor() {
        final String user = "test";
        final String pass = "pass";
        final boolean verified = true;
        final boolean messageRestriction = false;
        User test = new User(user, pass, verified, messageRestriction);
        Assert.assertTrue("Ensure that constructor & getter method for username works!",
                user.equals(test.getUsername()));
        Assert.assertTrue("Ensure that constructor & getter method for password works!",
                pass.equals(test.getPassword()));
        Assert.assertTrue("Ensure that constructor & getter method for verified works!",
                (verified == test.getVerified()));
        Assert.assertTrue("Ensure that constructor & getter method for messageRestriction works!",
                (messageRestriction == test.getMessageRestriction()));
    }

    // this tests the setter methods for all the fields, excluding PfpLocation getters 
    // and setters.
    @Test
    public void testSetterMethods() {
        // testing by flipping the expected
        final boolean verifiedExpected = true;
        final boolean messageRestrictionExpected = false;
        User test = new User("test", "testarino", false, true);
        test.setVerified(verifiedExpected);
        Assert.assertTrue("Ensure that the setter method for verified works!", test.getVerified());
        test.setMessageRestriction(messageRestrictionExpected);
        Assert.assertFalse("Ensure that the setter method for messageRestriction works!",
                test.getMessageRestriction());
        test.setUsername("sam");
        Assert.assertTrue("Ensure that the setter method for the username works!",
                            test.getUsername().equals("sam"));
        test.setPassword("steven56");
        Assert.assertTrue("Ensure that the setter method for the password works!",
                          test.getPassword().equals("steven56"));
    }

    // this tests the setter and getter methods for the PfpLocation
    @Test
    public void testSetterAndGetterPFPLocation() {
        final String pfpLocation = "src/fakeLocation";
        User test = new User("test", "testarino", false, false);
        test.setPfpLocation(pfpLocation);
        Assert.assertEquals("Ensure that the setter and getter methods work for pfpLocation!", pfpLocation,
                test.getPfpLocation());
    }

    // tests the addFriend method
    @Test
    public void testAddFriend() {
        final User pete = new User("PurduePete", "BoilerUp!", false, false);
        final User friend = new User("SophiaRocks", "1234", false,
                false);
        ArrayList<User> petesFriends = new ArrayList<User>();
        petesFriends.add(friend);
        pete.addFriend(friend);
        Assert.assertEquals("Ensure that addFriend works!", petesFriends, pete.getFriends());
        final User basic = new User();
        petesFriends.add(basic);
        pete.addFriend(basic);
    }

    // tests the DeleteFriend method by checking whether the friends ArrayList
    // has changed
    @Test
    public void testDeleteFriend() {
        final User pete = new User("PurduePete", "BoilerUp!", false, false);
        final User friend = new User("SophiaRocks", "yourMom1234", false,
                false);
        ArrayList<User> petesFriends = new ArrayList<User>();
        pete.addFriend(friend);
        final User basic = new User();
        petesFriends.add(basic);
        pete.addFriend(basic);
        pete.removeFriend(friend);
        Assert.assertEquals("Ensure that removeFriend works!", petesFriends, pete.getFriends());
    }

    // checks whether the addBlocked method successfully adds a User
    // to the blocked ArrayList
    @Test
    public void testAddBlocked() {
        final User pete = new User("PurduePete", "BoilerUp!", false, false);
        final User friend = new User("SophiaRocks", "yourMom1234", false,
                false);
        ArrayList<User> peteBlocked = new ArrayList<User>();
        pete.addBlockedUser(friend);
        peteBlocked.add(friend);
        Assert.assertEquals("Ensure that addBlocked works!", peteBlocked, pete.getBlocked());
    }

    // tests whether one User can send another User a textMessage using the sendMessage method
    @Test
    public void testSendMessageBasic() {
        final User pete = new User("PurduePete", "BoilerUp!", false, false);
        final User friend = new User("SophiaRocks", "1234", false,
                false);
        TextMessage input = new TextMessage("running test", pete, friend);
        String output = "PurduePete&SophiaRocks-DMFile.txt";
        pete.sendMessage(input);
        String actualOutput = "";
        ArrayList<String> lines = new ArrayList<String>();
        try (BufferedReader reader = new BufferedReader(new FileReader(output))) {
            String in = "";
            while ((in = reader.readLine()) != null) {
                in += "\n";
                lines.add(in);
            }
        } catch (IOException a) {
            Assert.assertTrue("An IO exception was encountered while reading PurduePete&SophiaRocks-DMFile.txt\n" +
                    "Make sure sendMessage is writing to the given file.", false);
        } catch (Exception e) {
            Assert.assertTrue("An unknown exception was encountered", false);
        }
        actualOutput = lines.get(lines.size() - 1);
        System.out.println(actualOutput);

        Assert.assertTrue("Make sure sendMessage is writing correctly to the file!",
                input.toString().equals(actualOutput));
        //this will throw error if run multiple times & the files containing the DMs are not deleted before running
        // every subsequent time

    }

    // tests whether the sendMessage function will successfully prevent a random person
    // from sending a message to someone with message restrictions
    @Test
    public void testSendMessageWithRestrictedMessaging() {
        final User tinyTim = new User("Squat", "mouse", false, true);
        final User marketer = new User("MarketingMan", "marketDegrees", false, false);
        TextMessage toTiny = new TextMessage("hello hello!", marketer, tinyTim);
        marketer.sendMessage(toTiny);
        ArrayList<User> empty = new ArrayList<User>();
        ArrayList<User> test = marketer.getPeopleDMing();
        Assert.assertEquals("Make sure that if someone has a message restriction, only friends can message them!",
                empty, test);

        ArrayList<User> timTest = tinyTim.getPeopleDMing();
        Assert.assertEquals("Make sure that if someone has a message restriction, only friends can message them!",
                empty, timTest);

        final User pete = new User("PurduePete", "BoilerUp!", false, true);
        tinyTim.addFriend(pete);
        TextMessage peteTest = new TextMessage("hi friend! How are you?", pete, tinyTim);
        pete.sendMessage(peteTest);
        timTest = tinyTim.getPeopleDMing();
        ArrayList<User> timDMs = new ArrayList<User>();
        timDMs.add(pete);
        Assert.assertEquals("Make sure friends can message even if they have message restrictions!", timTest, timDMs);

        ArrayList<User> peteDMs = new ArrayList<User>();
        peteDMs.add(tinyTim);
        Assert.assertEquals("Make sure friends can message even if they have message restrictions!",
                peteDMs, pete.getPeopleDMing());
    }

    // tests whether the deleteMessage method can successfully delete a DM
    // from a file
    @Test
    public void testRemovingDMs() {
        final User pete = new User("PurduePete", "BoilerUp!", false, false);
        final User tinyTim = new User("Squat", "mouse", false, false);

        TextMessage peteTest = new TextMessage("hi friend! How are you?", pete, tinyTim);
        pete.sendMessage(peteTest);
        TextMessage removeTest = new TextMessage("I'm fine.", tinyTim, pete);
        tinyTim.sendMessage(removeTest);
        tinyTim.deleteMessage(removeTest);
        ArrayList<Message> actual = new ArrayList<Message>();
        ArrayList<File> files = tinyTim.getDMFiles();
        ArrayList<User> tinyTimDMing = tinyTim.getPeopleDMing();
        File f;
        int index = -1;
        for (int i = 0; i < tinyTimDMing.size(); i++) {
            if (tinyTimDMing.get(i).equals(pete)) {
                index = i;
                i = tinyTimDMing.size();
            }
        }
        f = files.get(index);

        try (BufferedReader bfr = new BufferedReader(new FileReader(f))) {
            while (true) {
                String line = bfr.readLine();
                if (line == null) {
                    break;
                }
                Message m = Message.convertToMessage(line);
                actual.add(m);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        Assert.assertTrue("Make sure removing DMs works properly!", !actual.contains(removeTest));
    }

    // tests whether the addPeopleDMing method works by checking
    // if a person was added to the getPeopleDMing list
    @Test
    public void testAddPeopleDMing() {
        final User pete = new User("PurduePete", "BoilerUp!", false, true);
        final User tinyTim = new User("Squat", "mouse", false, true);

        pete.addFriend(tinyTim);
        ArrayList<User> expectedPete = new ArrayList<User>();
        expectedPete.add(tinyTim);
        ArrayList<User> expectedTinyTim = new ArrayList<User>();
        expectedTinyTim.add(pete);
        TextMessage peteTest = new TextMessage("hi friend! How are you?", pete, tinyTim);
        pete.sendMessage(peteTest);
        ArrayList<User> actualPete = pete.getPeopleDMing();
        ArrayList<User> actualTinyTim = tinyTim.getPeopleDMing();

        Assert.assertEquals("Make sure that addPeopleDMing functions correctly!", expectedPete, actualPete);

        Assert.assertEquals("Make sure that when Person A adds Person B to their friend list, Person A is" +
                "also added to Person B's friend list!", expectedTinyTim, actualTinyTim);
    }

    // checking if the equals method works
    @Test
    public void testEquals() {
        final User pete = new User("PurduePete", "BoilerUp!", false, true);
        final User purduePete = new User("PurduePete", "BoilerUp!", false, true);
        Assert.assertTrue("Make sure the equals method works!", pete.equals(purduePete));
    }

    //testing if the toString method functions correctly
    @Test
    public void testToString() {
        final User pete = new User("PurduePete", "BoilerUp!", false, true);
        String expected = "User: PurduePete, BoilerUp!, verified = false, messageRestriction = true";
        Assert.assertTrue("Make sure toString returns correct value!", pete.toString().equals(expected));
    }
}
