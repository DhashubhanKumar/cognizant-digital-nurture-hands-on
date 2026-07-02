package com.algorithms.friend.library;

public class Book implements Comparable<Book> {
    private String isbn;
    private String name;
    private String authorName;

    public Book(String isbn, String name, String authorName) {
        this.isbn = isbn;
        this.name = name;
        this.authorName = authorName;
    }

    public String getIsbn() { return isbn; }
    public String getName() { return name; }
    public String getAuthorName() { return authorName; }

    @Override
    public int compareTo(Book other) {
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public String toString() {
        return "Book [ISBN=" + isbn + ", Name=" + name + ", Author=" + authorName + "]";
    }
}
