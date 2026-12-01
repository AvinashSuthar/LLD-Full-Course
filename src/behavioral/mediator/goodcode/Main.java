package behavioral.mediator.goodcode;

public class Main {
    static void main() {
        ChatMediator chatRoom = new ChatRoom();
        User user1 = new User("user1" , chatRoom );
        User user2 = new User("user2" , chatRoom );
        User user3 = new User("user3" , chatRoom );
        chatRoom.addUser(user1);
        chatRoom.addUser(user2);
        chatRoom.addUser(user3);
        user1.sendMessage("heleo");
        chatRoom.removeUser(user3);
        user1.sendMessage("heleo");

    }
}
