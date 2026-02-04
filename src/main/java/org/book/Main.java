package org.book;

import org.book.Driver.Driver;


/**
 * LOSS OF Function :
 * 1. Read a book online
 * 2. User Registration and UserRepository management
 * 3.
 *
 *
 *
 *
 *
 *
 *
 */



public class Main {
    public static void main(String[] args) {
        Driver driver = new Driver();
        driver.run();
    }
    /**
     * Online Bookstore
     * Entities and Relationships: What classes and methods would you have to deal with for books, patrons, and orders? How would you interrelate these entities?
     * Searching: How will you allow books to be searched for by title, author, subject, etc.? What sort of algorithms do you employ for this searching to be efficient?
     * Inventory Management: How will you manage book inventory in regards to stock and restocking levels?
     * Order Processing: How would you handle order placing, processing payment, and proceeding to order fulfillment?
     */
}
/**
 * 1. Book management
 * 2. Searching of a book [name, title, author,subject]
 * 3. order, Payment and checkout [types of payments]
 *
 *
 * Entities ::
 *  ( Book, User, Payment, Inventory )
 *
 * Services ::
 * ( BookSearchingService, PaymentService, OrderService, BookManagementService )
 *
 * Repository ::
 * ( BookRepository <Store -> </Store>>)
 *
 *
 */