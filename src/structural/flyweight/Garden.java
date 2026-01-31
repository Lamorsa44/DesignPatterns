package structural.flyweight;

import java.util.stream.Stream;

public class Garden {
    static void main() {
        var sunflower1 = FlowerFactory.getFlower("Sunflower");
        var sunflower2 = FlowerFactory.getFlower("Sunflower");
        var sunflower3 = FlowerFactory.getFlower("Sunflower");
        Stream.of(sunflower1, sunflower2, sunflower3).map(Object::toString)
                .forEach(System.out::println);

        var rose1 = FlowerFactory.getFlower("Rose");
        var rose2 = FlowerFactory.getFlower("Rose");
        var rose3 = FlowerFactory.getFlower("Rose");
        Stream.of(rose1, rose2, rose3).map(Object::toString)
                .forEach(System.out::println);
    }
}
