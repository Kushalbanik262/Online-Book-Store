package org.book.Services.Impl;

import org.book.Enttities.Book;
import org.book.Services.BookRepository;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryBookRepository extends BookRepository {
    private final Map<Book,Long> books;

    public InMemoryBookRepository(){
        books = new ConcurrentHashMap<>();
    }

    public Set<Book> getAllBooks(){
        return books.keySet();
    }

    public long getBookCount(Book book){
        return books.getOrDefault(book,0l);
    }

    public void addBook(Book book){
        books.put(book,books.getOrDefault(book,0l) + 1);
    }

    public long removeBook(Book book){
        books.put(book,books.getOrDefault(book,0l) - 1);
        if(books.get(book) <= 0){
            books.remove(book);
            return 0;
        }
        return books.get(book);
    }
}
