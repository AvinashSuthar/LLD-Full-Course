package behavioral.template;

public class CSVParser extends DataParser{
    @Override
    protected void read() {
        System.out.println("Reading CSV file");
    }

    @Override
    protected void extract() {
        System.out.println("Extracting CSV file");
    }

    @Override
    protected void transform() {
        System.out.println("Transforming CSV file");
    }
}
