package creational.builder.goodCode;

public class Main {
    static void main() {

        House house = new House.HouseBuilder("red" , "tiles" , "concrete" , "wood")
                .setGarden(true)
                .setSwimmingPool(true)
                .build();
        System.out.println(house);
    }
}
