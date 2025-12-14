package com.library.repository;


import com.library.model.Book;
import java.util.*;

public class BookRepository {


    private Map<String, Book> bookStore = new HashMap<>();

    // Add new book
    public void addBook(Book book) {
        bookStore.put(book.getIsbn(), book);
    }

    // Remove book by ISBN
    public void removeBook(String isbn) {
        bookStore.remove(isbn);
    }

    // Get book by ISBN
    public Book findByIsbn(String isbn) {
        return bookStore.get(isbn);
    }

    // Get all books
    public List<Book> findAll() {
        return new ArrayList<>(bookStore.values());
    }

    // Check if book exists
    public boolean exists(String isbn) {
        return bookStore.containsKey(isbn);
    }
}
