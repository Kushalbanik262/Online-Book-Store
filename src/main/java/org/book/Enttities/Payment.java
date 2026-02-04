package org.book.Enttities;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class Payment {
    private final String paymentId;
    private PAYMENT_STATUS paymentStatus;
    private final List<Book> books;
    private long paymentAmount;
    private PAYMENT_GATEWAY paymentGateway;
    private LocalDateTime paymentTime;
    private final User assocatedUser;

    public Payment(String paymentId,
                   List<Book> books,
                   User assocatedUser,
                   PAYMENT_STATUS paymentStatus,
                   PAYMENT_GATEWAY paymentGateway,
                   long paymentAmount) {
        this.paymentId = paymentId;
        this.books = books;
        this.assocatedUser = assocatedUser;
        this.paymentStatus = paymentStatus;
        this.paymentGateway = paymentGateway;
        this.paymentAmount = paymentAmount;
    }

    public void setPaymentStatus(PAYMENT_STATUS paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public void setPaymentAmount(long paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public void setPaymentGateway(PAYMENT_GATEWAY paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void setPaymentTime(LocalDateTime paymentTime) {
        this.paymentTime = paymentTime;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public User getAssocatedUser() {
        return assocatedUser;
    }

    public PAYMENT_GATEWAY getPaymentGateway() {
        return paymentGateway;
    }

    public LocalDateTime getPaymentTime() {
        return paymentTime;
    }

    public long getPaymentAmount() {
        return paymentAmount;
    }

    public List<Book> getBooks() {
        return books;
    }

    public PAYMENT_STATUS getPaymentStatus() {
        return paymentStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Payment payment)) return false;
        return Objects.equals(paymentId, payment.paymentId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(paymentId);
    }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentId='" + paymentId + '\'' +
                ", paymentStatus=" + paymentStatus +
                ", books=" + books +
                ", paymentAmount=" + paymentAmount +
                ", paymentGateway=" + paymentGateway +
                ", paymentTime=" + paymentTime +
                ", assocatedUser=" + assocatedUser +
                '}';
    }
}
