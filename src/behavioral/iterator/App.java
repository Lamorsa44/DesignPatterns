package behavioral.iterator;

public class App {
    static void main() {
        var india = new Country("India");
        var poland = new Country("Poland");
        var nigeria = new Country("Nigeria");
        var canada = new Country("Canada");
        var argentina = new Country("Argentina");
        CountryCollection countries = new CountryCollection(india, poland, nigeria, canada, argentina);
        countries.forEach(System.out::println);
    }
}
