/**
 * PhotoMessage Class
 *
 * This class represents a message that includes both text content and an image path.
 * It implements the Message interface and provides functionality to set and get
 * message content, sender, recipient, and image path.
 *
 * @author Preetham Yerragudi
 * @version 11/03/2024
 */
public class PhotoMessage implements Message {

    // The text content of the message
    private String message;

    // The file path of the image associated with the message
    private String imagePath;

    // The user who will receive the message
    private User toUser;

    // The user who sent the message
    private User fromUser;

    /**
     * Constructs a new PhotoMessage with specified message content, image path,
     * sender, and recipient.
     *
     * @param message the text content of the message
     * @param imagePath the file path of the image associated with the message
     * @param toUser the recipient of the message
     * @param fromUser the sender of the message
     */
    public PhotoMessage(String message, String imagePath, User toUser, User fromUser) {
        this.message = message;
        this.imagePath = imagePath;
        this.toUser = toUser;
        this.fromUser = fromUser;
    }

    /**
     * Gets the message content.
     *
     * @return a String representing the message content
     */
    public String getMessage() {
        return message;
    }

    /**
     * Gets the recipient of the message.
     *
     * @return a User object representing the recipient
     */
    public User getToUser() {
        return toUser;
    }

    /**
     * Gets the sender of the message.
     *
     * @return a User object representing the sender
     */
    public User getFromUser() {
        return fromUser;
    }

    /**
     * Sets the message content.
     *
     * @param message a String containing the new message content
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Sets the recipient of the message.
     *
     * @param toUser a User object representing the new recipient
     */
    public void setToUser(User toUser) {
        this.toUser = toUser;
    }

    /**
     * Sets the sender of the message.
     *
     * @param fromUser a User object representing the new sender
     */
    public void setFromUser(User fromUser) {
        this.fromUser = fromUser;
    }

    /**
     * Gets the file path of the image associated with the message.
     *
     * @return a String representing the image file path
     */
    public String getImagePath() {
        return imagePath;
    }

    /**
     * Sets the file path of the image associated with the message.
     *
     * @param imagePath a String representing the new image file path
     */
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    /**
     * Checks if this PhotoMessage is equal to another object.
     *
     * @param obj the object to be compared
     * @return true if the specified object is equal to this PhotoMessage; false otherwise
     */
    public boolean equals(Object obj) {
        if (obj instanceof PhotoMessage) {
            PhotoMessage other = (PhotoMessage) obj;
            return this.message.equals(other.getMessage())
                    && this.imagePath.equals(other.getImagePath())
                    && this.toUser.equals(other.getToUser())
                    && this.fromUser.equals(other.getFromUser());
        }
        return false;
    }

    /**
     * Returns a string representation of the PhotoMessage.
     *
     * @return a String representing this PhotoMessage, formatted with sender, recipient,
     *         message content, and image path
     */
    public String toString() {
        return String.format("%s-%s-> %s <ImagePath:%s>", fromUser.getUsername(), toUser.getUsername(), message, imagePath);
    }

}
