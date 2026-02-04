package org.book.Services;

import org.book.Enttities.Book;
import org.book.Enttities.Event;

import java.util.List;

public interface SearchService {
    List<Book> search(String property,String value);

    void Index(Event event);
}
