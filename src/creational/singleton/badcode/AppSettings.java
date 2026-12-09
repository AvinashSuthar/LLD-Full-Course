package creational.singleton.badcode;

public class AppSettings {

    private String dbUrl;
    private String pass;
    public AppSettings() {
        this.dbUrl = "asdfasdf";
        this.pass = "password";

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
