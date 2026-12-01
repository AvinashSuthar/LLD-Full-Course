package behavioral.state.goodCode;

public class Car implements  TransportationMode{
    @Override
    public void getETA() {
        System.out.println("ETA for car");
    }

    @Override
    public void getDirection() {
        System.out.println("Direction for car");

    }
}
