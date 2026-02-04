package org.book.Services;

import org.book.Enttities.Book;
import org.book.Enttities.PAYMENT_GATEWAY;
import org.book.Enttities.Payment;
import org.book.Enttities.User;

import java.util.List;

public interface PaymentService {
    // Initiate a payment
    Payment initiatePayment(List<Book> books, User user, PAYMENT_GATEWAY paymentGateway);
    // decline a payment
    Payment declinePayment(Payment payment);
}
