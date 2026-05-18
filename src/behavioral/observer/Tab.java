package behavioral.observer;

public class Tab implements Observer{

    @Override
    public void update(int temp) {
        System.out.println("temp on tab" + temp);
    }
}
