package structural.flyweight;

import java.util.HashMap;
import java.util.Map;

public class FlowerFactory {
    private static final Map<String, Flower> flowers = new HashMap<>();

    public static Flower getFlower(String name) {
        return flowers.computeIfAbsent(name, Flower::new);
    }
}
