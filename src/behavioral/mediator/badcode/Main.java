package behavioral.mediator.badcode;

class User{
    private String name;

    public User(String name) {
        this.name = name;
    }

    public void sendMessage(String msg, User recipient){
        System.out.println(this.name + " sending " + msg + " to " + recipient.name );
    }

}


public class Main {
    static void main() {
        User user1 = new User("user1");
        User user2= new User("user2");
        User user3 = new User("user3");
        user1.sendMessage("heelo " , user2);
        user1.sendMessage("heelo " , user3);
    }
}
