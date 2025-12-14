package com.library.service;

import com.library.model.Book;
import com.library.model.Patron;
import com.library.repository.BookRepository;
import com.library.repository.PatronRepository;
import com.library.exceptions.BookNotFoundException;
import com.library.exceptions.PatronNotFoundException;
import com.library.exceptions.InvalidOperationException;

public class LendingService {

    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;

    public LendingService(BookRepository bookRepository,
                          PatronRepository patronRepository) {
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
    }

    // Checkout book
    public void checkoutBook(String isbn, int patronId) {

        Book book = bookRepository.findByIsbn(isbn);
        if (book == null) {
            throw new BookNotFoundException("Book not found with ISBN: " + isbn);
        }

        Patron patron = patronRepository.findById(patronId);
        if (patron == null) {
            throw new PatronNotFoundException("Patron not found with id: " + patronId);
        }

        if (!book.isAvailable()) {
            throw new InvalidOperationException("Book is already borrowed");
        }

        // business logic
        book.setAvailable(false);
        patron.borrowBook(book);
    }

    // Return book
    public void returnBook(String isbn, int patronId) {

        Book book = bookRepository.findByIsbn(isbn);
        if (book == null) {
            throw new BookNotFoundException("Book not found with ISBN: " + isbn);
        }

        Patron patron = patronRepository.findById(patronId);
        if (patron == null) {
            throw new PatronNotFoundException("Patron not found with id: " + patronId);
        }

        if (!patron.getBorrowedBooks().contains(book)) {
            throw new InvalidOperationException("This patron did not borrow this book");
        }

        // business logic
        book.setAvailable(true);
        patron.returnBook(book);
    }
}
