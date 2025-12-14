package com.library.service;

import com.library.model.Book;
import com.library.repository.BookRepository;
import com.library.exceptions.BookNotFoundException;
import com.library.strategy.SearchStrategy;

import java.util.List;

public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Add book
    public void addBook(Book book) {
        bookRepository.addBook(book);
    }

    // Remove book
    public void removeBook(String isbn) {
        if (!bookRepository.exists(isbn)) {
            throw new BookNotFoundException("Book not found with ISBN: " + isbn);
        }
        bookRepository.removeBook(isbn);
    }

    // Update book (basic example)
    public void updateBook(Book updatedBook) {
        if (!bookRepository.exists(updatedBook.getIsbn())) {
            throw new BookNotFoundException("Book not found with ISBN: " + updatedBook.getIsbn());
        }
        bookRepository.addBook(updatedBook); // overwrite by ISBN
    }

    // Get book by ISBN
    public Book getByIsbn(String isbn) {
        Book book = bookRepository.findByIsbn(isbn);
        if (book == null) {
            throw new BookNotFoundException("Book not found with ISBN: " + isbn);
        }
        return book;
    }

    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Search using Strategy Pattern
    public List<Book> search(String query, SearchStrategy strategy) {
        return strategy.search(query, bookRepository.findAll());
    }
}
