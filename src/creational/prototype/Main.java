package creational.prototype;

public class Main {
    static void main() {
        var person = new Person("Bob", new Pet("Fluffy"));
        var person2 = person.clone();
        person2.setName("Sue");
        person2.getPet().setName("Spot");
        System.out.println(person);
        System.out.println(person2);
    }
}

interface Prototype {
    Prototype clone();
}

class Person implements Prototype {
    private String name;
    private Pet pet;

    public Person(String name, Pet pet) {
        this.name = name;
        this.pet = pet;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Pet getPet() {
        return pet;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }

    @Override
    public Person clone() {
        return new Person(this.name, this.pet.clone());
    }

    @Override
    public String toString() {
        return "%s and %s".formatted(name, pet.getName());
    }
}

class Pet implements Prototype {
    private String name;

    Pet(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public Pet clone() {
        return new Pet(this.name);
    }
}
