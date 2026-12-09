package creational.factory.goodCode;

public class Main {
    static void main() {
        Vehicle car = VehicleFactory.getVehicle(Vehicles.BIKE);
        car.deliver();
    }
}
