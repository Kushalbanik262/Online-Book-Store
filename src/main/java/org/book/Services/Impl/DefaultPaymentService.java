package org.book.Services.Impl;

import org.book.Enttities.*;
import org.book.Exception.PaymentProcessingException;
import org.book.Services.PaymentService;

import java.util.List;
import java.util.UUID;

/**
 * Default Service for Payments
 */
public class DefaultPaymentService implements PaymentService{

    @Override
    public Payment initiatePayment(List<Book> books, User user, PAYMENT_GATEWAY paymentGateway) {
        if(books.isEmpty() || user == null || paymentGateway == null){
            throw new PaymentProcessingException("payment can't be proceesed");
        }
        // validate with third party apis
        return new Payment(
                "PAY_"+ UUID.randomUUID().toString(),
                books,
                user,
                PAYMENT_STATUS.PROCESSING,
                paymentGateway,
                calculateCost(books)
        );
    }


    @Override
    public Payment declinePayment(Payment payment) {
        payment.setPaymentStatus(PAYMENT_STATUS.DECLINED);
        // Call  some third party apis to do this
        return payment;
    }

    private long calculateCost(List<Book> books){
        // simple cost calculation for now
        return books.size() * 5L;
    }


    private void rollbackStatus(){

    }


    private void rollbackPayment(){

    }

    // Validate Payment, if Transaction has issues rollback
    private void validatePayment(Payment payment){

    }
}

