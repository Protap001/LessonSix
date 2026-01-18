package org.example;

import java.util.Collections;

public class Main {
    public static void main(String[] args) {

        Library library = new Library();


        Book b1 = new Book("Kitab1", "ozum", "Programming", 2026);
        Book b2 = new Book("Kitab2", "qonsu", "Programming", 2018);
        Book b3 = new Book("Kitab3", "adam", "Programming", 2000);
        Book b4 = new Book("Harry Potter", "J.K. Rowling", "Fantasy", 1997);

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);
        library.addBook(b4);

        System.out.println(b1 == b2);         // false
        System.out.println(b1.equals(b2));    // false


        library.displayAllBooks();


        Collections.sort(library.getBooks());
        System.out.println("Sorted by title:");
        library.displayAllBooks();


        Collections.sort(library.getBooks(), new AuthorComparator());
        System.out.println("Sorted by author:");
        library.displayAllBooks();


        Collections.sort(library.getBooks(), new YearComparator());
        System.out.println("Sorted by publication year:");
        library.displayAllBooks();
    }
}

