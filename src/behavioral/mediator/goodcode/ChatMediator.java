package behavioral.mediator.goodcode;

public interface ChatMediator {
    void sendMessage(String msg , User sender);
    void addUser(User user);
    void removeUser(User user);
}
