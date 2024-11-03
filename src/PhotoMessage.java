public class PhotoMessage implements Message{
    private String message;
    private String imagePath;
    private User toUser;
    private User fromUser;

    public PhotoMessage(String message, String imagePath, User toUser, User fromUser) {
        this.message = message;
        this.imagePath = imagePath;
        this.toUser = toUser;
        this.fromUser = fromUser;
    }

    public String getMessage() {
        return message;
    }
    public User getToUser() {
        return toUser;
    }
    public User getFromUser() {
        return fromUser;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public void setToUser(User toUser) {
        this.toUser = toUser;
    }
    public void setFromUser(User fromUser) {
        this.fromUser = fromUser;
    }
    public String getImagePath() {
        return imagePath;
    }
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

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

    public String toString() {
        return String.format("%s-%s-> %s <ImagePath:%s>\n",fromUser.getUsername(),toUser.getUsername(),message,imagePath);
    }

    public static Message convertToMessage(String message) {
        String[] content = message.split("-> ");
        String msg = content[1].substring(0, content[1].indexOf("<")-1);
        String imagePath = content[1].substring(content[1].indexOf("ImagePath:")+1,content[1].lastIndexOf(">"));
        String[] users = content[0].split("-");
        String[] fromUserContent = users[0].split(", ");
        String[] toUserContent = users[1].split(", ");
        User fromUser = new User(fromUserContent[0].substring(6),
                fromUserContent[1],
                Boolean.parseBoolean(fromUserContent[2].substring(11)),
                Boolean.parseBoolean(fromUserContent[3].substring(21)));
        User toUser = new User(toUserContent[0].substring(6),
                toUserContent[1],
                Boolean.parseBoolean(toUserContent[2].substring(11)),
                Boolean.parseBoolean(toUserContent[3].substring(21)));
        return new PhotoMessage(msg, imagePath, fromUser, toUser);
    }
}
