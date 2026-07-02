package com.algorithms.friend.search;

public class Product implements Comparable<Product> {
    private String id;
    private String title;
    private String department;

    public Product(String id, String title, String department) {
        this.id = id;
        this.title = title;
        this.department = department;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDepartment() { return department; }

    @Override
    public int compareTo(Product other) {
        return this.title.compareToIgnoreCase(other.title);
    }

    @Override
    public String toString() {
        return "Product [ID=" + id + ", Title=" + title + ", Dept=" + department + "]";
    }
}
