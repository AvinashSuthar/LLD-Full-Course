package behavioral.observer;

public class TVDisplay implements  Observer{
    @Override
    public void update(int temp) {
        System.out.println("TV temp" + temp);
    }
}
