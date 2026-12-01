package behavioral.template;

public class JSONParser extends DataParser{
    @Override
    protected void read() {
        System.out.println("Reading JSON file");
    }

    @Override
    protected void extract() {
        System.out.println("Extracting JSON file");
    }

    @Override
    protected void transform() {
        System.out.println("Transforming JSON file");
    }
}
