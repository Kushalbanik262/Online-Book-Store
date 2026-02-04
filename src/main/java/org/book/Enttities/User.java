package org.book.Enttities;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class User {
    private final String userId;
    private final String userName;
    private final String emailId;
    private String contact;
    private final LocalDateTime accountCreated;
    private ACCOUNT_STATE accountState;
    private List<Order> orders;

    public User(String userId, String userName, String emailId, LocalDateTime accountCreated,String contact) {
        this.userId = userId;
        this.userName = userName;
        this.emailId = emailId;
        this.accountCreated = accountCreated;
        this.contact = contact;
        this.accountState = ACCOUNT_STATE.ACTIVE;
    }


    public String getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getEmailId() {
        return emailId;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public LocalDateTime getAccountCreated() {
        return accountCreated;
    }

    public ACCOUNT_STATE getAccountState() {
        return accountState;
    }

    public void setAccountState(ACCOUNT_STATE accountState) {
        this.accountState = accountState;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User user)) return false;
        return Objects.equals(userId, user.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(userId);
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", userName='" + userName + '\'' +
                ", emailId='" + emailId + '\'' +
                ", contact='" + contact + '\'' +
                ", accountCreated=" + accountCreated +
                ", accountState=" + accountState +
                ", orders=" + orders +
                '}';
    }
}
