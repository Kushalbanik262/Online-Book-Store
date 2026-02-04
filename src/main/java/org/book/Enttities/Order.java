package org.book.Enttities;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class Order {
    private final String orderId;
    private final User user;
    private final List<Book> books;
    private final List<Payment> payments;
    private final LocalDateTime checkOutTime;
    private ORDER_STATUS orderStatus;

    public Order(String orderId, User user, List<Book> books, List<Payment> payments, LocalDateTime checkOutTime) {
        this.orderId = orderId;
        this.user = user;
        this.books = books;
        this.payments = payments;
        this.checkOutTime = checkOutTime;
        this.orderStatus = ORDER_STATUS.PENDING;
    }

    public ORDER_STATUS getOrderStatus(){
        return orderStatus;
    }

    public void setOrderStatus(ORDER_STATUS orderStatus){
        this.orderStatus = orderStatus;
    }

    public String getOrderId() {
        return orderId;
    }

    public LocalDateTime getCheckOutTime() {
        return checkOutTime;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public List<Book> getBooks() {
        return books;
    }

    public User getUser() {
        return user;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order order)) return false;
        return Objects.equals(orderId, order.orderId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(orderId);
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", user=" + user +
                ", books=" + books +
                ", payments=" + payments +
                ", checkOutTime=" + checkOutTime +
                '}';
    }
}
