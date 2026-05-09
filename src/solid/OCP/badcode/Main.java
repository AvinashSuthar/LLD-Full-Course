package solid.OCP.badcode;

public class Main {
    static void main() {
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.processPayment("UPI" , 12);
        paymentProcessor.processPayment("debitcard" , 121);
    }

}
