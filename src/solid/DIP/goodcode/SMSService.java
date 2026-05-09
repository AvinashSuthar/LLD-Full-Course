package solid.DIP.goodcode;

public class SMSService implements NotificationChannel{
    @Override
    public void send() {
        System.out.println("sending sms");
    }
}
