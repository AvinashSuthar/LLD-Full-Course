package solid.SRP.badcode;

public class Invoice {
    private double amount;

    public Invoice(double amount) {
        this.amount = amount;
    }

    public void generateInvoice(){
        System.out.println("generating invoice");
    }

    public void saveToDB(){
        System.out.println("saving to db");
    }

    public void sendEmail(){
        System.out.println("sending email");
    }

}
