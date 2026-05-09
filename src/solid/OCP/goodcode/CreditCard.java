package solid.OCP.goodcode;

public class CreditCard implements PaymentMethod{

    @Override
    public void pay(double amount) {
        System.out.println("making payment via creditcard");
    }
}
