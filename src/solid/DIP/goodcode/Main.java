package solid.DIP.goodcode;

public class Main {
    static void main() {
        NotificationChannel notificationChannel = new EmailService();
        NotificationChannel notificationChannel1 = new SMSService();

        NotificationService notificationService = new NotificationService(notificationChannel1);
        notificationService.notifyUser();

    }
}
