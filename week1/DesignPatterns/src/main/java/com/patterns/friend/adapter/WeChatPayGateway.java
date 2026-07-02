package com.patterns.friend.adapter;

public class WeChatPayGateway {
    public void sendWeChatPayment(double amount) {
        System.out.printf("WeChatPay API: Processing transaction amount ¥%.2f%n", amount);
    }
}
