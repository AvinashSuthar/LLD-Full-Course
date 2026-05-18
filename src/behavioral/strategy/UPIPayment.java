package behavioral.strategy;

public class UPIPayment implements PaymentStrategy{

    @Override
    public void pay(int amt) {
        System.out.println("paying via upi");
    }
}
