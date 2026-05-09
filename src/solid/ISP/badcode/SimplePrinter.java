package solid.ISP.badcode;

public class SimplePrinter implements Machine{
    @Override
    public void scan() {
        System.out.println("scanning the doc");
    }

    @Override
    public void print() {
        throw new RuntimeException("not supported");
    }

    @Override
    public void copy() {
        throw new RuntimeException("not supported");

    }
}
