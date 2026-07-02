package com.patterns.friend.strategy;

public class VIPDiscount implements DiscountStrategy {
    @Override
    public double calculateDiscount(double price) {
        return price * 0.20; // 20% discount
    }
}
