package solid.DIP.goodcode;

public class EmailService implements  NotificationChannel{
    @Override
    public void send() {
        System.out.println("sending email");
    }
}
