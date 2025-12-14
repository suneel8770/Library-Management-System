package com.library.strategy;

import com.library.model.Book;
import java.util.ArrayList;
import java.util.List;

public class SearchByISBN implements SearchStrategy {

    @Override
    public List<Book> search(String query, List<Book> books) {
        List<Book> result = new ArrayList<>();

        for (Book book : books) {
            if (book.getIsbn().equalsIgnoreCase(query)) {
                result.add(book);
            }
        }
        return result;
    }
}
