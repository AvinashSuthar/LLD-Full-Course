package behavioral.mediator.goodcode;

public class User {
   private String name;
   private ChatMediator chatRoom;

    public User(String name, ChatMediator chatRoom) {
        this.name = name;
        this.chatRoom = chatRoom;
    }
    public void sendMessage(String msg){
        chatRoom.sendMessage(msg, this);
    }
    public void receiveMessage(String msg , User sender){
        System.out.println(this.name + " receiving " + msg + " from " + sender.name);
    }
}
