package creational.factory;

public interface Pet {
    enum NONE implements Pet {
        INSTANCE;
        @Override
        public String getAnimal() {
            return "No pet";
        }
    }
    class Rat implements Pet {}
    class Dog implements Pet {}
    class Cat implements Pet {}

    default String getAnimal() {
        return this.getClass().getSimpleName();
    }
}
