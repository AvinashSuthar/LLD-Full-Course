package solid.LSP.badcode;

public class ReadOnly extends  File{
    public void write(){
        throw new RuntimeException("unsupported method");
    }
}
