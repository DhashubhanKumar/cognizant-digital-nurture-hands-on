package com.patterns.friend.strategy;

public class StudentDiscount implements DiscountStrategy {
    @Override
    public double calculateDiscount(double price) {
        return price * 0.15; // 15% discount
    }
}
