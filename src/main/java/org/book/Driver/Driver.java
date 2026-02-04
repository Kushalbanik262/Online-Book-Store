package org.book.Driver;

import org.book.Enttities.*;
import org.book.Services.*;
import org.book.Services.Impl.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

// Main Driver Class to Run
public class Driver {

    private BookRepository createBookRepository(){
        return new InMemoryBookRepository();
    }

    public void run(){
        BookRepository bookRepository = createBookRepository();
        SearchService searchService = new IndexAndSearchService(bookRepository);

        ManagementService managementService = new DefaultBookManagementService(bookRepository,searchService);
        PaymentService paymentService = new DefaultPaymentService();

        OrderService orderService = new DefaultOrderService(paymentService,searchService,bookRepository);

        addBooksToRepository(managementService);

        // Now run
        searchAndBuy(searchService,orderService);

        // now search again
        searchAndBuy(searchService,orderService);
    }

    private void searchAndBuy(SearchService searchService,OrderService orderService){
        System.out.println("Searching Book...");
       var result =  searchService.search(Constants.AUTHOR,"RN TAGORE");
        System.out.println(" ------------- Books Found --------------");
        result.forEach(System.out::println);

       User user = new User("User_123","Kushal","kushalbanik93@gmail.com", LocalDateTime.now(),"+91-7980859303");
       Payment payment = new Payment("PAYMENT_"+UUID.randomUUID().toString(),result,user,PAYMENT_STATUS.SUCCESSFUL,PAYMENT_GATEWAY.UPI,100);
       Order order = orderService.placeOrder(result,user,payment);

        System.out.println("[] Order Placed Successfully:" + order.toString());
    }


    private void addBooksToRepository(ManagementService managementService){
        Author author1 = new Author("RN Tagore","RN_"+UUID.randomUUID().toString(),"Kolkata");
        Author author2 = new Author("Bram Strockers","BM_"+UUID.randomUUID().toString(),"London");
        Author author3 = new Author("Chetan Vagat","CH_"+UUID.randomUUID().toString(),"Mumbai");

        Inventory inventory = new Inventory("1234",null);

        Book[] books = new Book[]{
                new Book("BOOK_"+ UUID.randomUUID().toString(),
                        inventory,
                        author1,
                        Map.of(
                                Constants.AUTHOR,author1.getAuthorName().toLowerCase(),
                                Constants.NAME,"Gitanjali",
                                Constants.SUBJECT,"Most famous book for bengalis",
                                Constants.TITLE,"Gitanjali (Song Offerings)"
                        )),
                new Book("BOOK_"+ UUID.randomUUID().toString(),
                        inventory,
                        author2,
                        Map.of(
                                Constants.AUTHOR,author2.getAuthorName().toLowerCase(),
                                Constants.NAME,"Dracula",
                                Constants.SUBJECT,"Epistolary Novel",
                                Constants.TITLE,"Dracula is an 1897 Gothic horror novel by Irish author Bram Stoker"
                        )),
                new Book("BOOK_"+ UUID.randomUUID().toString(),
                        inventory,
                        author3,
                        Map.of(
                                Constants.AUTHOR,author3.getAuthorName().toLowerCase(),
                                Constants.NAME,"Half Girlfriend",
                                Constants.SUBJECT,"Romantic Book",
                                Constants.TITLE,"Half GirlFriend is a romantic book"
                        ))

        };
        Arrays.stream(books)
                .forEach((book -> {
                    managementService.addBook(book,inventory,1);
                }));
    }
}
