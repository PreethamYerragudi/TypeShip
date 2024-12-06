import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * TextMessageTests.java
 * <p>
 * A class with test cases for the TextMessagae.java class
 * <p>
 * Purdue University - CS180 - Fall 2024
 *
 * @author Preetham Yerragudi
 * @version 11/03/2024
 */
class TextMessageTests {

    private User sender;
    private User recipient;
    private TextMessage textMessage;

    @BeforeEach
    void setUp() {
        // Initialize sender, recipient, and text message before each test
        sender = new User("senderUsername", "12345", true, false);
        recipient = new User("recipientUsername", "123456", true, false);
        textMessage = new TextMessage("Hello, this is a test message!", sender, recipient);
    }

    @Test
    void testGetMessage() {
        // Check that the message content is correct
        assertEquals("Hello, this is a test message!", textMessage.getMessage());
    }

    @Test
    void testSetMessage() {
        // Change and verify the message content
        textMessage.setMessage("New message content.");
        assertEquals("New message content.", textMessage.getMessage());
    }

    @Test
    void testGetToUser() {
        // Verify the recipient of the message
        assertEquals(recipient, textMessage.getToUser());
    }

    @Test
    void testSetToUser() {
        // Update and verify the recipient of the message
        User newRecipient = new User("newRecipientUsername", "2222", true, false);
        textMessage.setToUser(newRecipient);
        assertEquals(newRecipient, textMessage.getToUser());
    }

    @Test
    void testGetFromUser() {
        // Verify the sender of the message
        assertEquals(sender, textMessage.getFromUser());
    }

    @Test
    void testSetFromUser() {
        // Update and verify the sender of the message
        User newSender = new User("newSenderUsername", "223", true, false);
        textMessage.setFromUser(newSender);
        assertEquals(newSender, textMessage.getFromUser());
    }

    @Test
    void testEquals() {
        // Test equality with an identical TextMessage
        TextMessage anotherMessage = new TextMessage("Hello, this is a test message!", sender, recipient);
        assertEquals(textMessage, anotherMessage);

        // Test inequality with different messages
        TextMessage differentMessage = new TextMessage("Different message", sender, recipient);
        assertNotEquals(textMessage, differentMessage);
    }

    @Test
    void testToString() {
        // Verify the string representation of the message
        String expectedString = String.format("%s-%s-> %s", sender.toString(), recipient.toString(),
                "Hello, this is a test message!");
        assertEquals(expectedString, textMessage.toString());
    }
}
