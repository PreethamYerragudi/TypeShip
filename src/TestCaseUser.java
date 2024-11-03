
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
 * @version 10/31/2024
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

    @Test
    public void testAddFriend() {
        final User pete = new User("PurduePete", "BoilerUp!", false, false);
        final User friend = new User("SophiaRocks", "yourMom1234", false,
                false);
        ArrayList<User> petesFriends = new ArrayList<User>();
        petesFriends.add(friend);
        pete.addFriend(friend);
        Assert.assertEquals("Ensure that addFriend works!", petesFriends, pete.getFriends());
        final User basic = new User();
        petesFriends.add(basic);
        pete.addFriend(basic);
    }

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

    @Test
    public void testSendMessageBasic() {
        final User pete = new User("PurduePete", "BoilerUp!", false, false);
        final User friend = new User("SophiaRocks", "yourMom1234", false,
                false);
        TextMessage input = new TextMessage("running test", pete, friend);
        String output = "PurduePete&SophiaRocks-DMFile.txt";
        pete.sendMessage(input);
        String actualOutput = "";
        try (BufferedReader reader = new BufferedReader(new FileReader(output))) {
            String in = "";
            while ((in = reader.readLine()) != null) {
                actualOutput += in + "\n";
            }
        } catch (IOException a) {
            Assert.assertTrue("An IO exception was encountered while reading PurduePete&SophiaRocks-DMFile.txt\n" +
                    "Make sure sendMessage is writing to the given file.", false);
        } catch (Exception e) {
            Assert.assertTrue("An unknown exception was encountered", false);
        }

        Assert.assertTrue("Make sure sendMessage is writing correctly to the file!",
                input.toString().equals(actualOutput));
        //this will throw error if run multiple times & the files containing the DMs are not deleted before running
        // every subsequent time


    }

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

    @Test
    public void testAddPeopleDMing() {
        final User pete = new User("PurduePete", "BoilerUp!", false, true);
        final User tinyTim = new User("Squat", "mouse", false, true);

        pete.addFriend(tinyTim);
        ArrayList<User> expectedPete = new ArrayList<User>();
        expectedPete.add(tinyTim);
        ArrayList<User> expectedTinyTim = new ArrayList<User>();
        expectedTinyTim.add(pete);
        ArrayList<User> actualPete = pete.getFriends();
        ArrayList<User> actualTinyTim = tinyTim.getFriends();

        Assert.assertEquals("Make sure that addPeopleDMing functions correctly!", expectedPete, actualPete);

        Assert.assertEquals("Make sure that when Person A adds Person B to their friend list, Person A is" +
                "also added to Person B's friend list!", expectedTinyTim, actualTinyTim);
    }

    @Test
    public void testEquals() {
        final User pete = new User("PurduePete", "BoilerUp!", false, true);
        final User purduePete = new User("PurduePete", "BoilerUp!", false, true);
        Assert.assertTrue("Make sure the equals method works!", pete.equals(purduePete));
    }

    @Test
    public void testToString() {
        final User pete = new User("PurduePete", "BoilerUp!", false, true);
        String expected = "User: PurduePete, BoilerUp!, verified = false, messageRestriction = true";
        Assert.assertTrue("Make sure toString returns correct value!", pete.toString().equals(expected));
    }
}
