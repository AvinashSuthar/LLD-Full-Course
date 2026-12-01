package behavioral.state.badCode;


enum TransportationMode{
    WALKING, TRAIN, CYCLING,CAR
}

class DirectionService{
    private TransportationMode transportationMode;

    public DirectionService(TransportationMode transportationMode) {
        this.transportationMode = transportationMode;
    }

    public void setTransportationMode(TransportationMode transportationMode) {
        this.transportationMode = transportationMode;
    }

    public void getETA(){
        switch (transportationMode){
            case WALKING -> System.out.println("ETA for walking");
            case CYCLING -> System.out.println("ETA for cycling");
            case CAR -> System.out.println("ETA for car");
            case TRAIN -> System.out.println("ETA for train");
        }

    }
    public void getDirection(){
        switch (transportationMode){
            case WALKING -> System.out.println("Direction for walking");
            case CYCLING -> System.out.println("Direction for cycling");
            case CAR -> System.out.println("Direction for car");
            case TRAIN -> System.out.println("Direction for train");
        }

    }
}

public class Main {
    static void main() {
            DirectionService directionService = new DirectionService(TransportationMode.TRAIN);
            directionService.getDirection();
            directionService.getETA();
            directionService.setTransportationMode(TransportationMode.CAR);
            directionService.getDirection();
            directionService.getETA();
    }
}
