package behavioral.strategy;

public class Main {
    static void main() {
        PaymentSystem paymentSystem = new PaymentSystem();
        paymentSystem.setPaymentStrategy(new UPIPayment());
        paymentSystem.pay(10);
        paymentSystem.setPaymentStrategy(new CreaditCard());
        paymentSystem.pay(20);
    }

}
