package structural.bridge;

public abstract class Shape {
    protected Color color;

    public Shape(Color color) {
        this.color = color;
    }

    public void printProperties() {
        System.out.printf("Shape: %s | Color: %s\n", getShape(), color.getColor());
    }

    public String getShape() {
        return this.getClass().getSimpleName();
    }
}
