import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * PhotoMessageTests.java
 * <p>
 * A class with test cases for the PhotoMessagae.java class
 * <p>
 * Purdue University - CS180 - Fall 2024
 *
 * @author Preetham Yerragudi
 * @version 11/03/2024
 */
class PhotoMessageTests {

    private User sender;
    private User recipient;
    private PhotoMessage photoMessage;

    @BeforeEach
    void setUp() {
        // Set up initial sender, recipient, and photo message
        sender = new User("senderUsername"
                , "12345", true, false);
        recipient = new User("recipientUsername"
                , "123456", true, false);
        photoMessage = new PhotoMessage("Hello, this is a test message!"
                , "img.jpg", sender, recipient);
    }

    @Test
    void testGetMessage() {
        // Test retrieving the message content
        assertEquals("Hello, this is a test message!", photoMessage.getMessage());
    }

    @Test
    void testSetMessage() {
        // Test updating the message content
        photoMessage.setMessage("New message content.");
        assertEquals("New message content.", photoMessage.getMessage());
    }

    @Test
    void testGetToUser() {
        // Test retrieving the recipient
        assertEquals(recipient, photoMessage.getToUser());
    }

    @Test
    void testSetToUser() {
        // Test updating the recipient
        User newRecipient = new User("newRecipientUsername"
                , "2222", true, false);
        photoMessage.setToUser(newRecipient);
        assertEquals(newRecipient, photoMessage.getToUser());
    }

    @Test
    void testGetFromUser() {
        // Test retrieving the sender
        assertEquals(sender, photoMessage.getFromUser());
    }

    @Test
    void testSetFromUser() {
        // Test updating the sender
        User newSender = new User("newSenderUsername"
                , "223", true, false);
        photoMessage.setFromUser(newSender);
        assertEquals(newSender, photoMessage.getFromUser());
    }

    @Test
    void testEquals() {
        // Test equality with another identical PhotoMessage
        PhotoMessage anotherMessage = new PhotoMessage("Hello, this is a test message!"
                , "img.jpg", sender, recipient);
        assertEquals(photoMessage, anotherMessage);

        // Test non-equality with different attributes
        PhotoMessage differentMessage = new PhotoMessage("Different message"
                , "image.jpg", sender, recipient);
        assertNotEquals(photoMessage, differentMessage);
    }

    @Test
    void testToString() {
        // Test the string representation of the photo message
        String expectedString = String.format("%s-%s-> %s <ImagePath:%s>"
                , sender.toString(), recipient.toString(), "Hello, this is a test message!", "img.jpg");
        assertEquals(expectedString, photoMessage.toString());
    }
}
