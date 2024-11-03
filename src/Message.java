public interface Message {
    public String getMessage();
    public void setMessage(String message);
    public User getFromUser();
    public void setFromUser(User user);
    public void setToUser(User user);
    public User getToUser();
    public boolean equals(Object message);
    public String toString();
    public Message convertToMessage(String message);
}