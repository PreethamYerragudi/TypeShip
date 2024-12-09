# **Team Project \- CS 180 \#5**
Preetham Yerragudi, Sabine Kanz, Colleen Li, Venkata Chelliboyina
**Compiling and Running**

Run the Server.java class, then run the ClientGUI.java class. All of our user input runs through buttons and text input through JFrames and JOptionPanes. Therefore, this cannot be run on Vocareum, and it must be tested through an external source. 

**Submission**

All members worked on the ClientGUI.java and updated the Server.java class. We all tested the program by trying to break the program; we opened multiple ClientGUIs, provided inputs, and clicked buttons to ensure that the program worked as intended. We also traced our code to debug and ensure that the right functionalities were being executed.

| Preetham Yerragudi | Submitted Vocareum Workspace |
| :---- | :---- |
| Ven Chelliboyina | Submitted Video Presentation and Report |

| Functionality | ClientGUI.java Class | Server.java Class |
| :---- | :---- | :---- |
| Starting page | User chooses between two buttons. The user can choose to “log in” or “create an account”.  Choosing “log in,” the client sends a boolean true to the server. Choosing “create account,” the client sends a boolean false to the server. | The server takes the boolean value to either run the check for logging in or signing up. |
| Logging In | The user enters their username and password in text boxes. Upon pressing the “log in” button, the user sends the inputted username and password to the server. JOptionPane appears if the username or password was incorrect. The user is sent to the homepage screen if logging in is successful. | The server checks that the username and the password are correct in order to log in.   |
| Signing Up/Create Account | The user enters the username they want and chooses a password for their account. The username and password is sent to the server for processing. JOptionPane if the username is already taken. If creation of the user/account is successful, the user is sent to the homepage | The server checks that the username is not already taken. When a new account is created, the account is added to the database |
| Homepage | Displays the existing, open chats that the current user has with other users by receiving the name of the users from the server. Displays buttons to “See Friends”, “See Blocked”, “Friend Requests”, “Search” | Server sends the users that the current user has open chats with. Server awaits a user action. |
| Existing Chats  \*located on the Homepage\* | Displays users that the current user already has a chat with and an “open chat” button. Clicking the “open chat” sends the command to open the chat with the specified user to the server. Then, the user is sent to the chat/messaging screen with the specified user. The client reads what is sent from the server to populate the chat log. | Server reads the “open chat” command, then the server processes the chat with the specified user. Server sends the chat log with the existing messages to the client. |
| See Friends \*located on the Homepage\* | Displays the usernames of the current user’s friends (which are read from the Server) and a “view user” button. Clicking the “view user” button sends the command to open the selected user’s profile to the server. Then, the user is sent to the selected user’s profile page. | Server reads the command to see friends, and sends to the client all of the current user’s friends. Server awaits a user action. |
| See Blocked \*located on the Homepage\* | Displays the usernames of the current user’s blocked users (which are read from the Server) and an “unblock” button. Clicking the “unblock” button sends the command to unblock the specified user to the server. A JOptionPane is shown to inform the user of the choice they made. Then, the user is automatically sent back to the homepage. | Server reads the command to see blocked, and sends to the client all of the current user’s blocked users. Server awaits a user action. If the user sends the command to unblock a specified user, the server processes the information to unblock the user in the database.  |
| Friend Requests \*located on the Homepage\* | Displays the username of users who sent friend requests to the current user. There are accept and reject buttons for the user to select. Clicking the “accept” button sends the command to accept the friend request to the server. A JOptionPane is shown to inform the user of the choice they made. Then the user is sent back to the homepage. Clicking the “reject” button sends the command to reject the friend request to the server. A JOptionPane is shown to inform the user of the choice they made. Then the user is sent back to the homepage | Server reads the command to see friend requests, and sends to the client the incoming friend requests for the current user. Server awaits a user action. If the user sends the command to accept or reject the friend request, the server processes the information by changing the specified user to a friend status or not. |
| Search \*located on the Homepage\* | Displays a search bar. Displays a button to search and/or cancel search. A JScrollPane displays all the users of the program (which are populated by reading the usernames sent from the Server), which is updated upon searching. Clicking the “Search” button sends the command to search for usernames to the server. Client sends the searched text to the server for processing. Client updates the JScrollPane with usernames containing the searched text by reading the usernames sent from the server. Clicking “Cancel Search” updates the JScrollPane to display all the users of the program (which are populated by reading the usernames sent from the Server), which is updated upon searching. | Server reads all the users in the program’s database and sends the usernames to the client. Server awaits a user action. If the user sends the command to search, the server takes the searched text and sends to the client the names containing the searched text. |
| Friend/Send Friend Request  \*located on user profile or results of Search\* | Client sends to the server that they would like to send a friend request to the specified user. JOptionPane shows if the request was sent successfully or not. | Server processes the friend request and sends it to the user being requested. |
| Block \*located on user profile or results of Search” | Client sends to the server that they would like to block a specified user. JOptionPane shows if the block was successful or not. | Server processes the block and updates it in the database. |
| Message/Chat \*accessed from “open chat” in existing chats or from an user’s profile\* | Displays a refresh button for the chat. Displays the chat log. Displays a text box for the user’s message along with “send” and “delete” buttons. Clicking the refresh button, the client sends to the server the command to send over all updated texts. Client updates the chat log by populating the JScrollPane with the text messages. When clicking the delete button, the client sends the inputted text to the server. A JOptionPane shows successful or unsuccessful deletion. When clicking the send button, the client sends the inputted text to the server and updates the chat/JScrollPane with their message. A JOptionPane shows if sending was successful or not. | Server reads the “open chat” command, then the server processes the chat with the specified user. Server sends the chat log to the client. Server awaits user action.  If the server receives the command to refresh, the server sends the chat log to the client. If the server receives the command to delete, the server deletes the first occurrence of the message (received from the client) from the text file/chat. If the server receives the command to send, the server adds the message (received from the client) to the text file/chat. |


## **Phase 2**
All of our user input currently runs through JOptionPane panels, not the terminal, so this cannot be run on Vocareum, it must be tested through an external source. We purposely did this so as to begin planning ahead for Phase 3\.

Sabine Kanz \- worked on Client.java, specifically asking the user if they want to create a new user or login to an existing one, what happens if they log into an existing one, coded the main display buttons (so if a player chooses to search with other users, chat with other users, block users, or send a friend request to users), and what happens if a user chooses to block another user. Then Colleen and I collaborated together on what happens if a user chooses to chat with another user. Also worked on ReadMe

Colleen Li \- worked on Client.java, specifically if a user chooses to create a new user, and then what happens if a user chooses to friend another user, and what happens if a user chooses to search for another user. Then Sabine and I collaborated together on what happens if a user chooses to chat with another user. Also worked on ReadMe

Venkata Chelliboyina \- worked on Server.java, wrote code for sending User data relating to creating new chats, getting list of people the user is currently chatting with, and to message existing users. Me and Preetham worked on ensuring data was being sent in the proper order between sockets and server sockets, and I changed the file in UserDatabase to an object file to more properly send object packets to and from the server and client, rather than Strings representing user data. Also worked on ReadMe

Preetham Yerragudi \- Turned in code to Vocareum, worked on Server.java, wrote code for sending and receiving friend requests, logging in users from the server side, creating new accounts for non-existing users, and ensuring usernames don’t already exist on the server. Debugged edge cases for logging in, such as invalid strings, blocking users that have already been blocked, and null pointer exceptions when trying to start a chat with someone. Tested everyone’s code together after modifications were done.

| Functionality | Client.java Class | Server.java Class |
| :---- | :---- | :---- |
| Logging in | User chooses between “creating a new user” or “logging into an existing account” | If the client is creating a new user, the server checks that the username is not already taken If a new account is created, the account is added to the database Ensures that the username and the password are correct in order to log in |
| Add Friend | User enters the name of the user they want to be friends with.  Friend request will be sent if the user is not blocked and not already a friend. User will be re-prompted if an error occurs | Server checks that the user exists and that the user is not already a friend. Returns to the client if the request was sent successfully or not. |
| Search User | User enters the name of an user they want to find. Shows error if the user is not found (based off of feedback from the server) User will be re-prompted if an error occurs | Server uses the findUser() method from the userDatabase class to find the user, then checks if the user exists. Returns true if the user does exist, and returns the name and information about the user if the user exists |
| Block User | User enters the name of the user that they want to block. Displays the error and the reason for the error if an error occurs. Reprompts user if an error occurs. Shows “Blocking Success” if the user was blocked successfully.  | Server checks that the user exists, that the user is not already blocked, and that the user is not trying to block themselves. Returns to the client if blocking was successful or the error that occurred. |
| Chat | User can choose to create a new chat or chat with an existing user (that they already have a chat with). If the user wants to start a new chat, user will enter the name of the user they want to start a new chat with. If the user wants the user wants to message an existing user (that they already have a chat with), they are given the option to either delete a message or send a message. Then the user inputs the message that they want to either delete/send. | If create new chat was selected, server checks the user that the new chat is to be created with exists, fails if not. If it does, it creates a new chat with them with a new Message file. If open existing chat is selected, finds existing chat and makes sure it exists. If delete a message is selected, calls the deleteMessage method and updates message file accordingly. If send a message is selected, processes message entered and calls sendMessage. |
| See Friend Requests | Users select this option and is given a dropdown of their friend requests. They are able to accept or deny the friend request.  | Server checks that the user exists and checks that the user is not friending themselves.  |
| See Friends | User selects this option and is given a list of their current friends | Server runs through the database file to check which users are friends. Returns the users until keyword “END” to the client. |
| See Blocked Users | User selects this option to see a list of users that are currently blocked to them | Server runs through the database file to check which users are blocked. Returns the users until keyword “END” to the client. |
| File To String (UserDatabase method) | N/A | Converts contents of instance field File into a String, and returns that String. Reads file using ObjectInputStream, as file is an Object file. |
| Rewrite File (UserDatabase method) | N/A | Updates file with any updates or modifications made to the instance field ArrayList ‘allusers’. |



## **Phase 1**

## **Description**

Our phase 1 consists of four main branches that we worked on, and eventually merged together. Our Message branch handles creation, deletion, and modification of messages between users. Our User branch handles creation, and modification of Users, implemented using various methods described below. Our UserDatabase branch handles adding, accessing, and removing users from a common database that will soon be linked to a server, and it is being coded to be thread-safe. Our messageDatabase branch takes care of the database that will store all the messages in a thread-safe manner, and will also soon be linked to a server. 

Sabine Kanz \- created and developed User.java, UserInterface.java, and TestCaseUser.java

* test cases for the user class are stored in CS180-TeamProject/src/TestCaseUser.java

Venkata Chelliboyina \- created and developed UserDatabaseInterface.java, UserDatabase.java, and RunUserDatabaseTest.java

* Test cases for the UserDatabase class are stored in CS180-TeamProject/src/RunUserDatabaseTest.java

Preetham Yerragudi \- created and developed Message.java, TextMessage.java, and PhotoMessage.java

* Test cases for the TextMessage and PhotoMessage classes are stored in CS180-TeamProject/src/PhotoMessageTests.java and CS180-TeamProject/src/TextMessageTests.java

Colleen Li \- created and developed MessageDatabaseInterface.java and MessageDatabase.java

* Test cases for the MessageDatabase class is stored in CS180-TeamProject/src/MessageDatabaseTests.java

Message.java (Interface)

| String getMessage() | Get the message content. Return a String representing the message content |
| :---- | :---- |
| void setMessage(String message) | Sets the message content. Param: message a String containing the new message content |
| User getFromUser() | Gets the user who sent the message. Return a User object representing the sender |
| void setFromUser(User user) | Sets the user who sent the message. Param:  user a User object representing the sender |
| void setToUser(User user) |  Sets the user who will receive the message. Param: User a User object representing the recipient |
| User getToUser() | Gets the user who will receive the message. Return a User object representing the recipient |
| boolean equals(Object message) | Compares this message with another object for equality Param: message the object to be compared Return true if the object is equal to this message; false otherwise |
| String toString() | Returns a string representation of the message. Returns a  String representing this message |
| static Message convertToMessage(String message) | Converts a formatted String into a Message object. If the string contains an "ImagePath", it creates a PhotoMessage; otherwise, it creates a TextMessage. Param: message a formatted String representing the message Returns a Message object (either TextMessage or PhotoMessage) based on the content |

MessageDatabaseInterface.java (Interface)

**Methods** 

| boolean readAllUsers() | Reads file of users (and information of the users); returns true if read successfully, false if not |
| :---- | :---- |
| boolean readFilesPerUserChat()  | Reads file of txt files corresponding to chats; returns true if read successfully, false if not |
| boolean sendToUsersOnly(String message)  | adds message to each chat (txt files) if user is classified as user; skips blocked users; returns true if sent, false if not |
|  boolean sendToFriendsOnly(String message) | adds message to each chat (txt files) if user is friend; friends shouldn't be blocked; returns true if sent, false if not |
| boolean sendToAll(String message)  | adds message to each chat (txt files)- friends and users; skips blocked users; returns true if sent, false if not |
| String findChat(User user)  | finds if there is a chat with the user; returns txt file of the chat with the user if found |
| boolean createChat(User user)  | creates a new chat with the user; returns true if chat is successfully created, false if not |
| boolean deleteChat(User user)  | deletes chat with the user; returns true if chat is successfully deleted, false if not |
| boolean readChat(User user)  | writes chat (all messages) with specified User into outputOfChat txt file; returns true if writing chat into txt file was successful, false if not |

MessageDatabase.java (Class implements MessageDatabase Interface)

**Instance Fields**

| String fileOfUsersIn | text file of every user in the form \[“username”, blocked/active, user/friend\] |
| :---- | :---- |
| ArrayList\<String\> userArrayList | ArrayList of each line of the fileOfUsersIn file |
| String filesPerUserChatIn | text file of txt files of the current user with another user’s chat in the form \[“currentUser”, “username” (that is being sent to), txtFile (for the chat between the two users)\] |
| ArrayList\<String\> chatArrayList | ArrayList of each line of the filesPerUserChatIn file |
| String outputOfChat | text file that the chat will be written into |

**Constructors**

| MessageDatabase(String fileOfUsersIn, String filesPerUserChatIn, String outputOfChat)  | Constructs MessageDatabase object taking in txt file of users information, txt file of chats, and the output file that will be written into. |
| :---- | :---- |

**Methods** 

| boolean readAllUsers() | Reads file of users (and information of the users); returns true if read successfully, false if not |
| :---- | :---- |
| boolean readFilesPerUserChat()  | Reads file of txt files corresponding to chats; returns true if read successfully, false if not |
| boolean sendToUsersOnly(String message)  | adds message to each chat (txt files) if user is classified as user; skips blocked users; returns true if sent, false if not |
|  boolean sendToFriendsOnly(String message) | adds message to each chat (txt files) if user is friend; friends shouldn't be blocked; returns true if sent, false if not |
| boolean sendToAll(String message)  | adds message to each chat (txt files)- friends and users; skips blocked users; returns true if sent, false if not |
| String findChat(User user)  | finds if there is a chat with the user; returns txt file of the chat with the user if found |
| boolean createChat(User user)  | creates a new chat with the user; returns true if chat is successfully created, false if not |
| boolean deleteChat(User user)  | deletes chat with the user; returns true if chat is successfully deleted, false if not |
| boolean readChat(User user)  | writes chat (all messages) with specified User into outputOfChat txt file; returns true if writing chat into txt file was successful, false if not |

PhotoMessage.java (Class)

**Instance Fields**

| String message | The text content of the message |
| :---- | :---- |
| String imagePath | The file path of the image associated with the message |
| User toUser | The user who will receive the message |
| User fromUser | The user who sent the message |

**Constructors**

| PhotoMessage(String message, String imagePath, User toUser, User fromUser)  | Constructs a new PhotoMessage with specified message content, image path, sender, and recipient.      \* @param message the text content of the message      \* @param imagePath the file path of the image associated with the message      \* @param toUser the recipient of the message      \* @param fromUser the sender of the message |
| :---- | :---- |

**Methods** 

| String getMessage()  | Gets the message content.      \*      \* @return a String representing the message content |
| :---- | :---- |
| User getToUser()  | Gets the recipient of the message.      \*      \* @return a User object representing the recipient |
| User getFromUser() | Gets the sender of the message.      \*      \* @return a User object representing the sender |
| void setMessage(String message)  | Sets the message content.      \*      \* @param message a String containing the new message content |
| void setToUser(User toUser)  | Sets the recipient of the message.      \*      \* @param toUser a User object representing the new recipient |
| void setFromUser(User fromUser)  | Sets the sender of the message.      \*      \* @param fromUser a User object representing the new sender |
| String getImagePath()  | Gets the file path of the image associated with the message.      \*      \* @return a String representing the image file path |
| void setImagePath(String imagePath)  | Sets the file path of the image associated with the message.      \*      \* @param imagePath a String representing the new image file path |
| boolean equals(Object obj) | Checks if this PhotoMessage is equal to another object.      \*      \* @param obj the object to be compared      \* @return true if the specified object is equal to this PhotoMessage; false otherwise |
| String toString() | Returns a string representation of the PhotoMessage.      \*      \* @return a String representing this PhotoMessage, formatted with sender, recipient,      \*         message content, and image path |

TextMessage.java (Class implements Message)

**Instance Fields**

| String message | The text content of the message |
| :---- | :---- |
| User toUser | The user who will receive the message |
| User fromUser | The user who sent the message |

**Constructors**

| TextMessage(String message, User fromUser, User toUser)  |  Constructs a new TextMessage with specified message content, sender, and recipient.      \*      \* @param message the text content of the message      \* @param fromUser the sender of the message      \* @param toUser the recipient of the message      \*/ |
| :---- | :---- |

**Methods** 

| String getMessage()  | Gets the message content.      \*      \* @return a String representing the message content |
| :---- | :---- |
| User getToUser()  |      \* Gets the recipient of the message.      \*      \* @return a User object representing the recipient      \*/ |
| User getFromUser() |      \* Gets the sender of the message.      \*      \* @return a User object representing the sender |
| void setMessage(String message)  | Sets the message content.      \*      \* @param message a String containing the new message content |
| void setToUser(User toUser)  |  Sets the recipient of the message.      \*      \* @param user a User object representing the new recipient |
| void setFromUser(User fromUser)  | Sets the sender of the message.      \*      \* @param user a User object representing the new sender |
| boolean equals(Object obj) |      \* Checks if this TextMessage is equal to another object.      \*      \* @param obj the object to be compared      \* @return true if the specified object is equal to this TextMessage; false otherwise |
| String toString() | Returns a string representation of the TextMessage.      \*      \* @return a String representing this TextMessage, formatted with sender, recipient,      \*         and message content |

User.java (Class implements UserInterface)

**Instance Fields**

| ArrayList\<User\> friends | an ArrayList of friended Users |
| :---- | :---- |
| ArrayList\<User\> blocked | an ArrayList of blocked Users |
| ArrayList\<User\> peopleDMing | an ArrayList of Users with whom the current User has DM'd with |
| ArrayList\<File\> DMFiles | a parallel ArrayList of file names that correspond with Users the current User has previously DM'd |
| String username | username of the User |
| String password | password of the User |
| boolean verified | holds location to where photo for profile photo is stored |
| boolean messageRestriction | a boolean stating whether the user restricts messages to only friends or allows all users to exchange DMs with current user. true means restricted to friends, false means all users can exchange DMs with current user |

**Constructors**

| public User() | default constructor, initializes username and password to blank strings, initializes ArrayLists to empty ArrayLists, initializes booleans to false, and the pfpLocation to null |
| :---- | :---- |
| User(String username, String password, boolean verified, boolean messageRestriction)  | Constructor with parameters: username set to String username, password set to String password, verified set to boolean verified, messageRestriction set to boolean messageRestriction |

**Methods** 

| String getUsername() | returns username of User |
| :---- | :---- |
| void setUsername(String username) | sets username of User to parameter String username |
| String getPassword()  | returns password of User |
| void setPassword(String password) | sets password of User to parameter String password |
| boolean getVerified()  | returns verification status of User |
| void setVerified(boolean verified) | sets verification status of User to parameter boolean verified |
|  boolean getMessageRestriction()  | returns message restriction of User |
| void setMessageRestriction(boolean messageRestriction) | sets messageRestriction of user to parameter boolean messageRestriction |
| String getPfpLocation() | returns pfpLocation of User |
| void setPfpLocation(String pfpLocation) | sets pfpLocation of User to parameter String pfpLocation |
| boolean addFriend(User f, boolean repeat)  | adds User f to current user's friends list, and adds current user to User f's friends list automatically. returns boolean based on whether method was successful or not, will return false if user f has been blocked. repeat parameter is utilized to prevent users constantly being added back and forth |
| public boolean addFriend(User f)  | overloaded method that simplifies usage of method so that programmers don't have to worry about the boolean repeat |
| boolean removeFriend(User f)  | removes User f from friends ArrayList |
| ArrayList\<User\> getFriends() | returns friends ArrayList |
| ArrayList\<User\> getBlocked()  | returns blockedUsers ArrayList |
| boolean addBlockedUser(User u) | adds User u to the blocked ArrayList. returns true if successful, false otherwise. Automatically removes User u from friends list if friends list contains user U |
| boolean removeBlockedUser(User u) | removes user from blocked ArrayList. returns true if successful |
| boolean sendMessage(Message message) | this sends Message message parameter to the toUser and writes it into the DM File. returns true if successful |
| boolean deleteMessage(Message message) | removes a message from the DM File. returns true if successful |
| ArrayList\<User\> getPeopleDMing() | returns ArrayList of who current user is DMing |
|  ArrayList\<File\> getDMFiles() | returns ArrayList of the user files |
| boolean addPeopleDMing(User u, String filename, boolean repeat) | adds User u to the peopleDMing ArrayList. Additionally, adds the filename to the parallel ArrayList DMFiles. returns true if successful. The repeat parameter is to break any constant loops of adding users repeatedly into the respective friends ArrayLists |
| void addPeopleDMing(User u, String filename) | overloaded method for the addPeopleDMing, decreases complexity for the programmer so that they do not need to remember whether this is a repeat addition or not |
| boolean isFriend(User u)  | returns whether User u and current user are friends |
| boolean equals(User u) | 2 users are equal if the username, pass, verified, & messageRestriction are equal. Doesn't check any arrayLists. returns true if they are equal |
| String toString() | returns toString of a User |

UserInterface.java (Interface)

**Methods** 

| String getUsername() | returns username of User |
| :---- | :---- |
| void setUsername(String username) | sets username of User to parameter String username |
| String getPassword()  | returns password of User |
| void setPassword(String password) | sets password of User to parameter String password |
| boolean getVerified()  | returns verification status of User |
| void setVerified(boolean verified) | sets verification status of User to parameter boolean verified |
|  boolean getMessageRestriction()  | returns message restriction of User |
| void setMessageRestriction(boolean messageRestriction) | sets messageRestriction of user to parameter boolean messageRestriction |
| boolean addFriend(User f, boolean repeat)  | adds User f to current user's friends list, and adds current user to User f's friends list automatically. returns boolean based on whether method was successful or not, will return false if user f has been blocked. repeat parameter is utilized to prevent users constantly being added back and forth |
| public boolean addFriend(User f)  | overloaded method that simplifies usage of method so that programmers don't have to worry about the boolean repeat |
| boolean removeFriend(User f)  | removes User f from friends ArrayList |
| ArrayList\<User\> getFriends() | returns friends ArrayList |
| ArrayList\<User\> getBlocked()  | returns blockedUsers ArrayList |
| boolean addBlockedUser(User u) | adds User u to the blocked ArrayList. returns true if successful, false otherwise. Automatically removes User u from friends list if friends list contains user U |
| boolean removeBlockedUser(User u) | removes user from blocked ArrayList. returns true if successful |
| boolean sendMessage(Message message) | this sends Message message parameter to the toUser and writes it into the DM File. returns true if successful |
| boolean deleteMessage(Message message) | removes a message from the DM File. returns true if successful |
| ArrayList\<User\> getPeopleDMing() | returns ArrayList of who current user is DMing |
|  ArrayList\<File\> getDMFiles() | returns ArrayList of the user files |
| boolean addPeopleDMing(User u, String filename, boolean repeat) | adds User u to the peopleDMing ArrayList. Additionally, adds the filename to the parallel ArrayList DMFiles. returns true if successful. The repeat parameter is to break any constant loops of adding users repeatedly into the respective friends ArrayLists |
| boolean isFriend(User u)  | returns whether User u and current user are friends |
| boolean equals(User u) | 2 users are equal if the username, pass, verified, & messageRestriction are equal. Doesn't check any arrayLists. returns true if they are equal |
| String toString() | returns toString of a User |

UserDatabaseInterface.java (Interface)

**Methods** 

| void readUsers(String filename) | fills allUsers arrayList with data from a file, data arranged by one user per line |
| :---- | :---- |
| viewUser(String username) | finds the User with given username in the database, returns the toString of that User |
| void addUser(User newUser) | adds the given user to the database |
| ArrayList\<User\> getVerifiedOnly() | creates a new ArrayList filled with only verified users, returns the ArrayList |
| User findUser(String username) | returns the user with the given username |

UserDatabase.java (Class implements UserDatabaseInterface)

**Instance Fields**

| static ArrayList\<User\> allUsers | ArrayList of all the users in the database |
| :---- | :---- |
| static Object mainLock \= new Object() | Used for making all methods that modify 'allUsers' thread-safe |

**Constructors**

| public UserDatabase() | Just initializes the allUsers ArrayList, it’s still blank at this point |
| :---- | :---- |

**Methods** 

| void readUsers(String filename) | Reads all users in a file, formatted by Strings in each line in the file, in the same format as the String in a user constructor\! Reads them into the ArrayList instance field allUsers. Inputted file should be formatted as username,password,verified,messageRestriction |
| :---- | :---- |
| void readUsers(ArrayList\<User\> givenUsers) | Same method as above, but it takes an ArrayList of users instead of a fileName |
| String viewUser(String username) | Returns a string with the information of a user, returns "user not found" if username isn't in ArrayList |
| void addUser(User newUser) | Adds the given User to static field ArrayList allUsers |
| void addUsers(ArrayList\<User\> usersToAdd) | Adds given Users to static field ArrayList allUsers (PLURAL version of previous methods) |
| void addUsers(String filename) | Adds given Users to static field ArrayList allUsers (overloaded method, this one takes a file of formatted User data, made Thread-Safe |
| ArrayList\<User\> getVerifiedOnly()  | Creates and returns a new ArrayList filled only with users from "allUsers" that are verified |
| User findUser(String username) | Returns User from allUsers with given username |
| String getAllUsersString() | Returns a String containing formatted user data for every user in allUsers |
| ArrayList\<User\> getAllUsers() | Returns the ArrayList allUsers directly |
| boolean removeUser(String username) | removes the FIRST user from allUsers with the given username |
