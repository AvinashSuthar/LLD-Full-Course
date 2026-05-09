package solid.OCP.goodcode;

public class UPI implements PaymentMethod{
    @Override
    public void pay(double amount) {
        System.out.println("making payment via UPI");
    }
}
