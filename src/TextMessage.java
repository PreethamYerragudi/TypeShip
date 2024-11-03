public class TextMessage implements Message {
    private String message;
    private User toUser;
    private User fromUser;
    public TextMessage(String message, User fromUser, User toUser) {
        this.message = message;
        this.fromUser = fromUser;
        this.toUser = toUser;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public User getToUser(){
        return toUser;
    }

    public boolean equals(Object message) {
        if(message instanceof TextMessage) {
            return this.message.equals(((TextMessage)message).getMessage())
                    && this.fromUser.equals(((TextMessage)message).getFromUser())
                    && this.toUser.equals(((TextMessage)message).getToUser());
        }
        return false;
    }

    public void setToUser(User user){
        this.toUser = user;
    }
    public User getFromUser(){
        return fromUser;
    }

    public void setFromUser(User user){
        this.fromUser = user;
    }
    public String toString(){
        return String.format("%s-%s-> %s\n",fromUser.toString(),toUser.toString(),message);
    }

    public static Message convertToMessage(String message) {
        String[] content = message.split("-> ");
        String msg = content[1];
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
        return new TextMessage(msg, fromUser, toUser);
    }
}
