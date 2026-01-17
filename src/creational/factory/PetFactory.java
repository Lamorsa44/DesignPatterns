package creational.factory;

import static creational.factory.Pet.*;

public class PetFactory {
    public Pet createPet(String type) {
        return switch (type) {
            case "cat" -> new Cat();
            case "dog" -> new Dog();
            case "rat" -> new Rat();
            default -> NONE.INSTANCE;
        };
    }
}
