package solid.ISP.badcode;

public class MultipurposePrinter implements Machine{
    @Override
    public void scan() {
        System.out.println("scanning");
    }

    @Override
    public void print() {
        System.out.println("printing");
    }

    @Override
    public void copy() {
        System.out.println("copying");
    }
}
