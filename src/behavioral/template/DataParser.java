package behavioral.template;

public abstract class DataParser {
    public final void parse(){
        read();
        validate();
        extract();
        transform();
        save();
    }
    protected abstract void read();
    protected abstract void extract();
    protected abstract void transform();

    protected void validate(){
        System.out.println("validating data");
    }
    protected void save(){
        System.out.println("saving data");
    }
}
