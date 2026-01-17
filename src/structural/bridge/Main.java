package structural.bridge;

import java.util.stream.Stream;

public class Main {
    static void main() {
        Stream.of(
                new Square(new Red()),
                new Circle(new Blue()),
                new Triangle(new Green())
        ).forEach(Shape::printProperties);
    }
}
