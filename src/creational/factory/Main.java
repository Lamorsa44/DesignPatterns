package creational.factory;

import java.util.Scanner;

public class Main {
    private static final PetFactory factory = new PetFactory();

    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Type: cat, dog, rat");
        while (scanner.hasNext()) {
            System.out.println(factory.createPet(scanner.next()).getAnimal());
        }
    }
}
