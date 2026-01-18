public class Car {
    private final String model;
    private final String color;
    private final String plate;

    public Car(String model, String color, String plate) {
        this.model = model;
        this.color = color;
        this.plate = plate;
    }

    public String getModel() { return model; }
    public String getColor() { return color; }
    public String getPlate() { return plate; }

    public String getDescription() {
        return color + " " + model + " (" + plate + ")";
    }
}
