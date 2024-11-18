/**
 * TextMessage Class
 * <p>
 * This class represents a text-only message. It implements the Message interface
 * and provides methods to set and get message content, sender, and recipient.
 *
 * @author Preetham Yerragudi
 * @version 11/03/2024
 */
public class TextMessage implements Message {

    // The text content of the message
    private String message;

    // The user who will receive the message
    private User toUser;

    // The user who sent the message
    private User fromUser;

    /**
     * Constructs a new TextMessage with specified message content, sender, and recipient.
     *
     * @param message  the text content of the message
     * @param fromUser the sender of the message
     * @param toUser   the recipient of the message
     */
    public TextMessage(String message, User fromUser, User toUser) {
        this.message = message;
        this.fromUser = fromUser;
        this.toUser = toUser;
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
     * Sets the message content.
     *
     * @param message a String containing the new message content
     */
    public void setMessage(String message) {
        this.message = message;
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
     * Sets the recipient of the message.
     *
     * @param user a User object representing the new recipient
     */
    public void setToUser(User user) {
        this.toUser = user;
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
     * Sets the sender of the message.
     *
     * @param user a User object representing the new sender
     */
    public void setFromUser(User user) {
        this.fromUser = user;
    }

    /**
     * Checks if this TextMessage is equal to another object.
     *
     * @param obj the object to be compared
     * @return true if the specified object is equal to this TextMessage; false otherwise
     */
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof TextMessage)) {
            return false;
        }
        TextMessage other = (TextMessage) obj;
        return this.message.equals(other.getMessage())
                && this.fromUser.equals(other.getFromUser())
                && this.toUser.equals(other.getToUser());

    }

    /**
     * Returns a string representation of the TextMessage.
     *
     * @return a String representing this TextMessage, formatted with sender, recipient,
     * and message content
     */
    public String toString() {
        return String.format("%s-%s-> %s", fromUser.toString(), toUser.toString(), message);
    }
}
