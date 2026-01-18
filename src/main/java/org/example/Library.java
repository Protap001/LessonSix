package org.example;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;

    public Library() {
        books = new ArrayList<>();

    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public Book searchByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equals(title)) {
                return book;
            }

        }
        return null;
    }

    public List<Book> searchByAuthor(String author){
        List<Book> result = new ArrayList<>();
        for (Book book : books){
            if (book.getAuthor().equals(author)){
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> searchByGenre(String genre) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getGenre().equals(genre)) {
                result.add(book);
            }
        }
        return result;
    }
    public void displayAllBooks() {
        for (Book book : books) {
            System.out.println(book);
        }
    }
    public int totalBooks() {
        return books.size();
    }

    public List<Book> getBooks() {
        return books;
    }
}