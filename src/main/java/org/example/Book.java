package org.example;

import java.util.Objects;

public class Book implements Comparable<Book> {

    private String title;
    private String author;
    private String genre;
    private int publicationYear;


    public Book(String title, String author, String genre, int publicationYear) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.publicationYear = publicationYear;


    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public String toString() {
        return "Book{ " +
                "title " + title + " ' " +
                "author " + author + " + " +
                "genre " + genre + " + " +
                "publicationYear " + publicationYear + "}";


    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Book book = (Book) o;
        return publicationYear == book.publicationYear &&
                title.equals(book.title) &&
                author.equals(book.author) &&
                genre.equals(book.genre);
    }

public int hashCode(){
        return Objects.hash(title, author, genre, publicationYear);
}
    public int compareTo(Book other) {
        return this.title.compareTo(other.title);
    }


}