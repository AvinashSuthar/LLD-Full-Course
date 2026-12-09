package creational.factory.goodCode;

public class VehicleFactory {

    public static Vehicle getVehicle(Vehicles vehicles){
        switch (vehicles){
            case CAR -> {
                return new Car();
            }
            case BIKE -> {
                return new Bike();
            }
            default -> {
                throw new RuntimeException();
            }
        }

    }

}
