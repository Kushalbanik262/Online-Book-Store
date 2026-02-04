package org.book.Services.Impl;

import org.book.Enttities.Book;
import org.book.Enttities.Constants;
import org.book.Enttities.Event;
import org.book.Services.BookRepository;
import org.book.Services.SearchService;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Basic In memory Search and Indexing
 */
public class IndexAndSearchService implements SearchService {
    private final BookRepository bookRepository;
    private final Map<String, Map<String,Set<Book>>> booksWithMappedProperties;


    public IndexAndSearchService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
        booksWithMappedProperties = new ConcurrentHashMap<>();
    }

    @Override
    public List<Book> search(String property, String value) {
        return
                booksWithMappedProperties
                        .getOrDefault(property,new HashMap<>())
                        .getOrDefault(value.toLowerCase(),new HashSet<>())
                        .stream()
                        .filter((book -> bookRepository.getBookCount(book) > 0))
                        .toList();
    }

    @Override
    public void Index(Event event) {
        if(!event.getBooksAdded().isEmpty()){
            event.getBooksAdded().forEach(this::indexBook);
        }

        if(!event.getBooksRemoved().isEmpty()){
            event.getBooksRemoved().forEach(this::removeIndexBook);
        }
    }

    private void removeIndexBook(Book book){
        if(bookRepository.getBookCount(book) > 0){return;}
        for(String property : Constants.properties){
            if(book.getMetaDatas().containsKey(property)){
                booksWithMappedProperties
                        .getOrDefault(property,new ConcurrentHashMap<>())
                        .getOrDefault(book.getMetaDatas().get(property),new HashSet<>())
                        .remove(book);
                if(booksWithMappedProperties.containsKey(property) && booksWithMappedProperties.get(property).isEmpty()){
                    booksWithMappedProperties.remove(property);
                }
            }
        }
    }

    /**
     * Index this book with the properties
     * @param book
     */
    private void indexBook(Book book){
        if(bookRepository.getBookCount(book) == 0){return;}

        for(String property : Constants.properties){
            if(book.getMetaDatas().containsKey(property)){
                booksWithMappedProperties
                        .computeIfAbsent(property,s->new ConcurrentHashMap<>())
                        .computeIfAbsent(book.getMetaDatas().get(property),s->new HashSet<>())
                        .add(book);
            }
        }
    }
}
