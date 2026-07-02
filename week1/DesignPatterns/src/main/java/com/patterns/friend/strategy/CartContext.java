package com.patterns.friend.strategy;

public class CartContext {
    private DiscountStrategy discountStrategy;

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateTotal(double subtotal) {
        if (discountStrategy == null) {
            return subtotal; // No discount applied
        }
        double discount = discountStrategy.calculateDiscount(subtotal);
        return subtotal - discount;
    }
}
