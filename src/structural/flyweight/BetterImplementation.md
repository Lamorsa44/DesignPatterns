To provide a "perfect" demonstration of the Flyweight pattern, we need to address the missing piece from the previous example: the separation of **Intrinsic** (shared) and **Extrinsic** (unique) state.

In this improved version, the `Flower` object no longer knows *where* it is in the garden. Instead, the `Garden` (client) passes the coordinates to the `Flower` only when it needs to be drawn.

### 1. The Flyweight (Intrinsic State)
The `Flower` class now contains only the data that is shared (the `name` and the "heavy" creation logic). Notice the `draw` method, which accepts the extrinsic state as parameters.

```java
package structural.flyweight;

public class Flower {
    // Intrinsic State: Shared across all instances of the same type
    private final String name;

    public Flower(String name) {
        this.name = name;
        System.out.printf("[System] Resource Intensive: Loading texture and model for '%s'...\n", name);
        try {
            Thread.sleep(2000); // Simulate heavy resource loading
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // The extrinsic state (x, y) is passed in from the outside
    public void draw(int x, int y) {
        System.out.printf("Drawing %s at coordinates (%d, %d). Memory Address: %s\n", 
                name, x, y, Integer.toHexString(System.identityHashCode(this)));
    }
}
```

### 2. The Flyweight Factory
The factory ensures that we never create two objects for the same flower type.

```java
package structural.flyweight;

import java.util.HashMap;
import java.util.Map;

public class FlowerFactory {
    private static final Map<String, Flower> flowerCache = new HashMap<>();

    public static Flower getFlower(String name) {
        return flowerCache.computeIfAbsent(name, Flower::new);
    }
}
```

### 3. The Client (Extrinsic State Management)
The `Garden` class is responsible for maintaining the unique data (where each flower is). It uses the shared `Flower` objects to perform actions.

```java
package structural.flyweight;

import java.util.ArrayList;
import java.util.List;

public class Garden {
    // A simple record to hold extrinsic state
    record FlowerPlacement(int x, int y, Flower flower) {}

    private final List<FlowerPlacement> plantedFlowers = new ArrayList<>();

    public void plantFlower(String name, int x, int y) {
        // Retrieve the shared flyweight
        Flower type = FlowerFactory.getFlower(name);
        // Store the flyweight along with its unique (extrinsic) state
        plantedFlowers.add(new FlowerPlacement(x, y, type));
    }

    public void render() {
        for (FlowerPlacement placement : plantedFlowers) {
            placement.flower().draw(placement.x(), placement.y());
        }
    }

    public static void main(String[] args) {
        Garden garden = new Garden();

        // Planting many flowers, but only 2 actual Flower objects will be created
        garden.plantFlower("Sunflower", 10, 20);
        garden.plantFlower("Sunflower", 50, 75);
        garden.plantFlower("Sunflower", 100, 10);
        
        garden.plantFlower("Rose", 0, 0);
        garden.plantFlower("Rose", 15, 15);

        System.out.println("\n--- Starting Render ---");
        garden.render();
    }
}
```

### Why this is a "Perfect" Demonstration:

1.  **Clear State Division:** It distinguishes between what is **internal** to the object (the name/type) and what is **external** (the specific coordinates).
2.  **Memory Efficiency:** If you were to plant 10,000 Sunflowers, you would still only have **one** `Flower` object in memory. The 10,000 pairs of coordinates are much "lighter" to store than 10,000 heavy objects.
3.  **Correct Interface:** The `draw(x, y)` method demonstrates the standard Flyweight practice: the shared object provides a method that accepts extrinsic state to perform context-aware operations.
4.  **Factory Pattern:** It uses a `Map` (specifically `computeIfAbsent`) which is the industry-standard way to implement the Flyweight caching logic. 

This implementation accurately reflects how game engines (like rendering a forest with thousands of trees) or text editors (sharing character glyphs) use the Flyweight pattern.