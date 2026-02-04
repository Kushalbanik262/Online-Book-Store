package org.book.Services;

import org.book.Enttities.Book;
import org.book.Enttities.Order;
import org.book.Enttities.Payment;
import org.book.Enttities.User;

import java.util.List;

public interface OrderService {
    /**
     * Place an order by selected books and a payment
     * @return the order
     */
    Order placeOrder(List<Book> books, User user, Payment payment);

    /**
     * Cancel order if exists
     */
    Order cancelOrder(Order order);
}
