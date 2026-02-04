package org.book.Services.Impl;

import org.book.Enttities.*;
import org.book.Exception.BookNotFoundException;
import org.book.Exception.OrderProcessingException;
import org.book.Services.BookRepository;
import org.book.Services.OrderService;
import org.book.Services.PaymentService;
import org.book.Services.SearchService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public class DefaultOrderService implements OrderService {
    private final PaymentService paymentService;
    private final SearchService searchService;
    private final BookRepository bookRepository;

    public DefaultOrderService(PaymentService paymentService,
                               SearchService searchService,
                               BookRepository bookRepository){
        this.paymentService = paymentService;
        this.searchService = searchService;
        this.bookRepository = bookRepository;
    }


    /**
     * Place an order by selected books and a payment
     *
     * @param books
     * @param user
     * @param payment
     * @return the order
     */
    @Override
    public Order placeOrder(List<Book> books,final  User user, final Payment payment) {
        if(books.isEmpty() || user == null || payment == null || payment.getPaymentStatus() != PAYMENT_STATUS.SUCCESSFUL){
            throw new OrderProcessingException("Can't Process order");
        }
        updateDataBase(books,-1);
        return new Order(
                "ORDER_"+ UUID.randomUUID().toString(),
                user,
                books,
                List.of(payment),
                LocalDateTime.now()
        );
    }

    private void updateDataBase(List<Book> books,int count){
        for(Book book : books){
            // Fetch if DB has no books
            if((bookRepository.getBookCount(book) == 0 && count < 0)){
                throw new BookNotFoundException("Can't place order as book not found");
            }
            if(count > 0){bookRepository.addBook(book);}
            else{bookRepository.removeBook(book);}
        }

        triggerEvent(count > 0,books);
    }

    /**
     * trigger event after Db modification
     * @param addition
     * @param books
     */
    private void triggerEvent(boolean addition,List<Book> books){
        if(!addition) {
            searchService.Index(
                    new Event(List.of(), books)
            );
        }
        else{
            searchService.Index(
                    new Event(books,List.of())
            );
          }
        }

    /**
     * Cancel order if exists
     *
     * @param order
     */
    @Override
    public Order cancelOrder(Order order) {
        paymentService.declinePayment(order.getPayments().get(0));
        List<Book> books = order.getBooks();
        updateDataBase(books,+1);
        order.setOrderStatus(ORDER_STATUS.CANCELLED);
        return order;
    }
}
