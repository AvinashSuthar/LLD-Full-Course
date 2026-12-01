package behavioral.state.goodCode;


public class Main {
    static void main() {
        DirectionService directionService = new DirectionService(new Train());
        directionService.getDirection();
        directionService.getETA();
        directionService.setTransportationMode(new Car());
        directionService.getDirection();
        directionService.getETA();
    }
}
