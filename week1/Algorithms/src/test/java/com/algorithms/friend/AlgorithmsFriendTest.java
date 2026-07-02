package com.algorithms.friend;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.algorithms.friend.inventory.*;
import com.algorithms.friend.search.*;
import com.algorithms.friend.sorting.*;
import com.algorithms.friend.employee.*;
import com.algorithms.friend.task.*;
import com.algorithms.friend.library.*;
import com.algorithms.friend.forecasting.*;

import java.util.Arrays;

public class AlgorithmsFriendTest {

    @Test
    public void testListInventory() {
        ListInventoryManager manager = new ListInventoryManager();
        com.algorithms.friend.inventory.Product p1 = new com.algorithms.friend.inventory.Product("1", "Mug", 50, 5.99);
        com.algorithms.friend.inventory.Product p2 = new com.algorithms.friend.inventory.Product("2", "Plate", 30, 9.99);

        manager.addProduct(p1);
        manager.addProduct(p2);
        assertEquals(2, manager.getCount());

        assertTrue(manager.updateProduct("1", 45, 6.49));
        assertEquals(45, manager.getProduct("1").getStockQuantity());

        assertTrue(manager.deleteProduct("2"));
        assertEquals(1, manager.getCount());
    }

    @Test
    public void testSearchService() {
        com.algorithms.friend.search.Product[] products = {
            new com.algorithms.friend.search.Product("1", "Apple", "Fruits"),
            new com.algorithms.friend.search.Product("2", "Banana", "Fruits"),
            new com.algorithms.friend.search.Product("3", "Cherry", "Fruits")
        };

        com.algorithms.friend.search.Product res1 = SearchService.findProductLinear(products, "Banana");
        assertNotNull(res1);
        assertEquals("2", res1.getId());

        Arrays.sort(products);
        com.algorithms.friend.search.Product res2 = SearchService.findProductBinary(products, "Cherry");
        assertNotNull(res2);
        assertEquals("3", res2.getId());
    }

    @Test
    public void testBookSorting() {
        BookRecord[] books = {
            new BookRecord("A", "Title A", 2010),
            new BookRecord("B", "Title B", 1995),
            new BookRecord("C", "Title C", 2020)
        };

        BookSorter.bubbleSort(books);
        assertEquals(1995, books[0].getPublicationYear());
        assertEquals(2010, books[1].getPublicationYear());
        assertEquals(2020, books[2].getPublicationYear());
    }

    @Test
    public void testEmployeeDirectory() {
        ArrayEmployeeDirectory dir = new ArrayEmployeeDirectory(5);
        Employee emp = new Employee("101", "Emma", "HR", 5000);
        assertTrue(dir.add(emp));
        assertEquals(emp, dir.find("101"));
        assertTrue(dir.remove("101"));
        assertEquals(0, dir.size());
    }

    @Test
    public void testTaskSinglyLinkedList() {
        TaskSinglyLinkedList list = new TaskSinglyLinkedList();
        Task t1 = new Task("1", "Setup", "High");
        Task t2 = new Task("2", "Testing", "Low");

        list.append(t1);
        list.append(t2);

        assertEquals(t1, list.search("1"));
        assertTrue(list.delete("1"));
        assertNull(list.search("1"));
    }

    @Test
    public void testBookSearchEngine() {
        com.algorithms.friend.library.Book[] books = {
            new com.algorithms.friend.library.Book("1", "Java 101", "Author A"),
            new com.algorithms.friend.library.Book("2", "SQL Pro", "Author B"),
            new com.algorithms.friend.library.Book("3", "C++ Basic", "Author C")
        };

        com.algorithms.friend.library.Book res = BookSearchEngine.searchLinear(books, "SQL Pro");
        assertNotNull(res);
        assertEquals("2", res.getIsbn());
    }

    @Test
    public void testForecastingForex() {
        ForecastingForex forecaster = new ForecastingForex();
        double res = forecaster.forecastIterative(100.0, 0.1, 3);
        assertEquals(133.10, res, 0.01);
        
        double resTail = forecaster.forecastTailRecursive(100.0, 0.1, 3);
        assertEquals(133.10, resTail, 0.01);
    }
}
