package com.algorithms.friend.library;

public class BookSearchEngine {

    public static Book searchLinear(Book[] catalog, String bookName) {
        if (catalog == null || bookName == null) return null;
        for (Book book : catalog) {
            if (book.getName().equalsIgnoreCase(bookName)) {
                return book;
            }
        }
        return null;
    }

    public static Book searchBinary(Book[] sortedCatalog, String bookName) {
        if (sortedCatalog == null || bookName == null) return null;
        int low = 0;
        int high = sortedCatalog.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int comp = sortedCatalog[mid].getName().compareToIgnoreCase(bookName);

            if (comp == 0) {
                return sortedCatalog[mid];
            } else if (comp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return null;
    }
}
