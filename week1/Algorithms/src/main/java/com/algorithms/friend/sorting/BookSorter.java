package com.algorithms.friend.sorting;

public class BookSorter {

    public static void bubbleSort(BookRecord[] books) {
        if (books == null || books.length <= 1) return;
        int n = books.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (books[j].getPublicationYear() > books[j + 1].getPublicationYear()) {
                    BookRecord temp = books[j];
                    books[j] = books[j + 1];
                    books[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    public static void quickSort(BookRecord[] books, int low, int high) {
        if (books == null || books.length <= 1 || low >= high) return;
        
        int pivotIndex = partition(books, low, high);
        quickSort(books, low, pivotIndex - 1);
        quickSort(books, pivotIndex + 1, high);
    }

    private static int partition(BookRecord[] books, int low, int high) {
        int pivot = books[high].getPublicationYear();
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (books[j].getPublicationYear() <= pivot) {
                i++;
                BookRecord temp = books[i];
                books[i] = books[j];
                books[j] = temp;
            }
        }

        BookRecord temp = books[i + 1];
        books[i + 1] = books[high];
        books[high] = temp;

        return i + 1;
    }
}
