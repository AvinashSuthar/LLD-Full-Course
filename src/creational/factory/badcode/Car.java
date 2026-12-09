package creational.factory.badcode;

public class Car implements Vehicle{
    @Override
    public void deliver() {
        System.out.println("deliver by car");
    }
}
