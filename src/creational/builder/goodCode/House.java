package creational.builder.goodCode;

public class House {
    private String color;
    private String roof;
    private String foundation;
    private String structure;


    private boolean hasSwimmingPool;
    private boolean hasGarden;

    public House(HouseBuilder builder) {
        this.color = builder.color;
        this.roof = builder.roof;
        this.foundation = builder.foundation;
        this.structure = builder.structure;
        this.hasSwimmingPool= builder.hasSwimmingPool;
        this.hasGarden = builder.hasGarden;
    }

    static class HouseBuilder{
        private String color;
        private String roof;
        private String foundation;
        private String structure;


        private boolean hasSwimmingPool;
        private boolean hasGarden;

        public HouseBuilder(String color, String roof, String foundation, String structure) {
            this.color = color;
            this.roof = roof;
            this.foundation = foundation;
            this.structure = structure;
        }


        public HouseBuilder setSwimmingPool(boolean hasSwimmingPool){
            this.hasSwimmingPool = hasSwimmingPool;
            return this;
        }

        public HouseBuilder setGarden(boolean hasGarden){
            this.hasGarden = hasGarden;
            return this;
        }
        public House build(){
            return new House(this);
        }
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
