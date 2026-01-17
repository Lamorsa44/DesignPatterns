package creational.builder;

public class Main {
    static void main() {
        System.out.printf("Hello Builder:\n%s\n", new House.HouseBuilder()
                .setAddress("123 Main St")
                .setNumber(123)
                .setState("NYC")
                .setCity("Jersey City")
                .setZip("42069")
                .build());
        System.out.printf("Hello Builder:\n%s", new House.HouseBuilder()
                .setAddress("321 Not-Main St")
                .setNumber(321)
                .setIntNumber(420)
                .setState("Lobe to u")
                .setCity("Hel to u")
                .setZip("69420")
                .build());
    }
}