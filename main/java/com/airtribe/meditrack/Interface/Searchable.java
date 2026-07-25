package main.java.com.airtribe.meditrack.Interface;

import java.util.List;
import java.util.function.Predicate;

public interface Searchable<T> {

    List<T> getAll();

    default List<T> search(Predicate<T> predicate) {

        return getAll()
                .stream()
                .filter(predicate)
                .toList();
    }

    default T searchFirst(Predicate<T> predicate) {

        return getAll()
                .stream()
                .filter(predicate)
                .findFirst()
                .orElse(null);
    }

}