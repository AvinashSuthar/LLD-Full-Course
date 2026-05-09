package solid.ISP.goodcode;

public class SimplePrinter implements Printer{
    @Override
    public void print() {
        System.out.println("printing");
    }
}
