package creational.singleton.badcode;

public class Main {
    static void main() {

        AppSettings appSettings = new AppSettings();
        AppSettings appSettings2 = new AppSettings();
        System.out.println(appSettings.getDbUrl());
        System.out.println(appSettings.getPass());
        System.out.println(appSettings2.getDbUrl());
        System.out.println(appSettings2.getPass());
        System.out.println(appSettings== appSettings2);
    }
}
