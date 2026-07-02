package com.patterns.friend.mvc;

public class ProductView {
    public void displayProductDetails(String productId, String productName, double productPrice) {
        System.out.println("=== Product Detail Dashboard ===");
        System.out.println("Item ID:    " + productId);
        System.out.println("Item Name:  " + productName);
        System.out.printf("Item Price: $%.2f%n", productPrice);
        System.out.println("================================");
    }
}
