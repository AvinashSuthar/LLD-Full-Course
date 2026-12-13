package creational.builder.badcode;

public class House {
    private String color;
    private String roof;
    private String foundation;
    private String structure;


    private boolean hasSwimmingPool;
    private boolean hasGarden;


    public House(String color, String roof, String foundation, String structure) {
        this.color = color;
        this.roof = roof;
        this.foundation = foundation;
        this.structure = structure;
    }

    public House(boolean hasSwimmingPool) {
        this.hasSwimmingPool = hasSwimmingPool;
    }

    public House(boolean hasSwimmingPool, boolean hasGarden) {
        this.hasSwimmingPool = hasSwimmingPool;
        this.hasGarden = hasGarden;
    }

    @Override
    public String toString() {
        return "House{" +
                "color='" + color + '\'' +
                ", roof='" + roof + '\'' +
                ", foundation='" + foundation + '\'' +
                ", structure='" + structure + '\'' +
                ", hasSwimmingPool=" + hasSwimmingPool +
                ", hasGarden=" + hasGarden +
                '}';
    }
}
