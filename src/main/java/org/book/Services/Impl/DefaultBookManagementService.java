package org.book.Services.Impl;

import org.book.Enttities.Book;
import org.book.Exception.BookNotFoundException;
import org.book.Enttities.Event;
import org.book.Enttities.Inventory;
import org.book.Services.BookRepository;
import org.book.Services.ManagementService;
import org.book.Services.SearchService;

import java.util.List;

public class DefaultBookManagementService implements ManagementService {

    private final BookRepository bookRepository;
    private SearchService searchService;

    public DefaultBookManagementService(BookRepository bookRepository,SearchService searchService){
        this.bookRepository = bookRepository;
        this.searchService = searchService;
    }


    @Override
    public Book addBook(Book book, Inventory inventory, long count) {
        // TODO : Implement the count
        book.setInventory(inventory);
        bookRepository.addBook(book);
        searchService.Index(
                new Event(List.of(book), List.of())
        );
        return book;
    }

    @Override
    public Book removeBookIfExists(Book book, Inventory inventory, long count) {
        if(bookRepository.removeBook(book) > 0){
            return book;
        }
        searchService.Index(
                new Event(List.of(),List.of(book))
        );;
        throw new BookNotFoundException("Book Not found with Id:"+book.getBookId());
    }
}
