package org.book.Services;

import org.book.Enttities.Book;
import org.book.Enttities.Inventory;

public interface ManagementService {
    Book addBook(Book book, Inventory inventory,long count);
    Book removeBookIfExists(Book book,Inventory inventory,long count);
}
