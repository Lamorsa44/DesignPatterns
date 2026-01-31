package structural.flyweight;

public class Flower {
    private final String name;

    public Flower(String name) {
        this.name = name;
        System.out.printf("Creating %s object\n", name);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.printf("Done creating %s object\n", name);
    }

    public String getName() {
        return name;
    }
}
