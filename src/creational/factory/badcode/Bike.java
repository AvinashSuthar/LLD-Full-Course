package creational.factory.badcode;

public class Bike implements Vehicle{
    @Override
    public void deliver() {
        System.out.println("deliver by bike");
    }
}
