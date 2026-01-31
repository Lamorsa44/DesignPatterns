package behavioral.iterator;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public record CountryCollection(List<Country> countries) implements Iterable<Country> {
    public CountryCollection(Country... countries) {
        this(Arrays.asList(countries));
    }

    @Override
    public Iterator<Country> iterator() {
        return new CountryIterator(this);
    }
}
