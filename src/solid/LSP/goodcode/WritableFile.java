package solid.LSP.goodcode;

public class WritableFile extends ReadableFile implements Writable{
    @Override
    public void write() {
        System.out.println("writing to a file");
    }
}
