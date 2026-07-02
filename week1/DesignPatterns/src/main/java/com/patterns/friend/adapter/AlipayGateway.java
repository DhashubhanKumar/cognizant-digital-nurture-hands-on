package com.patterns.friend.adapter;

public class AlipayGateway {
    public void sendAlipayPayment(double amount) {
        System.out.printf("Alipay API: Processing transaction amount ¥%.2f%n", amount);
    }
}
