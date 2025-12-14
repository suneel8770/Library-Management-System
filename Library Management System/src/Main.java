package com.library;

import com.library.factory.BookFactory;
import com.library.model.Book;
import com.library.model.Patron;
import com.library.repository.BookRepository;
import com.library.repository.PatronRepository;
import com.library.service.BookService;
import com.library.service.PatronService;
import com.library.service.LendingService;
import com.library.strategy.SearchByTitle;

public class Main {

    public static void main(String[] args) {

        // 1. Repositories
        BookRepository bookRepository = new BookRepository();
        PatronRepository patronRepository = new PatronRepository();

        // 2. Services
        BookService bookService = new BookService(bookRepository);
        PatronService patronService = new PatronService(patronRepository);
        LendingService lendingService =
                new LendingService(bookRepository, patronRepository);

        // 3. Create Books (Factory Pattern)
        Book book1 = BookFactory.createBook(
                "Java Basics", "James Gosling", "ISBN101", 1995);
        Book book2 = BookFactory.createBook(
                "Spring Boot", "Rod Johnson", "ISBN102", 2014);

        bookService.addBook(book1);
        bookService.addBook(book2);

        // 4. Create Patrons
        Patron p1 = new Patron(1, "Suneel");
        Patron p2 = new Patron(2, "Amit");

        patronService.addPatron(p1);
        patronService.addPatron(p2);

        // 5. Checkout book
        lendingService.checkoutBook("ISBN101", 1);

        // 6. Search book
        System.out.println("Search Result:");
        bookService.search("Java Basics", new SearchByTitle())
                .forEach(System.out::println);

        // 7. Return book
        lendingService.returnBook("ISBN101", 1);

        // 8. Final state
        System.out.println("\nAll Books:");
        bookService.getAllBooks()
                .forEach(System.out::println);

        System.out.println("\nPatron History:");
        patronService.getPatronById(1)
                .getBorrowingHistory()
                .forEach(System.out::println);
    }
}
