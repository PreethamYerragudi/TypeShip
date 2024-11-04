import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PhotoMessageTests {

    private User sender;
    private User recipient;
    private PhotoMessage photoMessage;


    @BeforeEach
    void setUp() {
        sender = new User("senderUsername", "12345", true, false);
        recipient = new User("recipientUsername", "123456", true, false);
        photoMessage = new PhotoMessage("Hello, this is a test message!","img.jpg", sender, recipient);
    }

    @Test
    void testGetMessage() {
        assertEquals("Hello, this is a test message!", photoMessage.getMessage());
    }

    @Test
    void testSetMessage() {
        photoMessage.setMessage("New message content.");
        assertEquals("New message content.", photoMessage.getMessage());
    }

    @Test
    void testGetToUser() {
        assertEquals(recipient, photoMessage.getToUser());
    }

    @Test
    void testSetToUser() {
        User newRecipient = new User("newRecipientUsername", "2222", true, false);
        photoMessage.setToUser(newRecipient);
        assertEquals(newRecipient, photoMessage.getToUser());
    }

    @Test
    void testGetFromUser() {
        assertEquals(sender, photoMessage.getFromUser());
    }

    @Test
    void testSetFromUser() {
        User newSender = new User("newSenderUsername", "223", true, false);
        photoMessage.setFromUser(newSender);
        assertEquals(newSender, photoMessage.getFromUser());
    }

    @Test
    void testEquals() {
        PhotoMessage anotherMessage = new PhotoMessage("Hello, this is a test message!","img.jpg", sender, recipient);
        assertEquals(photoMessage, anotherMessage);
        PhotoMessage differentMessage = new PhotoMessage("Different message","image.jpg", sender, recipient);
        assertNotEquals(photoMessage, differentMessage);
        PhotoMessage differentFromUser = new PhotoMessage("Hello, this is a test message!","image.jpg", new User(), recipient);
        assertNotEquals(photoMessage, differentMessage);
        PhotoMessage differentToUser = new PhotoMessage("Hello, this is a test message!","image.jpg", sender, new User());
        assertNotEquals(photoMessage, differentMessage);
        PhotoMessage differentImage = new PhotoMessage("Hello, this is a test message!","image2.jpg", sender, recipient);
        assertNotEquals(photoMessage, differentMessage);
    }

    @Test
    void testToString() {
        String expectedString = String.format("%s-%s-> %s <ImagePath:%s>", sender.toString(), recipient.toString(), "Hello, this is a test message!", "img.jpg");
        assertEquals(expectedString, photoMessage.toString());
    }
}
