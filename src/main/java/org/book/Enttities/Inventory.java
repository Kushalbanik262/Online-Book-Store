package org.book.Enttities;

import org.book.Services.BookRepository;

import java.util.Map;

public class Inventory {
    private final String inventoryId;
    private final BookRepository bookRepository;

    public Inventory(String inventoryId, BookRepository bookRepository) {
        this.inventoryId = inventoryId;
        this.bookRepository = bookRepository;
    }

    private String getInventoryId(){return this.inventoryId;}
    private BookRepository getBookRepository(){return this.bookRepository;}
}
