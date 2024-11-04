// import statements here (if any)

import java.util.Objects;

/**
 * Message Interface
 *
 * This interface provides methods to get and set message content, sender, and recipient.
 * It also includes a utility method to convert a String into a Message object
 *
 * @author Preetham Yerragudi
 * @version 11/03/2024
 */
public interface Message {

    /**
     * Gets the message content.
     *
     * @return a String representing the message content
     */
    public String getMessage();

    /**
     * Sets the message content.
     *
     * @param message a String containing the new message content
     */
    public void setMessage(String message);

    /**
     * Gets the user who sent the message.
     *
     * @return a User object representing the sender
     */
    public User getFromUser();

    /**
     * Sets the user who sent the message.
     *
     * @param user a User object representing the sender
     */
    public void setFromUser(User user);

    /**
     * Sets the user who will receive the message.
     *
     * @param user a User object representing the recipient
     */
    public void setToUser(User user);

    /**
     * Gets the user who will receive the message.
     *
     * @return a User object representing the recipient
     */
    public User getToUser();

    /**
     * Compares this message with another object for equality.
     *
     * @param message the object to be compared
     * @return true if the object is equal to this message; false otherwise
     */
    public boolean equals(Object message);

    /**
     * Returns a string representation of the message.
     *
     * @return a String representing this message
     */
    public String toString();

    /**
     * Converts a formatted String into a Message object. If the string contains an 
     * "ImagePath", it creates a PhotoMessage; otherwise, it creates a TextMessage.
     *
     * @param message a formatted String representing the message
     * @return a Message object (either TextMessage or PhotoMessage) based on the content
     */
    public static Message convertToMessage(String message) {

        // Check if the message contains an image path, indicating it's a PhotoMessage
        if (message.contains("ImagePath")) {

            // Split the message content and retrieve the message and image path
            String[] content = message.split("-> ");
            String msg = content[1].substring(0, content[1].indexOf("<") - 1);
            String imagePath = content[1].substring(content[1].indexOf("ImagePath:") + 10, content[1].lastIndexOf(">"));

            // Split and parse the users involved in the message (from and to)
            String[] users = content[0].split("-");
            String[] fromUserContent = users[0].split(", ");
            String[] toUserContent = users[1].split(", ");

            // Create the fromUser and toUser objects using parsed information
            User fromUser = new User(
                    fromUserContent[0].substring(6),
                    fromUserContent[1],
                    Boolean.parseBoolean(fromUserContent[2].substring(11)),
                    Boolean.parseBoolean(fromUserContent[3].substring(21))
            );
            User toUser = new User(
                    toUserContent[0].substring(6),
                    toUserContent[1],
                    Boolean.parseBoolean(toUserContent[2].substring(11)),
                    Boolean.parseBoolean(toUserContent[3].substring(21))
            );

            // Return a new PhotoMessage object with parsed message and image path
            return new PhotoMessage(msg, imagePath, fromUser, toUser);

        } else {

            // Split the message content and retrieve the text message
            String[] content = message.split("-> ");
            String msg = content[1];

            // Split and parse the users involved in the message (from and to)
            String[] users = content[0].split("-");
            String[] fromUserContent = users[0].split(", ");
            String[] toUserContent = users[1].split(", ");

            // Create the fromUser and toUser objects using parsed information
            User fromUser = new User(
                    fromUserContent[0].substring(6),
                    fromUserContent[1],
                    Boolean.parseBoolean(fromUserContent[2].substring(11)),
                    Boolean.parseBoolean(fromUserContent[3].substring(21))
            );
            User toUser = new User(
                    toUserContent[0].substring(6),
                    toUserContent[1],
                    Boolean.parseBoolean(toUserContent[2].substring(11)),
                    Boolean.parseBoolean(toUserContent[3].substring(21))
            );

            // Return a new TextMessage object with the parsed message
            return new TextMessage(msg, fromUser, toUser);
        }
    }
}
