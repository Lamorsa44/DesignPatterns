package behavioral.iterator;

import java.util.Iterator;

public class CountryIterator implements Iterator<Country> {
    private final CountryCollection collection;
    private int index = 0;

    public CountryIterator(CountryCollection collection) {
        this.collection = collection;
    }

    @Override
    public boolean hasNext() {
        return index < collection.countries().size();
    }

    @Override
    public Country next() {
        if (!hasNext()) return null;
        return collection.countries().get(index++);
    }
}
