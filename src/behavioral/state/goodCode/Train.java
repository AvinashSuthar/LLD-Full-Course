package behavioral.state.goodCode;

public class Train implements TransportationMode{
    @Override
    public void getETA() {
        System.out.println("ETA for train");
    }

    @Override
    public void getDirection() {
        System.out.println("Direction for train");

    }
}
