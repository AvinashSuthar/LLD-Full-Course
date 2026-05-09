package solid.DIP.goodcode;

public class NotificationService {
    NotificationChannel notificationChannel;

    public NotificationService(NotificationChannel notificationChannel){
        this.notificationChannel = notificationChannel;
    }

    public void notifyUser(){
        notificationChannel.send();
    }
}
