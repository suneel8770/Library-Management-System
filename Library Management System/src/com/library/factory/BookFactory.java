package com.library.factory;

import com.library.model.Book;

public class BookFactory {

    private BookFactory() {
        // prevent object creation
    }

    public static Book createBook(String title,
                                  String author,
                                  String isbn,
                                  int publicationYear) {

        return new Book(title, author, isbn, publicationYear);
    }
}
