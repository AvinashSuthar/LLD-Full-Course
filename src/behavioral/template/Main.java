package behavioral.template;

public class Main {
    static void main() {
        DataParser csvParser  = new CSVParser();

        DataParser jsonParser  = new JSONParser();

        jsonParser.parse();
        csvParser.parse();

    }
}
