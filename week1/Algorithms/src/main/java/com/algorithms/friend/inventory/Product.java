package com.algorithms.friend.inventory;

public class Product {
    private String id;
    private String name;
    private int stockQuantity;
    private double unitPrice;

    public Product(String id, String name, int stockQuantity, double unitPrice) {
        this.id = id;
        this.name = name;
        this.stockQuantity = stockQuantity;
        this.unitPrice = unitPrice;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    @Override
    public String toString() {
        return "Product [ID=" + id + ", Name=" + name + ", Stock=" + stockQuantity + ", Price=$" + unitPrice + "]";
    }
}
