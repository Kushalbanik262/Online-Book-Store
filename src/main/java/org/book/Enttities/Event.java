package org.book.Enttities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Event {
    private final List<Book> booksAdded;
    private final List<Book> booksRemoved;
    private final LocalDateTime eventTime;

    public Event(List<Book> booksAdded,List<Book> booksRemoved) {
        this.eventTime = LocalDateTime.now();
        this.booksAdded = booksAdded;
        this.booksRemoved = booksRemoved;
    }

    public List<Book> getBooksAdded() {
        return booksAdded;
    }

    public List<Book> getBooksRemoved() {
        return booksRemoved;
    }

    public LocalDateTime eventTime(){
        return this.eventTime;
    }
}
