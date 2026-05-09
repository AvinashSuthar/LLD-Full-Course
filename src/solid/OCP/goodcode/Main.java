package solid.OCP.goodcode;

public class Main {
    static void main() {
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        PaymentMethod creditCard = new CreditCard();
        PaymentMethod UPI = new UPI();
        paymentProcessor.processPayment(creditCard, 12);
        paymentProcessor.processPayment(UPI, 12);
    }
}
