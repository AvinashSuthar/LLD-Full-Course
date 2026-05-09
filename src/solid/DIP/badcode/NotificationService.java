package solid.DIP.badcode;

public class NotificationService {
    EmailService emailService = new EmailService();
    SMSService smsService = new SMSService();

    public void notifyUser(){
        emailService.sendEmail();
        smsService.sendSMS();
    }
}
