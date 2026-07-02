package com.algorithms.friend.sorting;

public class BookRecord {
    private String isbn;
    private String title;
    private int publicationYear;

    public BookRecord(String isbn, String title, int publicationYear) {
        this.isbn = isbn;
        this.title = title;
        this.publicationYear = publicationYear;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public int getPublicationYear() { return publicationYear; }

    @Override
    public String toString() {
        return "BookRecord [ISBN=" + isbn + ", Title=" + title + ", Year=" + publicationYear + "]";
    }
}
