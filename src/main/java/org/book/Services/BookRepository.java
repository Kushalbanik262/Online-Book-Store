package org.book.Services;

import org.book.Enttities.Book;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public abstract class BookRepository {
    public abstract Set<Book> getAllBooks();
    public abstract void addBook(Book book);
    public abstract long removeBook(Book book);
    public abstract long getBookCount(Book book);
}
