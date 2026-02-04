package org.book.Enttities;


import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class Book {
    private final String bookId;
    private final Author  author;
    private final Map<String,String> metaDatas; // ALL the metadatas
    private Inventory inventory;

    public Book(String bookId, Inventory inventory, Author author,Map<String,String> properties) {
        this.bookId = bookId;
        this.inventory = inventory;
        this.author = author;
        this.metaDatas = new ConcurrentHashMap<>(properties);
    }

    public String getBookId() {
        return bookId;
    }

    public void setInventory(Inventory inventory){
        this.inventory = inventory;
    }

    public Author getAuthor() {
        return author;
    }

    public Map<String, String> getMetaDatas() {
        return metaDatas;
    }

    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return Objects.equals(bookId, book.bookId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(bookId);
    }

    @Override
    public String toString() {
        return "Book{" +
                "bookId='" + bookId + '\'' +
                ", author=" + author +
                ", metaDatas=" + metaDatas +
                ", inventory=" + inventory +
                '}';
    }
}
