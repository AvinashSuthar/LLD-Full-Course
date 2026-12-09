package creational.singleton.goodCode;

public class Main {
    static void main() {

        AppSettings appSettings = AppSettings.getInstance();

        AppSettings appSettings2 = AppSettings.getInstance();

        System.out.println(appSettings == appSettings2 );

    }
}
