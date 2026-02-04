package org.book.Enttities;

import java.util.ArrayList;
import java.util.List;

public class Author {
    private final String authorName;
    private final String authorId;
    private final List<Book> books;
    private final String location;

    public Author(String authorName, String authorId, String location) {
        this.authorName = authorName;
        this.authorId = authorId;
        this.location = location;
        books = new ArrayList<>();
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getAuthorId() {
        return authorId;
    }

    public List<Book> getBooks() {
        return books;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return "Author{" +
                "authorName='" + authorName + '\'' +
                ", authorId='" + authorId + '\'' +
                ", location='" + location + '\'' +
                '}';
    }
}
