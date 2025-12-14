package com.library.strategy;

import com.library.model.Book;
import java.util.List;

public interface SearchStrategy {
    List<Book> search(String query, List<Book> books);
}
