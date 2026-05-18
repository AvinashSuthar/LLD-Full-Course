package behavioral.observer;

public class MobileDisplay implements Observer{

    @Override
    public void update(int temp) {
        System.out.println("mobile temp " + temp);
    }
}
