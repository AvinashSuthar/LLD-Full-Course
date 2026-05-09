package solid.OCP.badcode;

public class PaymentProcessor {

    public void processPayment(String paymentMethod , double amount){

        if(paymentMethod.equals("UPI")){
            System.out.println("making payment via upi");
        }else if(paymentMethod.equals("debitcard")){
            System.out.println("making payment via debit");
        }else{
            System.out.println("method not supported");
        }

    }

}
