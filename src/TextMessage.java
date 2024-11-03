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
        return String.format("%s-%s: %s\n",fromUser.getUsername(),toUser.getUsername(),message);
    }
}
