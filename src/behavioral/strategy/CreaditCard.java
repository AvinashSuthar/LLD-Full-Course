package behavioral.strategy;

public class CreaditCard implements PaymentStrategy{


    @Override
    public void pay(int amt) {
        System.out.println("making payemnt via creadit card");
    }
}
