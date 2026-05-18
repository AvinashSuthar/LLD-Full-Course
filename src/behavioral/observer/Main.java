package behavioral.observer;

public class Main {
    static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();
        Observer mobile = new MobileDisplay();
        Observer tv = new TVDisplay();
        weatherStation.addObserver(mobile);
        weatherStation.addObserver(tv);
        weatherStation.setTemp(10);
        weatherStation.setTemp(12);
        Observer tab = new Tab();
        weatherStation.addObserver(tab);
        weatherStation.setTemp(20);
    }
}
