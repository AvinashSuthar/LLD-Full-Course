package behavioral.mediator.goodcode;

import java.util.ArrayList;
import java.util.List;

public class ChatRoom implements ChatMediator{
    List<User> users = new ArrayList<>();



    @Override
    public void sendMessage(String msg , User sender) {
        for(User user: users){
            if(user != sender){
                user.receiveMessage(msg, sender);
            }
        }
    }

    @Override
    public void addUser(User user) {
        users.add(user);
    }

    @Override
    public void removeUser(User user) {
        users.remove(user);
    }
}
