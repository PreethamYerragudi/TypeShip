import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TextMessageTests {

    private User sender;
    private User recipient;
    private TextMessage textMessage;

    @BeforeEach
    void setUp() {
        sender = new User("senderUsername", "12345", true, false);
        recipient = new User("recipientUsername", "123456", true, false);
        textMessage = new TextMessage("Hello, this is a test message!", sender, recipient);
    }

    @Test
    void testGetMessage() {
        assertEquals("Hello, this is a test message!", textMessage.getMessage());
    }

    @Test
    void testSetMessage() {
        textMessage.setMessage("New message content.");
        assertEquals("New message content.", textMessage.getMessage());
    }

    @Test
    void testGetToUser() {
        assertEquals(recipient, textMessage.getToUser());
    }

    @Test
    void testSetToUser() {
        User newRecipient = new User("newRecipientUsername", "2222", true, false);
        textMessage.setToUser(newRecipient);
        assertEquals(newRecipient, textMessage.getToUser());
    }

    @Test
    void testGetFromUser() {
        assertEquals(sender, textMessage.getFromUser());
    }

    @Test
    void testSetFromUser() {
        User newSender = new User("newSenderUsername", "223", true, false);
        textMessage.setFromUser(newSender);
        assertEquals(newSender, textMessage.getFromUser());
    }

    @Test
    void testEquals() {
        TextMessage anotherMessage = new TextMessage("Hello, this is a test message!", sender, recipient);
        assertEquals(textMessage, anotherMessage);
        TextMessage differentMessage = new TextMessage("Different message", sender, recipient);
        assertNotEquals(textMessage, differentMessage);
        TextMessage differentFromUser = new TextMessage("Hello, this is a test message!", new User(), recipient);
        assertNotEquals(textMessage, differentMessage);
        TextMessage differentToUser = new TextMessage("Hello, this is a test message!", sender, new User());
        assertNotEquals(textMessage, differentMessage);
    }

    @Test
    void testToString() {
        String expectedString = String.format("%s-%s-> %s", sender.toString(), recipient.toString(), "Hello, this is a test message!");
        assertEquals(expectedString, textMessage.toString());
    }
}
