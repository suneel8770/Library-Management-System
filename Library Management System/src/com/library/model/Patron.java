package com.library.model;

import java.util.ArrayList;
import java.util.List;

public class Patron {
    private int id;
    private String name;
    private List<Book> borrowedBooks;
    private List<Book> borrowingHistory;


    public Patron(int id, String name){
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
        this.borrowingHistory = new ArrayList<>();
    }
    public int getId(){
        return id;
    }
    public List<Book> getBorrowedBooks(){
        return borrowedBooks;
    }
    public List<Book> getBorrowingHistory(){
        return borrowingHistory;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
        borrowingHistory.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    @Override
    public String toString() {
        return "Patron {" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", borrowedBooks=" + borrowedBooks.size() +
                ", history=" + borrowingHistory.size() +
                '}';
    }
}
