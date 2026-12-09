package creational.singleton.goodCode;

public class AppSettings {

    private String dbUrl;
    private String pass;
    private static AppSettings instance;
    private AppSettings() {
        this.dbUrl = "asdfasdf";
        this.pass = "password";

    }

    public static AppSettings getInstance(){
        if(instance == null){
            instance = new AppSettings();
        }
        return instance;
    }

    public String getDbUrl() {
        return dbUrl;
    }

    public void setDbUrl(String dbUrl) {
        this.dbUrl = dbUrl;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }
}
