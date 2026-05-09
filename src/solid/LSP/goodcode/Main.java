package solid.LSP.goodcode;

public class Main {
    static void main() {
        ReadOnlyFile readOnlyFile = new ReadOnlyFile();
        readOnlyFile.read();
        WriteOnlyfile writeOnlyfile = new WriteOnlyfile();
        writeOnlyfile.write();
        writeOnlyfile.read();
    }
}
