package structural.bridge;

public interface Color {
    default String getColor() {
        return this.getClass().getSimpleName();
    }
}
