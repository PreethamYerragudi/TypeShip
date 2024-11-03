public interface Message {
    public String getMessage();
    public void setMessage(String message);
    public User getFromUser();
    public void setFromUser(User user);
    public void setToUser(User user);
    public User getToUser();
    public boolean equals(Object message);
    public String toString();
    public static Message convertToMessage(String message){
        if(message.contains("ImagePath")){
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
        }else{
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
}